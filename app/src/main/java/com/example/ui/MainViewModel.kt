package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiTeacherRepository
import com.example.data.CurriculumData
import com.example.data.LessonItem
import com.example.data.PracticeTerminalEngine
import com.example.data.ProgressRepository
import com.example.data.QuizAttempt
import com.example.data.QuizQuestion
import com.example.data.SafeLabChallenge
import com.example.data.TerminalLine
import com.example.data.TutorMessage
import com.example.data.UserProfile
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

sealed interface AiChatState {
    data object Idle : AiChatState
    data object Loading : AiChatState
    data class Streaming(val text: String) : AiChatState
    data class Error(val message: String) : AiChatState
}

sealed interface DailyQuizState {
    data object Ready : DailyQuizState
    data object Generating : DailyQuizState
    data class Active(
        val topicTitle: String,
        val levelNumber: Int,
        val questions: List<QuizQuestion>,
        val currentIndex: Int = 0,
        val selectedOptionIndex: Int? = null,
        val correctCount: Int = 0,
        val isAiGenerated: Boolean = false
    ) : DailyQuizState

    data class Completed(
        val topicTitle: String,
        val correctCount: Int,
        val totalCount: Int,
        val xpEarned: Int
    ) : DailyQuizState

    data class Error(val message: String) : DailyQuizState
}

data class TerminalUiState(
    val lines: List<TerminalLine> = listOf(
        TerminalLine("HACKING MASTER 001 • Safe Virtual Cyber Lab v1.0", isSuccess = true),
        TerminalLine("केवल सुरक्षित, शैक्षिक और अधिकृत लैब कमांड्स चलाएं। 'help' से शुरू करें।")
    ),
    val activeLab: SafeLabChallenge = CurriculumData.safeLabs.first(),
    val lastCompletedLabMessage: String? = null
)

