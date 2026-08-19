package com.example.data

import kotlinx.coroutines.flow.Flow

class StudyRepository(private val noteDao: NoteDao) {

    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()

    fun getNotesBySubject(subject: String): Flow<List<Note>> =
        noteDao.getNotesBySubject(subject)

    fun searchNotes(query: String): Flow<List<Note>> =
        noteDao.searchNotes(query)

    suspend fun getNoteById(id: Long): Note? = noteDao.getNoteById(id)

    suspend fun insert(note: Note): Long = noteDao.insertNote(note)

    suspend fun update(note: Note) = noteDao.updateNote(note)

    suspend fun delete(note: Note) = noteDao.deleteNote(note)

    suspend fun deleteById(id: Long) = noteDao.deleteNoteById(id)

    suspend fun initializeSampleNotesIfEmpty() {
        if (noteDao.getNotesCount() == 0) {
            val defaultNotes = listOf(
                Note(
                    title = "Quadratic Equations Master Method",
                    content = "Standard Form: ax² + bx + c = 0.\nDiscriminant D = b² - 4ac.\n• If D > 0: Two distinct real roots.\n• If D = 0: One real repeated root.\n• If D < 0: Two complex roots.",
                    subjectName = "Mathematics",
                    colorHex = 0xFFDBEAFE,
                    isPinned = true
                ),
                Note(
                    title = "Newton's 3 Laws of Motion",
                    content = "1. Law of Inertia: An object at rest stays at rest unless acted upon by an external net force.\n2. F = m × a (Force = Mass × Acceleration).\n3. Action-Reaction: For every action, there is an equal and opposite reaction.",
                    subjectName = "Physics",
                    colorHex = 0xFFF3E8FF,
                    isPinned = true
                ),
                Note(
                    title = "Cellular Organelles Cheat Sheet",
                    content = "• Nucleus: Houses genetic material (DNA).\n• Mitochondria: Synthesizes ATP via cellular respiration.\n• Ribosomes: Protein factory.\n• Chloroplasts: Site of photosynthesis in plant cells.",
                    subjectName = "Biology",
                    colorHex = 0xFFD1FAE5,
                    isPinned = false
                ),
                Note(
                    title = "Big-O Time Complexity Hierarchy",
                    content = "Fastest to Slowest:\nO(1) Constant -> O(log n) Binary Search -> O(n) Linear Search -> O(n log n) Merge/Quick Sort -> O(n²) Bubble/Nested Loops -> O(2ⁿ) Exponential.",
                    subjectName = "Computer Studies",
                    colorHex = 0xFFCFFAFE,
                    isPinned = false
                )
            )
            noteDao.insertAll(defaultNotes)
        }
    }
}
