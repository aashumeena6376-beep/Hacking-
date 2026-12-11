package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumData
import com.example.data.LessonItem
import com.example.data.ProgressRepository
import com.example.data.UserProfile
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCoral
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberMint
import com.example.ui.theme.CyberObsidian
import com.example.ui.theme.CyberSurfaceBorder
import com.example.ui.theme.CyberSurfaceElevated

@Composable
fun HomeScreen(
    profileState: UiState<UserProfile>,
    onOpenLesson: (LessonItem) -> Unit,
    onNavigateTab: (String) -> Unit,
    onSignOutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val allLessons = CurriculumData.levels.flatMap { it.lessons }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (profileState) {
            is UiState.Loading -> {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = CyberMint)
                    }
                }
            }

            is UiState.Error -> {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Text(
                            text = profileState.message,
                            color = CyberCoral,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }

            is UiState.Success -> {
                val profile = profileState.data
                val nextLesson = allLessons.firstOrNull { !profile.completedLessonIds.contains(it.id) }
                    ?: allLessons.first()
                val isFirstLesson = profile.completedLessonIds.isEmpty()
                val nextLevelXp = ProgressRepository.nextLevelXpThreshold(profile.levelNumber.toInt())
                val progressFraction = (profile.xp.toFloat() / nextLevelXp.toFloat()).coerceIn(0f, 1f)

                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.img_ai_teacher_avatar),
                                contentDescription = "HACKING MASTER 001",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .border(1.5.dp, CyberMint, CircleShape)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "नमस्ते, ${profile.displayName}",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = "HACKING MASTER 001 • Level ${profile.levelNumber}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyberMint
                                )
                            }
                        }

                        IconButton(
                            onClick = onSignOutClick,
                            modifier = Modifier.testTag("sign_out_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Logout,
                                contentDescription = stringResource(R.string.sign_out),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Hero XP & Level Banner
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
                        border = BorderStroke(1.dp, CyberSurfaceBorder),
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            Image(
                                painter = painterResource(id = R.drawable.img_cyber_hero),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .matchParentSize()
                                    .clip(RoundedCornerShape(22.dp))
                            )
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(
                                                CyberObsidian.copy(alpha = 0.65f),
                                                CyberObsidian.copy(alpha = 0.94f)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = CyberMint.copy(alpha = 0.16f),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = "XP: ${profile.xp} / $nextLevelXp",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = CyberMint,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Filled.LocalFireDepartment,
                                            contentDescription = "Streak",
                                            tint = CyberAmber,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "${profile.streakDays} दिन स्ट्रीक",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = CyberAmber
                                        )
                                    }
                                }

                                LinearProgressIndicator(
                                    progress = { progressFraction },
                                    color = CyberMint,
                                    trackColor = CyberSurfaceBorder,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    StatPill("पाठ पूर्ण", "${profile.completedLessonIds.size}/${allLessons.size}")
                                    StatPill("लैब पूर्ण", "${profile.completedLabIds.size}/${CurriculumData.safeLabs.size}")
                                    StatPill("अंतिम क्विज़", "${profile.lastQuizScore}%")
                                }

                                Button(
                                    onClick = { onOpenLesson(nextLesson) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = CyberMint,
                                        contentColor = CyberObsidian
                                    ),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("start_next_lesson_button")
                                ) {
                                    Text(
                                        text = if (isFirstLesson) {
                                            "शुरुआत करें: Lesson 1 (Computer Basics)"
                                        } else {
                                            "जारी रखें: ${nextLesson.titleHindi}"
                                        },
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Quick Actions 2x2
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "प्रशिक्षण केंद्र (Training Modules)",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            QuickFeatureCard(
                                title = "AI गुरु (001)",
                                subtitle = "हिंदी में लाइव पूछें",
                                icon = Icons.Filled.AutoAwesome,
                                accent = CyberMint,
                                onClick = { onNavigateTab("teacher") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("quick_ai_teacher")
                            )
                            QuickFeatureCard(
                                title = "Practice Terminal",
                                subtitle = "Safe Virtual Lab",
                                icon = Icons.Filled.Terminal,
                                accent = CyberCyan,
                                onClick = { onNavigateTab("terminal") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("quick_terminal")
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            QuickFeatureCard(
                                title = "डेली क्विज़",
                                subtitle = "AI प्रश्न और XP कमाएं",
                                icon = Icons.Filled.Quiz,
                                accent = CyberAmber,
                                onClick = { onNavigateTab("quiz") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("quick_daily_quiz")
                            )
                            QuickFeatureCard(
                                title = "7-Level कोर्स",
                                subtitle = "Basics → Expert",
                                icon = Icons.Filled.MenuBook,
                                accent = CyberMint,
                                onClick = { onNavigateTab("learn") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("quick_courses")
                            )
                        }
                    }
                }

                // Suggested Learning Path Card
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
                        border = BorderStroke(1.dp, CyberSurfaceBorder),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Security,
                                    contentDescription = null,
                                    tint = CyberCyan,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "सुझाया गया सीखने का क्रम",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = CyberCyan
                                )
                            }
                            Text(
                                text = "Computer Basics → Networking → Linux → Ethical Hacking → Web → Android → Defense",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "पहले मजबूत नींव बनाएं, फिर हर पाठ के बाद Virtual Lab और Quiz पूरा करें।",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Safety Rules Card
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CyberAmber.copy(alpha = 0.08f)),
                        border = BorderStroke(1.dp, CyberAmber.copy(alpha = 0.35f)),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Shield,
                                contentDescription = "Safety Rules",
                                tint = CyberAmber,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "सुरक्षा और नैतिक नियम (Safety Rules)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = CyberAmber
                                )
                                Text(
                                    text = "• केवल अधिकृत सिस्टम और इस ऐप की Virtual Lab पर अभ्यास करें।\n• किसी के अकाउंट, पासवर्ड या Wi-Fi की अनधिकृत जांच न करें।",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatPill(label: String, value: String) {
    Column(horizontalAlignment = Alignment.Start) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun QuickFeatureCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CyberSurfaceElevated),
        border = BorderStroke(1.dp, CyberSurfaceBorder),
        shape = RoundedCornerShape(18.dp),
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                color = accent.copy(alpha = 0.14f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
