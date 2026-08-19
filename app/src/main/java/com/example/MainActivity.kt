package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppDatabase
import com.example.data.StudyRepository
import com.example.ui.AppTab
import com.example.ui.StudyViewModel
import com.example.ui.StudyViewModelFactory
import com.example.ui.components.StudyMateBottomNav
import com.example.ui.components.StudyMateTopBar
import com.example.ui.screens.AboutDialog
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.NotesScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SubjectsScreen
import com.example.ui.screens.TimerScreen
import com.example.ui.theme.StudyMateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val database = AppDatabase.getDatabase(context)
            val repository = StudyRepository(database.noteDao())
            val viewModel: StudyViewModel = viewModel(
                factory = StudyViewModelFactory(repository)
            )

            StudyMateTheme {
                StudyMateApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun StudyMateApp(viewModel: StudyViewModel) {
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val showAbout by viewModel.showAboutDialog.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            StudyMateTopBar(
                onAboutClick = { viewModel.setAboutDialogVisible(true) }
            )
        },
        bottomBar = {
            StudyMateBottomNav(
                currentTab = currentTab,
                onTabSelected = { viewModel.navigateTo(it) }
            )
        }
    ) { innerPadding ->
        AnimatedContent(
            targetState = currentTab,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "ScreenTransition",
            modifier = Modifier.padding(innerPadding)
        ) { tab ->
            when (tab) {
                AppTab.HOME -> HomeScreen(viewModel = viewModel)
                AppTab.SUBJECTS -> SubjectsScreen(viewModel = viewModel)
                AppTab.NOTES -> NotesScreen(viewModel = viewModel)
                AppTab.QUIZ -> QuizScreen(viewModel = viewModel)
                AppTab.TIMER -> TimerScreen(viewModel = viewModel)
            }
        }

        if (showAbout) {
            AboutDialog(
                onDismiss = { viewModel.setAboutDialogVisible(false) }
            )
        }
    }
}
