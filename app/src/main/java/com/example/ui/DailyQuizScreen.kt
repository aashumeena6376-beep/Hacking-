package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumData
import com.example.data.QuizAttempt
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCoral
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberMint
import com.example.ui.theme.CyberObsidian
import com.example.ui.theme.CyberSurfaceBorder
import com.example.ui.theme.CyberSurfaceElevated

@Composable
fun DailyQuizScreen(
    dailyQuizState: DailyQuizState,
    quizHistoryState: UiState<List<QuizAttempt>>,
    defaultLevelNumber: Int,
    onStartAiQuiz: (Int) -> Unit,
    onStartCuratedQuiz: (Int) -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onResetQuiz: () -> Unit,
    onAskAiExplain: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedLevel by remember(defaultLevelNumber) { mutableIntStateOf(defaultLevelNumber.coerceIn(1, 7)) }
    val history = (quizHistoryState as? UiState.Success)?.data.orEmpty()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "डेली साइबर क्विज़ (Daily Quiz)",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "AI या कोर्स प्रश्नोत्तरी से अपना ज्ञान परखें और XP बढ़ाएं",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            when (dailyQuizState) {
                is DailyQuizState.Ready -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
                        border = BorderStroke(1.dp, CyberSurfaceBorder),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                text = "लेवल चुनें (Level 1 – 7)",
                                style = MaterialTheme.typography.titleMedium,
                                color = CyberMint,
                                fontWeight = FontWeight.Bold
                            )

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                CurriculumData.levels.forEach { level ->
                                    val active = selectedLevel == level.levelNumber
                                    Surface(
                                        color = if (active) CyberMint.copy(alpha = 0.16f) else CyberObsidian,
                                        border = BorderStroke(
                                            1.dp,
                                            if (active) CyberMint else CyberSurfaceBorder
                                        ),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.clickable { selectedLevel = level.levelNumber }
                                    ) {
                                        Text(
                                            text = "L${level.levelNumber} • ${level.titleHindi}",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = if (active) CyberMint else MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }

                            Button(
                                onClick = { onStartAiQuiz(selectedLevel) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CyberMint,
                                    contentColor = CyberObsidian
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("start_ai_quiz_button")
                            ) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "AI से नया हिंदी क्विज़ बनाएं (Gemini)",
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            OutlinedButton(
                                onClick = { onStartCuratedQuiz(selectedLevel) },
                                border = BorderStroke(1.dp, CyberCyan),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("start_curated_quiz_button")
                            ) {
                                Icon(Icons.Filled.Quiz, contentDescription = null, tint = CyberCyan)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("कोर्स अभ्यास क्विज़ शुरू करें", color = CyberCyan)
                            }
                        }
                    }
                }

                is DailyQuizState.Generating -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
                        border = BorderStroke(1.dp, CyberMint.copy(alpha = 0.4f)),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(color = CyberMint)
                            Text(
                                text = "HACKING MASTER 001 आपके लिए हिंदी क्विज़ तैयार कर रहा है...",
                                style = MaterialTheme.typography.titleMedium,
                                color = CyberMint
                            )
                        }
                    }
                }

                is DailyQuizState.Active -> {
                    val q = dailyQuizState.questions[dailyQuizState.currentIndex]
                    val chosen = dailyQuizState.selectedOptionIndex
                    val progress = (dailyQuizState.currentIndex + 1).toFloat() / dailyQuizState.questions.size.toFloat()

                    Card(
                        colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
                        border = BorderStroke(1.dp, CyberSurfaceBorder),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = dailyQuizState.topicTitle,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyberCyan
                                )
                                Text(
                                    text = "${dailyQuizState.currentIndex + 1}/${dailyQuizState.questions.size}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyberAmber
                                )
                            }

                            LinearProgressIndicator(
                                progress = { progress },
                                color = CyberMint,
                                trackColor = CyberSurfaceBorder,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                            )

                            Text(
                                text = q.questionHindi,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            q.options.forEachIndexed { idx, opt ->
                                val isChosen = chosen == idx
                                val isRightOpt = idx == q.correctIndex
                                val bgColor = when {
                                    chosen == null -> CyberObsidian.copy(alpha = 0.6f)
                                    isRightOpt -> CyberMint.copy(alpha = 0.16f)
                                    isChosen -> CyberCoral.copy(alpha = 0.16f)
                                    else -> CyberObsidian.copy(alpha = 0.4f)
                                }
                                val borderColor = when {
                                    chosen == null -> CyberSurfaceBorder
                                    isRightOpt -> CyberMint
                                    isChosen -> CyberCoral
                                    else -> CyberSurfaceBorder
                                }
                                Surface(
                                    color = bgColor,
                                    border = BorderStroke(1.dp, borderColor),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = chosen == null) { onSelectOption(idx) }
                                        .testTag("daily_quiz_option_$idx")
                                ) {
                                    Text(
                                        text = opt,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }

                            if (chosen != null) {
                                val right = chosen == q.correctIndex
                                Text(
                                    text = if (right) {
                                        "✔ सही उत्तर! ${q.explanationHindi}"
                                    } else {
                                        "✖ गलत उत्तर — सही जवाब: '${q.options[q.correctIndex]}'\n${q.explanationHindi}"
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (right) CyberMint else CyberCoral
                                )

                                if (!right) {
                                    OutlinedButton(
                                        onClick = {
                                            onAskAiExplain(
                                                "डेली क्विज़ में मैंने '${q.questionHindi}' का गलत उत्तर दिया। कृपया मुझे आसान हिंदी में उदाहरण के साथ समझाएं।",
                                                dailyQuizState.topicTitle
                                            )
                                        },
                                        border = BorderStroke(1.dp, CyberMint),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = CyberMint, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("AI गुरु से गलत उत्तर समझें", color = CyberMint)
                                    }
                                }

                                Button(
                                    onClick = onNextQuestion,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = CyberMint,
                                        contentColor = CyberObsidian
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("daily_quiz_next_button")
                                ) {
                                    Text(
                                        text = if (dailyQuizState.currentIndex + 1 < dailyQuizState.questions.size) {
                                            "अगला प्रश्न →"
                                        } else {
                                            "परिणाम देखें और XP पाएं"
                                        },
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                is DailyQuizState.Completed -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
                        border = BorderStroke(1.dp, CyberMint),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.EmojiEvents,
                                contentDescription = "Trophy",
                                tint = CyberAmber,
                                modifier = Modifier.size(48.dp)
                            )
                            Text(
                                text = "क्विज़ पूरा हुआ!",
                                style = MaterialTheme.typography.headlineSmall,
                                color = CyberMint
                            )
                            Text(
                                text = "सही उत्तर: ${dailyQuizState.correctCount} / ${dailyQuizState.totalCount}",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "+${dailyQuizState.xpEarned} XP आपके खाते में जोड़े गए!",
                                style = MaterialTheme.typography.titleMedium,
                                color = CyberAmber,
                                fontWeight = FontWeight.Bold
                            )
                            Button(
                                onClick = onResetQuiz,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CyberMint,
                                    contentColor = CyberObsidian
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("daily_quiz_again_button")
                            ) {
                                Text("एक और क्विज़ खेलें", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                is DailyQuizState.Error -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = dailyQuizState.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CyberCoral
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Button(
                                    onClick = { onStartCuratedQuiz(selectedLevel) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = CyberCyan,
                                        contentColor = CyberObsidian
                                    )
                                ) {
                                    Text("कोर्स क्विज़ खेलें")
                                }
                                OutlinedButton(onClick = onResetQuiz) {
                                    Text("वापस", color = CyberMint)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Quiz History
        if (history.isNotEmpty()) {
            item {
                Text(
                    text = "हाल के क्विज़ परिणाम (Synced)",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                )
            }
            items(history, key = { it.id.ifBlank { "${it.topicTitle}_${it.xpEarned}_${it.correctCount}" } }) { attempt ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
                    border = BorderStroke(1.dp, CyberSurfaceBorder),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = attempt.topicTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Level ${attempt.levelNumber} • सही: ${attempt.correctCount}/${attempt.totalCount}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            color = CyberAmber.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "+${attempt.xpEarned} XP",
                                style = MaterialTheme.typography.labelLarge,
                                color = CyberAmber,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
