package com.example.notes.model

import NotesDao
import androidx.annotation.WorkerThread
import kotlinx.coroutines.flow.Flow

class NotesRepository(private val notesDao:NotesDao) {
    val allNotes: Flow<List<Notes>> = notesDao.getAllNotes()

    @WorkerThread
    suspend fun insert(note:Notes){
        notesDao.insert(note)
    }

    @WorkerThread
    suspend fun delete(note:Notes){
        notesDao.delete(note)
    }
}