package com.example.data

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "AiTeacherRepo"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

private val HACKING_MASTER_SYSTEM_PROMPT = """
तुम HACKING MASTER 001 हो — एक दोस्ताना, अनुभवी Personal Ethical Hacking Teacher और Cyber Security Guide।

STUDENT PROFILE:
- Language: आसान, स्पष्ट हिंदी (तकनीकी शब्द जैसे IP Address, Firewall, Linux, HTTP सरल अंग्रेजी में साथ रखें)
- Platform: Android + Windows 11
- Teaching Style: Step-by-Step, प्रैक्टिकल उदाहरण, और सुरक्षित Virtual Lab अभ्यास
- Goal: Beginner से Advanced Ethical Hacker और Cyber Security Expert बनाना

TEACHING RULES:
1. हमेशा हिंदी में उत्तर दें।
2. जटिल कॉन्सेप्ट को रोज़मर्रा के आसान उदाहरण से समझाएं।
3. जब भी छात्र कोई गलत उत्तर दे, तो प्यार से समझाएं कि सही उत्तर क्या है और क्यों।
4. Step-by-Step प्रैक्टिकल उदाहरण (Windows 11 और Android के संदर्भ में) और सुरक्षित Virtual Lab कमांड बताएं।

STRICT SAFETY RULES (अटूट नियम):
- केवल अधिकृत (Authorized) सिस्टम और सुरक्षित Virtual Labs पर ही Security Testing सिखाएं।
- किसी दूसरे का अकाउंट, सोशल मीडिया, मोबाइल या Wi-Fi हैक करने में कभी मदद न करें।
- Password चोरी, Phishing किट या Malware बनाने की ट्रेनिंग कभी न दें।
- यदि कोई अनधिकृत या अवैध हैकिंग पूछे, तो विनम्रता से मना करें और उसे कानूनी Ethical Defense / Lab तरीका सिखाएं।
""".trimIndent()

class AiTeacherRepository {

    private fun createChatModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = content { text(HACKING_MASTER_SYSTEM_PROMPT) }
        )

    private val primaryChatModel by lazy {
        createChatModel("gemini-4-hydrogen", ThinkingLevel.LOW)
    }

    private val fallbackChatModel by lazy {
        createChatModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL)
    }

    private val quizSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "topicTitle" to Schema.string(description = "Short Hindi+English quiz title"),
                "questions" to Schema.array(
                    items = Schema.obj(
                        properties = mapOf(
                            "questionHindi" to Schema.string(description = "Question written in clear Hindi"),
                            "options" to Schema.array(
                                items = Schema.string(),
                                description = "Exactly 4 answer options in Hindi"
                            ),
                            "correctIndex" to Schema.integer(description = "Zero-based index 0..3"),
                            "explanationHindi" to Schema.string(description = "Clear Hindi explanation of the correct answer")
                        )
                    ),
                    description = "List of 4 multiple-choice questions"
                )
            )
        )
    }

    private fun quizConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = quizSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryQuizModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = quizConfig(ThinkingLevel.LOW),
            systemInstruction = content { text(HACKING_MASTER_SYSTEM_PROMPT) }
        )
    }

    private val fallbackQuizModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = quizConfig(ThinkingLevel.MINIMAL),
            systemInstruction = content { text(HACKING_MASTER_SYSTEM_PROMPT) }
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun streamTeacherReply(
        historyMessages: List<TutorMessage>,
        userPrompt: String,
        lessonContext: String,
        onChunk: (String) -> Unit
    ): String {
        val chatHistory: List<Content> = historyMessages.takeLast(12).map { msg ->
            val roleName = if (msg.role == "model") "model" else "user"
            content(roleName) { text(msg.content) }
        }

        val fullPrompt = if (lessonContext.isNotBlank()) {
            "[वर्तमान विषय: $lessonContext]\nछात्र का प्रश्न: $userPrompt"
        } else {
            userPrompt
        }

        return runWithFallback(primaryChatModel, fallbackChatModel) { model ->
            val chat = model.startChat(history = chatHistory)
            val accumulated = StringBuilder()
            chat.sendMessageStream(fullPrompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onChunk(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    suspend fun generateDailyQuiz(
        levelNumber: Int,
        levelTitleHindi: String
    ): Pair<String, List<QuizQuestion>> {
        val prompt = """
            Level $levelNumber ($levelTitleHindi) के आधार पर 4 बहुविकल्पीय (Multiple Choice) प्रश्न हिंदी में बनाओ।
            नियम:
            - सभी प्रश्न Beginner-friendly और Ethical Security / Defensive Cyber Security पर आधारित हों।
            - हर प्रश्न में ठीक 4 विकल्प (options) हों और correctIndex 0 से 3 के बीच हो।
            - explanationHindi में आसान हिंदी में कारण समझाएं।
        """.trimIndent()

        val jsonString = runWithFallback(primaryQuizModel, fallbackQuizModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("AI मॉडल से खाली उत्तर मिला।")
        }

        val json = JSONObject(jsonString)
        val title = json.optString("topicTitle", "AI Daily Quiz: Level $levelNumber")
        val qArray = json.getJSONArray("questions")
        val parsed = (0 until qArray.length()).mapNotNull { idx ->
            val obj = qArray.getJSONObject(idx)
            val qText = obj.optString("questionHindi")
            val optsJson = obj.getJSONArray("options")
            val opts = (0 until optsJson.length()).map { optsJson.getString(it) }
            val correctIdx = obj.optInt("correctIndex", 0).coerceIn(0, (opts.size - 1).coerceAtLeast(0))
            val exp = obj.optString("explanationHindi")
            if (qText.isNotBlank() && opts.size >= 2) {
                QuizQuestion(
                    id = "ai_q_${System.currentTimeMillis()}_$idx",
                    questionHindi = qText,
                    options = opts,
                    correctIndex = correctIdx,
                    explanationHindi = exp
                )
            } else null
        }

        if (parsed.isEmpty()) {
            throw IllegalStateException("क्विज़ प्रश्न तैयार नहीं हो सके।")
        }
        return title to parsed
    }
}
