package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.Note
import com.example.data.StudyRepository
import com.example.model.QuizQuestion
import com.example.model.QuizRepository
import com.example.model.Subject
import com.example.model.SubjectsData
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppTab(val title: String) {
    HOME("Home"),
    SUBJECTS("Subjects"),
    NOTES("Notes"),
    QUIZ("Quiz"),
    TIMER("Timer")
}

enum class TimerMode(val label: String, val defaultMinutes: Int) {
    FOCUS("Focus (25m)", 25),
    SHORT_BREAK("Short Break (5m)", 5),
    LONG_BREAK("Long Break (15m)", 15),
    CUSTOM("Custom", 30)
}

data class QuizUiState(
    val currentQuestions: List<QuizQuestion> = QuizRepository.sampleQuestions,
    val selectedSubjectFilter: String = "All", // "All" or subjectId
    val currentQuestionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isSubmitted: Boolean = false,
    val isCorrect: Boolean = false,
    val score: Int = 0,
    val isQuizFinished: Boolean = false,
    val questionHistory: List<QuizAnswerRecord> = emptyList()
)

data class QuizAnswerRecord(
    val question: QuizQuestion,
    val selectedOptionIndex: Int?,
    val isCorrect: Boolean
)

data class TimerUiState(
    val mode: TimerMode = TimerMode.FOCUS,
    val totalSeconds: Int = 25 * 60,
    val remainingSeconds: Int = 25 * 60,
    val isRunning: Boolean = false,
    val isPaused: Boolean = false,
    val completedSessions: Int = 0,
    val customMinutes: Int = 30
)

class StudyViewModel(private val repository: StudyRepository) : ViewModel() {

    init {
        viewModelScope.launch {
            repository.initializeSampleNotesIfEmpty()
        }
    }

    // Navigation
    private val _currentTab = MutableStateFlow(AppTab.HOME)
    val currentTab: StateFlow<AppTab> = _currentTab.asStateFlow()

    fun navigateTo(tab: AppTab) {
        _currentTab.value = tab
    }

    // Selected Subject for detail modal
    private val _selectedSubject = MutableStateFlow<Subject?>(null)
    val selectedSubject: StateFlow<Subject?> = _selectedSubject.asStateFlow()

    fun selectSubject(subject: Subject?) {
        _selectedSubject.value = subject
    }

    // About Dialog State
    private val _showAboutDialog = MutableStateFlow(false)
    val showAboutDialog: StateFlow<Boolean> = _showAboutDialog.asStateFlow()

    fun setAboutDialogVisible(visible: Boolean) {
        _showAboutDialog.value = visible
    }

    // Notes State
    val allNotes: StateFlow<List<Note>> = repository.allNotes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _noteSearchQuery = MutableStateFlow("")
    val noteSearchQuery: StateFlow<String> = _noteSearchQuery.asStateFlow()

    private val _selectedNoteSubjectFilter = MutableStateFlow("All")
    val selectedNoteSubjectFilter: StateFlow<String> = _selectedNoteSubjectFilter.asStateFlow()