class MainViewModel(
    private val progressRepository: ProgressRepository,
    private val aiRepository: AiTeacherRepository,
    private val currentUserId: String,
    private val displayName: String?
) : ViewModel() {

    private companion object {
        const val TAG = "MainViewModel"
        const val STOP_TIMEOUT_MS = 5000L
    }

    val profileState: StateFlow<UiState<UserProfile>> = progressRepository.observeProfile(currentUserId)
        .map<UserProfile?, UiState<UserProfile>> { profile ->
            UiState.Success(
                profile ?: UserProfile(
                    userId = currentUserId,
                    displayName = displayName?.takeIf { it.isNotBlank() } ?: "Cyber Student"
                )
            )
        }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing profile", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "प्रोफ़ाइल लोड नहीं हो सकी।"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val quizHistoryState: StateFlow<UiState<List<QuizAttempt>>> = progressRepository.observeQuizHistory(currentUserId)
        .map<List<QuizAttempt>, UiState<List<QuizAttempt>>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing quiz history", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "क्विज़ इतिहास लोड नहीं हो सका।"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val tutorMessagesState: StateFlow<UiState<List<TutorMessage>>> = progressRepository.observeTutorMessages(currentUserId)
        .map<List<TutorMessage>, UiState<List<TutorMessage>>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing tutor messages", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "चैट इतिहास लोड नहीं हो सका।"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    private val _aiChatState = MutableStateFlow<AiChatState>(AiChatState.Idle)
    val aiChatState: StateFlow<AiChatState> = _aiChatState.asStateFlow()

    private val _dailyQuizState = MutableStateFlow<DailyQuizState>(DailyQuizState.Ready)
    val dailyQuizState: StateFlow<DailyQuizState> = _dailyQuizState.asStateFlow()

    private val _terminalState = MutableStateFlow(TerminalUiState())
    val terminalState: StateFlow<TerminalUiState> = _terminalState.asStateFlow()

    private val _selectedLessonContext = MutableStateFlow("Level 1: Computer Basics (Lesson 1)")
    val selectedLessonContext: StateFlow<String> = _selectedLessonContext.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    init {
        viewModelScope.launch {
            val result = progressRepository.ensureUserProfile(currentUserId, displayName)
            result.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "प्रोफ़ाइल सिंक में समस्या आई।"
            }
        }
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    fun setLessonContext(contextLabel: String) {
        _selectedLessonContext.value = contextLabel
    }

    private fun currentProfileOrDefault(): UserProfile {
        val state = profileState.value
        return if (state is UiState.Success) state.data else UserProfile(
            userId = currentUserId,
            displayName = displayName?.takeIf { it.isNotBlank() } ?: "Cyber Student"
        )
    }

    fun completeLesson(lesson: LessonItem) {
        viewModelScope.launch {
            val profile = currentProfileOrDefault()
            val alreadyCompleted = profile.completedLessonIds.contains(lesson.id)
            val result = progressRepository.completeLesson(
                userId = currentUserId,
                lessonId = lesson.id,
                xpReward = lesson.xpReward,
                currentProfile = profile
            )
            result.onSuccess {
                _statusMessage.value = if (alreadyCompleted) {
                    "यह पाठ पहले ही पूरा हो चुका है ✔"
                } else {
                    "शाबाश! ${lesson.titleHindi} पूरा हुआ (+${lesson.xpReward} XP)"
                }
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "पाठ प्रगति सेव नहीं हो सकी।"
            }
        }
    }

    fun selectLabChallenge(lab: SafeLabChallenge) {
        _terminalState.value = _terminalState.value.copy(
            activeLab = lab,
            lastCompletedLabMessage = null,
            lines = _terminalState.value.lines + TerminalLine(
                "--- नया मिशन: ${lab.titleHindi} (चलाएं: ${lab.targetCommand}) ---",
                isSuccess = true
            )
        )
    }

    fun runTerminalCommand(rawCommand: String) {
        val cmd = rawCommand.trim()
        if (cmd.isEmpty()) return

        val current = _terminalState.value
        val result = PracticeTerminalEngine.execute(cmd)

        if (result.shouldClear) {
            _terminalState.value = current.copy(
                lines = listOf(TerminalLine("टर्मिनल साफ किया गया। 'help' टाइप करें।")),
                lastCompletedLabMessage = null
            )
            return
        }

        val updatedLines = (current.lines + TerminalLine("student_001@cyberlab:~$ $cmd", isCommand = true) + result.outputLines)
            .takeLast(80)

        var labDoneMsg: String? = null
        val completedLabId = result.completedLabId
        if (completedLabId != null) {
            val matchedLab = CurriculumData.safeLabs.firstOrNull { it.id == completedLabId }
            if (matchedLab != null) {
                val profile = currentProfileOrDefault()
                val alreadyCompleted = profile.completedLabIds.contains(matchedLab.id)
                if (!alreadyCompleted) {
                    labDoneMsg = "Virtual Lab मिशन पूरा! (+${matchedLab.xpReward} XP)"
                    viewModelScope.launch {
                        progressRepository.completeLab(
                            userId = currentUserId,
                            labId = matchedLab.id,
                            xpReward = matchedLab.xpReward,
                            currentProfile = profile
                        ).onFailure { err ->
                            _statusMessage.value = err.localizedMessage ?: "लैब XP सेव नहीं हो सका।"
                        }
                    }
                } else {
                    labDoneMsg = "मिशन '${matchedLab.targetCommand}' सत्यापित ✔"
                }
            }
        }

        _terminalState.value = current.copy(
            lines = updatedLines,
            lastCompletedLabMessage = labDoneMsg
        )
    }

    fun askAiTeacher(userPrompt: String, contextOverride: String? = null) {
        val trimmed = userPrompt.trim()
        if (trimmed.isEmpty()) return
        if (_aiChatState.value is AiChatState.Loading || _aiChatState.value is AiChatState.Streaming) {
            return
        }

        val contextLabel = contextOverride ?: _selectedLessonContext.value
        val existingHistory = (tutorMessagesState.value as? UiState.Success)?.data ?: emptyList()

        viewModelScope.launch {
            _aiChatState.value = AiChatState.Loading
            progressRepository.saveTutorMessage(
                userId = currentUserId,
                role = "user",
                content = trimmed,
                lessonContext = contextLabel
            ).onFailure { err ->
                Log.w(TAG, "Could not persist user tutor message", err)
            }

            try {
                val reply = aiRepository.streamTeacherReply(
                    historyMessages = existingHistory,
                    userPrompt = trimmed,
                    lessonContext = contextLabel,
                    onChunk = { partial ->
                        _aiChatState.value = AiChatState.Streaming(partial)
                    }
                )
                if (reply.isNotBlank()) {
                    progressRepository.saveTutorMessage(
                        userId = currentUserId,
                        role = "model",
                        content = reply,
                        lessonContext = contextLabel
                    ).onFailure { err ->
                        Log.w(TAG, "Could not persist model tutor message", err)
                    }
                    _aiChatState.value = AiChatState.Idle
                } else {
                    _aiChatState.value = AiChatState.Error("AI गुरु से कोई उत्तर नहीं मिला। कृपया पुनः प्रयास करें।")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Teacher timed out", e)
                _aiChatState.value = AiChatState.Error("AI उत्तर में समय समाप्त हो गया। कृपया पुनः प्रयास करें।")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Teacher failed", e)
                _aiChatState.value = AiChatState.Error(
                    e.localizedMessage ?: "AI गुरु से जुड़ने में समस्या आई।"
                )
            }
        }
    }

    fun clearChatHistory() {
        viewModelScope.launch {
            progressRepository.clearTutorHistory(currentUserId)
                .onSuccess { _statusMessage.value = "चैट इतिहास साफ कर दिया गया।" }
                .onFailure { _statusMessage.value = it.localizedMessage ?: "चैट साफ नहीं हो सकी।" }
        }
    }

    fun startAiDailyQuiz(levelNumber: Int) {
        val level = CurriculumData.levels.firstOrNull { it.levelNumber == levelNumber }
            ?: CurriculumData.levels.first()

        viewModelScope.launch {
            _dailyQuizState.value = DailyQuizState.Generating
            try {
                val (title, questions) = aiRepository.generateDailyQuiz(
                    levelNumber = level.levelNumber,
                    levelTitleHindi = "${level.titleEnglish} - ${level.titleHindi}"
                )
                _dailyQuizState.value = DailyQuizState.Active(
                    topicTitle = title,
                    levelNumber = level.levelNumber,
                    questions = questions,
                    isAiGenerated = true
                )
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Quiz generation timed out", e)
                _dailyQuizState.value = DailyQuizState.Error("AI क्विज़ बनाने में समय अधिक लगा। कृपया पुनः प्रयास करें या ऑफलाइन अभ्यास क्विज़ चुनें।")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Quiz generation failed", e)
                _dailyQuizState.value = DailyQuizState.Error(
                    e.localizedMessage ?: "AI क्विज़ तैयार नहीं हो सकी।"
                )
            }
        }
    }

    fun startCuratedQuiz(levelNumber: Int) {
        val level = CurriculumData.levels.firstOrNull { it.levelNumber == levelNumber }
            ?: CurriculumData.levels.first()
        val questions = level.lessons.flatMap { it.quiz }.take(5)
        _dailyQuizState.value = DailyQuizState.Active(
            topicTitle = "Level ${level.levelNumber}: ${level.titleHindi}",
            levelNumber = level.levelNumber,
            questions = questions,
            isAiGenerated = false
        )
    }

    fun selectDailyQuizOption(optionIndex: Int) {
        val current = _dailyQuizState.value as? DailyQuizState.Active ?: return
        if (current.selectedOptionIndex != null) return
        val q = current.questions[current.currentIndex]
        val isCorrect = optionIndex == q.correctIndex
        _dailyQuizState.value = current.copy(
            selectedOptionIndex = optionIndex,
            correctCount = current.correctCount + if (isCorrect) 1 else 0
        )
    }

    fun nextDailyQuizQuestion() {
        val current = _dailyQuizState.value as? DailyQuizState.Active ?: return
        val nextIdx = current.currentIndex + 1
        if (nextIdx < current.questions.size) {
            _dailyQuizState.value = current.copy(
                currentIndex = nextIdx,
                selectedOptionIndex = null
            )
        } else {
            val xpEarned = (current.correctCount * 20) + 15
            _dailyQuizState.value = DailyQuizState.Completed(
                topicTitle = current.topicTitle,
                correctCount = current.correctCount,
                totalCount = current.questions.size,
                xpEarned = xpEarned
            )
            viewModelScope.launch {
                val profile = currentProfileOrDefault()
                progressRepository.recordQuizResult(
                    userId = currentUserId,
                    topicTitle = current.topicTitle,
                    levelNumber = current.levelNumber,
                    correctCount = current.correctCount,
                    totalCount = current.questions.size,
                    xpEarned = xpEarned,
                    currentProfile = profile
                ).onFailure { err ->
                    _statusMessage.value = err.localizedMessage ?: "क्विज़ स्कोर सेव नहीं हो सका।"
                }
            }
        }
    }

    fun resetDailyQuiz() {
        _dailyQuizState.value = DailyQuizState.Ready
    }
}
