package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CourseLevel
import com.example.data.CurriculumData
import com.example.data.LessonItem
import com.example.data.SafeLabChallenge
import com.example.data.UserProfile
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCoral
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberMint
import com.example.ui.theme.CyberObsidian
import com.example.ui.theme.CyberSurfaceBorder
import com.example.ui.theme.CyberSurfaceElevated

@Composable
fun CoursesScreen(
    profileState: UiState<UserProfile>,
    onOpenLesson: (LessonItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val completedIds = (profileState as? UiState.Success)?.data?.completedLessonIds.orEmpty()
    var expandedLevel by remember { mutableIntStateOf(1) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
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
                    text = "7-Level हिंदी हैकिंग कोर्स",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Beginner से Advanced Expert तक Step-by-Step रोडमैप",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        items(CurriculumData.levels, key = { it.levelNumber }) { level ->
            val isExpanded = expandedLevel == level.levelNumber
            val doneCount = level.lessons.count { completedIds.contains(it.id) }
            LevelAccordionCard(
                level = level,
                doneCount = doneCount,
                isExpanded = isExpanded,
                completedLessonIds = completedIds,
                onToggle = {
                    expandedLevel = if (isExpanded) -1 else level.levelNumber
                },
                onOpenLesson = onOpenLesson
            )
        }
    }
}

