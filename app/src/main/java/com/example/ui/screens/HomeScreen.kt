package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.SubjectsData
import com.example.ui.AppTab
import com.example.ui.StudyViewModel
import com.example.ui.theme.SleekBlueBorder
import com.example.ui.theme.SleekBlueContainer
import com.example.ui.theme.SleekBlueOnContainer
import com.example.ui.theme.SleekGreenBorder
import com.example.ui.theme.SleekGreenContainer
import com.example.ui.theme.SleekGreenOnContainer
import com.example.ui.theme.SleekLightDivider
import com.example.ui.theme.SleekLightOutline
import com.example.ui.theme.SleekPinkBorder
import com.example.ui.theme.SleekPinkContainer
import com.example.ui.theme.SleekPinkOnContainer
import com.example.ui.theme.SleekPurpleContainer
import com.example.ui.theme.SleekPurpleLight
import com.example.ui.theme.SleekPurpleOnContainer
import com.example.ui.theme.SleekPurplePrimary

@Composable
fun HomeScreen(
    viewModel: StudyViewModel,
    modifier: Modifier = Modifier
) {
    val notes by viewModel.allNotes.collectAsStateWithLifecycle()
    val timerState by viewModel.timerState.collectAsStateWithLifecycle()

    val minutes = timerState.remainingSeconds / 60
    val seconds = timerState.remainingSeconds % 60
    val timerBadgeText = String.format("%02d:%02d", minutes, seconds)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Active Session Hero Banner
        item {
            Spacer(modifier = Modifier.height(2.dp))
            ActiveSessionCard(
                timerText = timerBadgeText,
                isRunning = timerState.isRunning,
                onStartSession = { viewModel.startSubjectTimer() }
            )
        }

        // 2x2 Grid of Sleek Pastel Cards (Subjects, Notes, Quiz, Timer)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SleekGridCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_card_subjects"),
                    containerColor = SleekPurpleContainer,
                    borderColor = Color(0xFFD0BCFF).copy(alpha = 0.4f),
                    textColor = SleekPurpleOnContainer,
                    emoji = "📚",
                    title = "Subjects",
                    subtitle = "${SubjectsData.allSubjects.size} Total",
                    onClick = { viewModel.navigateTo(AppTab.SUBJECTS) }
                )

                SleekGridCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_card_notes"),
                    containerColor = SleekBlueContainer,
                    borderColor = SleekBlueBorder.copy(alpha = 0.4f),
                    textColor = SleekBlueOnContainer,
                    emoji = "📝",
                    title = "Notes",
                    subtitle = "${notes.size} Saved",
                    onClick = { viewModel.navigateTo(AppTab.NOTES) }
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SleekGridCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_card_quiz"),
                    containerColor = SleekPinkContainer,
                    borderColor = SleekPinkBorder.copy(alpha = 0.4f),
                    textColor = SleekPinkOnContainer,
                    emoji = "🎯",
                    title = "Quiz",
                    subtitle = "Active Recall",
                    onClick = { viewModel.navigateTo(AppTab.QUIZ) }
                )

                SleekGridCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_card_timer"),
                    containerColor = SleekGreenContainer,
                    borderColor = SleekGreenBorder.copy(alpha = 0.4f),
                    textColor = SleekGreenOnContainer,
                    emoji = "⏱️",
                    title = "Timer",
                    subtitle = "${timerState.completedSessions} Focus Done",
                    onClick = { viewModel.navigateTo(AppTab.TIMER) }
                )
            }
        }

        // Quick Resume Section
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "QUICK RESUME",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SleekLightOutline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        QuickResumeItem(
                            emoji = "📐",
                            iconBg = Color(0xFFFFDAD6),
                            title = "Mathematics Quiz",
                            subtitle = "Calculus & Geometry challenge",
                            onClick = { viewModel.startSubjectQuiz("math") }
                        )

                        HorizontalDivider(
                            color = SleekLightDivider,
                            thickness = 1.dp
                        )

                        QuickResumeItem(
                            emoji = "⚛️",
                            iconBg = Color(0xFFD3E3FD),
                            title = "Physics Notes",
                            subtitle = "Kinematics & Newton's Laws",
                            onClick = { viewModel.startSubjectNotes("Physics") }
                        )

                        HorizontalDivider(
                            color = SleekLightDivider,
                            thickness = 1.dp
                        )

                        QuickResumeItem(
                            emoji = "🧬",
                            iconBg = Color(0xFFCEEAD6),
                            title = "Biology Review",
                            subtitle = "Cellular Organelles cheat sheet",
                            onClick = { viewModel.startSubjectNotes("Biology") }
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ActiveSessionCard(
    timerText: String,
    isRunning: Boolean,
    onStartSession: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = SleekPurplePrimary
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            SleekPurplePrimary,
                            SleekPurpleLight
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "ACTIVE SESSION",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                letterSpacing = 1.5.sp,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Advanced Calculus & STEM",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = if (isRunning) "Deep focus mode in progress" else "Deep focus mode active",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        )
                    }

                    // Glassmorphism Timer Badge
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.22f),
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text(
                            text = timerText,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            ),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onStartSession,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = SleekPurpleOnContainer
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.testTag("hero_start_timer_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isRunning) "Resume Session" else "Start 25m Focus Block",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun SleekGridCard(
    modifier: Modifier = Modifier,
    containerColor: Color,
    borderColor: Color,
    textColor: Color,
    emoji: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .aspectRatio(1.15f)
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = containerColor
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = emoji,
                    fontSize = 22.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
            )

            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
private fun QuickResumeItem(
    emoji: String,
    iconBg: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }

        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.outline,
            modifier = Modifier.size(16.dp)
        )
    }
}