    val filteredNotes: StateFlow<List<Note>> = combine(
        allNotes,
        _noteSearchQuery,
        _selectedNoteSubjectFilter
    ) { notes, query, subjectFilter ->
        notes.filter { note ->
            val matchesQuery = query.isBlank() ||
                    note.title.contains(query, ignoreCase = true) ||
                    note.content.contains(query, ignoreCase = true)
            val matchesSubject = subjectFilter == "All" || note.subjectName.equals(subjectFilter, ignoreCase = true)
            matchesQuery && matchesSubject
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setNoteSearchQuery(query: String) {
        _noteSearchQuery.value = query
    }

    fun setNoteSubjectFilter(subject: String) {
        _selectedNoteSubjectFilter.value = subject
    }

    fun saveNote(id: Long = 0, title: String, content: String, subjectName: String, colorHex: Long, isPinned: Boolean) {
        viewModelScope.launch {
            if (id == 0L) {
                repository.insert(
                    Note(
                        title = title.trim(),
                        content = content.trim(),
                        subjectName = subjectName,
                        colorHex = colorHex,
                        isPinned = isPinned,
                        createdAt = System.currentTimeMillis(),
                        updatedAt = System.currentTimeMillis()
                    )
                )
            } else {
                repository.update(
                    Note(
                        id = id,
                        title = title.trim(),
                        content = content.trim(),
                        subjectName = subjectName,
                        colorHex = colorHex,
                        isPinned = isPinned,
                        updatedAt = System.currentTimeMillis()
                    )
                )
            }
        }
    }

    fun togglePinNote(note: Note) {
        viewModelScope.launch {
            repository.update(note.copy(isPinned = !note.isPinned, updatedAt = System.currentTimeMillis()))
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.delete(note)
        }
    }

    // Active Note being edited
    private val _editingNote = MutableStateFlow<Note?>(null)
    val editingNote: StateFlow<Note?> = _editingNote.asStateFlow()

    private val _isNoteEditorOpen = MutableStateFlow(false)
    val isNoteEditorOpen: StateFlow<Boolean> = _isNoteEditorOpen.asStateFlow()

    fun openNoteEditor(note: Note? = null, defaultSubject: String? = null) {
        _editingNote.value = note ?: if (defaultSubject != null) {
            Note(title = "", content = "", subjectName = defaultSubject)
        } else null
        _isNoteEditorOpen.value = true
    }

    fun closeNoteEditor() {
        _isNoteEditorOpen.value = false
        _editingNote.value = null
    }

    // Quiz State
    private val _quizState = MutableStateFlow(QuizUiState())
    val quizState: StateFlow<QuizUiState> = _quizState.asStateFlow()

    fun filterQuizBySubject(subjectId: String) {
        val filtered = if (subjectId == "All") {
            QuizRepository.sampleQuestions
        } else {
            QuizRepository.sampleQuestions.filter { it.subjectId == subjectId }
        }
        val questions = if (filtered.isEmpty()) QuizRepository.sampleQuestions else filtered
        _quizState.value = QuizUiState(
            currentQuestions = questions,
            selectedSubjectFilter = subjectId,
            currentQuestionIndex = 0,
            selectedOptionIndex = null,
            isSubmitted = false,
            isCorrect = false,
            score = 0,
            isQuizFinished = false,
            questionHistory = emptyList()
        )
    }

    fun selectQuizOption(index: Int) {
        if (!_quizState.value.isSubmitted) {
            _quizState.value = _quizState.value.copy(selectedOptionIndex = index)
        }
    }

    fun submitQuizAnswer() {
        val state = _quizState.value
        if (state.selectedOptionIndex == null || state.isSubmitted) return

        val currentQ = state.currentQuestions.getOrNull(state.currentQuestionIndex) ?: return
        val isCorrect = state.selectedOptionIndex == currentQ.correctOptionIndex
        val newScore = if (isCorrect) state.score + 1 else state.score
        val newHistory = state.questionHistory + QuizAnswerRecord(
            question = currentQ,
            selectedOptionIndex = state.selectedOptionIndex,
            isCorrect = isCorrect
        )

        _quizState.value = state.copy(
            isSubmitted = true,
            isCorrect = isCorrect,
            score = newScore,
            questionHistory = newHistory
        )
    }

    fun nextQuizQuestion() {
        val state = _quizState.value
        if (state.currentQuestionIndex + 1 < state.currentQuestions.size) {
            _quizState.value = state.copy(
                currentQuestionIndex = state.currentQuestionIndex + 1,
                selectedOptionIndex = null,
                isSubmitted = false,
                isCorrect = false
            )
        } else {
            _quizState.value = state.copy(isQuizFinished = true)
        }
    }

    fun restartQuiz() {
        filterQuizBySubject(_quizState.value.selectedSubjectFilter)
    }

    // Study Timer State & Coroutine
    private val _timerState = MutableStateFlow(TimerUiState())
    val timerState: StateFlow<TimerUiState> = _timerState.asStateFlow()

    private var timerJob: Job? = null

    fun setTimerMode(mode: TimerMode) {
        stopTimerInternal()
        val totalSecs = when (mode) {
            TimerMode.CUSTOM -> _timerState.value.customMinutes * 60
            else -> mode.defaultMinutes * 60
        }
        _timerState.value = _timerState.value.copy(
            mode = mode,
            totalSeconds = totalSecs,
            remainingSeconds = totalSecs,
            isRunning = false,
            isPaused = false
        )
    }

    fun setCustomMinutes(minutes: Int) {
        val clamped = minutes.coerceIn(1, 180)
        _timerState.value = _timerState.value.copy(
            customMinutes = clamped,
            mode = TimerMode.CUSTOM,
            totalSeconds = clamped * 60,
            remainingSeconds = clamped * 60,
            isRunning = false,
            isPaused = false
        )
    }

    fun startTimer() {
        if (_timerState.value.isRunning) return

        _timerState.value = _timerState.value.copy(
            isRunning = true,
            isPaused = false
        )

        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_timerState.value.remainingSeconds > 0 && _timerState.value.isRunning) {
                delay(1000)
                val currentRem = _timerState.value.remainingSeconds - 1
                if (currentRem <= 0) {
                    val completed = if (_timerState.value.mode == TimerMode.FOCUS) {
                        _timerState.value.completedSessions + 1
                    } else _timerState.value.completedSessions

                    _timerState.value = _timerState.value.copy(
                        remainingSeconds = 0,
                        isRunning = false,
                        isPaused = false,
                        completedSessions = completed
                    )
                    break
                } else {
                    _timerState.value = _timerState.value.copy(remainingSeconds = currentRem)
                }
            }
        }
    }

    fun pauseTimer() {
        if (!_timerState.value.isRunning) return
        timerJob?.cancel()
        _timerState.value = _timerState.value.copy(
            isRunning = false,
            isPaused = true
        )
    }

    fun resetTimer() {
        stopTimerInternal()
        val totalSecs = _timerState.value.totalSeconds
        _timerState.value = _timerState.value.copy(
            remainingSeconds = totalSecs,
            isRunning = false,
            isPaused = false
        )
    }

    fun stopTimer() {
        resetTimer()
    }

    private fun stopTimerInternal() {
        timerJob?.cancel()
        timerJob = null
    }

    // Quick Action shortcuts from Home / Subject cards
    fun startSubjectNotes(subjectName: String) {
        _selectedNoteSubjectFilter.value = subjectName
        _currentTab.value = AppTab.NOTES
        openNoteEditor(defaultSubject = subjectName)
    }

    fun startSubjectQuiz(subjectId: String) {
        filterQuizBySubject(subjectId)
        _currentTab.value = AppTab.QUIZ
    }

    fun startSubjectTimer() {
        setTimerMode(TimerMode.FOCUS)
        _currentTab.value = AppTab.TIMER
        startTimer()
    }

    override fun onCleared() {
        super.onCleared()
        stopTimerInternal()
    }
}

class StudyViewModelFactory(private val repository: StudyRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(StudyViewModel::class.java)) {
            return StudyViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
