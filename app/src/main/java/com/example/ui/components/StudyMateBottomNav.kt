package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AppTab
import com.example.ui.theme.SleekPurpleContainer
import com.example.ui.theme.SleekPurpleOnContainer

data class NavItem(
    val tab: AppTab,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val emoji: String,
    val testTag: String
)

@Composable
fun StudyMateBottomNav(
    currentTab: AppTab,
    onTabSelected: (AppTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        NavItem(AppTab.HOME, Icons.Filled.Home, Icons.Outlined.Home, "🏠", "nav_home"),
        NavItem(AppTab.SUBJECTS, Icons.Filled.AutoStories, Icons.Outlined.AutoStories, "📚", "nav_subjects"),
        NavItem(AppTab.NOTES, Icons.Filled.Description, Icons.Outlined.Description, "📝", "nav_notes"),
        NavItem(AppTab.QUIZ, Icons.Filled.Quiz, Icons.Outlined.Quiz, "🎯", "nav_quiz"),
        NavItem(AppTab.TIMER, Icons.Filled.AccessTime, Icons.Outlined.AccessTime, "⏱️", "nav_timer")
    )

    Column(modifier = modifier) {
        HorizontalDivider(
            color = Color(0xFFDDE2EE),
            thickness = 1.dp
        )
        NavigationBar(
            windowInsets = WindowInsets.navigationBars,
            containerColor = Color(0xFFF3EDF7),
            contentColor = MaterialTheme.colorScheme.onSurface,
            tonalElevation = 0.dp
        ) {
            items.forEach { item ->
                val isSelected = currentTab == item.tab
                NavigationBarItem(
                    modifier = Modifier.testTag(item.testTag),
                    selected = isSelected,
                    onClick = { onTabSelected(item.tab) },
                    icon = {
                        if (isSelected) {
                            Box(
                                modifier = Modifier
                                    .size(width = 48.dp, height = 30.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(SleekPurpleContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = item.selectedIcon,
                                    contentDescription = item.tab.title,
                                    tint = SleekPurpleOnContainer,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        } else {
                            Icon(
                                imageVector = item.unselectedIcon,
                                contentDescription = item.tab.title,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    },
                    label = {
                        Text(
                            text = item.tab.title,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent,
                        selectedIconColor = SleekPurpleOnContainer,
                        selectedTextColor = Color(0xFF1D192B),
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }
        }
    }
}