@Composable
private fun LevelAccordionCard(
    level: CourseLevel,
    doneCount: Int,
    isExpanded: Boolean,
    completedLessonIds: List<String>,
    onToggle: () -> Unit,
    onOpenLesson: (LessonItem) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
        border = BorderStroke(
            1.dp,
            if (isExpanded) CyberMint.copy(alpha = 0.6f) else CyberSurfaceBorder
        ),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 720.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .testTag("level_header_${level.levelNumber}"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = CyberMint.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = level.badgeLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = CyberMint,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = "$doneCount/${level.lessons.size} पूर्ण",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyberAmber
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${level.titleEnglish}: ${level.titleHindi}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = level.descriptionHindi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = CyberMint
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier.padding(top = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    level.lessons.forEach { lesson ->
                        val isDone = completedLessonIds.contains(lesson.id)
                        Surface(
                            color = CyberObsidian.copy(alpha = 0.65f),
                            border = BorderStroke(
                                1.dp,
                                if (isDone) CyberMint.copy(alpha = 0.45f) else CyberSurfaceBorder
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenLesson(lesson) }
                                .testTag("lesson_card_${lesson.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (isDone) Icons.Filled.CheckCircle else Icons.Filled.PlayCircle,
                                    contentDescription = null,
                                    tint = if (isDone) CyberMint else CyberCyan,
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = lesson.titleHindi,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${lesson.subtitleEnglish} • ${lesson.durationMinutes} min • +${lesson.xpReward} XP",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LessonDetailScreen(
    lesson: LessonItem,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onLaunchLab: (SafeLabChallenge) -> Unit,
    onAskAiTeacher: (String, String) -> Unit,
    onMarkCompleted: (LessonItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedAnswers = remember(lesson.id) { mutableStateMapOf<String, Int>() }
    val matchingLab = remember(lesson.labId) {
        CurriculumData.safeLabs.firstOrNull { it.id == lesson.labId }
            ?: CurriculumData.safeLabs.first()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 720.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("lesson_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "वापस जाएं",
                        tint = CyberMint
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Level ${lesson.levelNumber} • ${lesson.subtitleEnglish}",
                        style = MaterialTheme.typography.labelSmall,
                        color = CyberCyan
                    )
                    Text(
                        text = lesson.titleHindi,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // Concept Card
            LessonSectionCard(
                title = "1. आसान भाषा में समझें",
                body = lesson.conceptHindi,
                accent = CyberMint
            )

            // Step-by-Step Practical Example Card
            LessonSectionCard(
                title = "2. Step-by-Step प्रैक्टिकल उदाहरण",
                body = lesson.stepByStepExampleHindi,
                accent = CyberCyan
            )

            // Platform Tip
            LessonSectionCard(
                title = "3. Windows 11 + Android टिप",
                body = lesson.platformTipHindi,
                accent = CyberAmber
            )

            // Safe Virtual Lab Card
            Card(
                colors = CardDefaults.cardColors(containerColor = CyberCyan.copy(alpha = 0.08f)),
                border = BorderStroke(1.dp, CyberCyan.copy(alpha = 0.45f)),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Terminal,
                            contentDescription = null,
                            tint = CyberCyan
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "4. सुरक्षित Virtual Lab अभ्यास",
                            style = MaterialTheme.typography.titleMedium,
                            color = CyberCyan,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = lesson.labGoalHindi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "कमांड सुझाव: ${lesson.labCommandHint}",
                        style = MaterialTheme.typography.labelSmall,
                        color = CyberMint
                    )
                    Button(
                        onClick = { onLaunchLab(matchingLab) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CyberCyan,
                            contentColor = CyberObsidian
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("launch_lesson_lab_button")
                    ) {
                        Icon(Icons.Filled.Terminal, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Practice Terminal खोलें (+35 XP)")
                    }
                }
            }

            // Inline Lesson Quiz
            Card(
                colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
                border = BorderStroke(1.dp, CyberSurfaceBorder),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Quiz, contentDescription = null, tint = CyberAmber)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "5. पाठ प्रश्नोत्तरी (Lesson Quiz)",
                            style = MaterialTheme.typography.titleMedium,
                            color = CyberAmber,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    lesson.quiz.forEachIndexed { qIdx, question ->
                        val chosen = selectedAnswers[question.id]
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "प्रश्न ${qIdx + 1}: ${question.questionHindi}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            question.options.forEachIndexed { optIdx, optText ->
                                val isChosen = chosen == optIdx
                                val isCorrectOpt = optIdx == question.correctIndex
                                val bgColor = when {
                                    chosen == null -> CyberObsidian.copy(alpha = 0.5f)
                                    isCorrectOpt -> CyberMint.copy(alpha = 0.16f)
                                    isChosen -> CyberCoral.copy(alpha = 0.16f)
                                    else -> CyberObsidian.copy(alpha = 0.35f)
                                }
                                val borderColor = when {
                                    chosen == null -> CyberSurfaceBorder
                                    isCorrectOpt -> CyberMint
                                    isChosen -> CyberCoral
                                    else -> CyberSurfaceBorder
                                }

                                Surface(
                                    color = bgColor,
                                    border = BorderStroke(1.dp, borderColor),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = chosen == null) {
                                            selectedAnswers[question.id] = optIdx
                                        }
                                        .testTag("lesson_quiz_opt_${question.id}_$optIdx")
                                ) {
                                    Text(
                                        text = optText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }

                            if (chosen != null) {
                                val right = chosen == question.correctIndex
                                Text(
                                    text = if (right) {
                                        "✔ सही उत्तर! ${question.explanationHindi}"
                                    } else {
                                        "✖ गलत उत्तर — सही व्याख्या: ${question.explanationHindi}"
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (right) CyberMint else CyberCoral
                                )
                                if (!right) {
                                    OutlinedButton(
                                        onClick = {
                                            onAskAiTeacher(
                                                "मैंने इस प्रश्न का गलत उत्तर चुना: '${question.questionHindi}' (मेरा उत्तर: '${question.options[chosen]}'). कृपया मुझे आसान हिंदी में समझाएं कि सही उत्तर क्यों सही है?",
                                                lesson.titleHindi
                                            )
                                        },
                                        border = BorderStroke(1.dp, CyberMint),
                                        modifier = Modifier.height(44.dp)
                                    ) {
                                        Icon(
                                            Icons.Filled.AutoAwesome,
                                            contentDescription = null,
                                            tint = CyberMint,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("AI गुरु से विस्तार से समझें", color = CyberMint)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Ask AI Teacher + Complete Lesson Actions
            OutlinedButton(
                onClick = {
                    onAskAiTeacher(
                        "मुझे '${lesson.titleHindi}' को एक और सरल उदाहरण और Windows 11 / Android प्रैक्टिस स्टेप्स के साथ समझाएं।",
                        lesson.titleHindi
                    )
                },
                border = BorderStroke(1.dp, CyberMint),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("ask_ai_about_lesson_button")
            ) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = CyberMint)
                Spacer(modifier = Modifier.width(8.dp))
                Text("AI गुरु (001) से इस पाठ पर पूछें", color = CyberMint)
            }

            Button(
                onClick = { onMarkCompleted(lesson) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isCompleted) CyberSurfaceElevated else CyberMint,
                    contentColor = if (isCompleted) CyberMint else CyberObsidian
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("complete_lesson_button")
            ) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isCompleted) "पाठ पूर्ण ✔ (+${lesson.xpReward} XP अर्जित)" else "पाठ पूरा करें (+${lesson.xpReward} XP)",
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun LessonSectionCard(
    title: String,
    body: String,
    accent: androidx.compose.ui.graphics.Color
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
        border = BorderStroke(1.dp, CyberSurfaceBorder),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = accent,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
