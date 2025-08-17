package com.example.notes.viewmodel



import com.example.notes.model.Notes
import com.example.notes.model.NotesRepository
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope

import androidx.lifecycle.ViewModel

class NotesViewModel(private val notesRepository: NotesRepository): ViewModel() {

//    private val _notesList = mutableStateListOf<Notes>()
      val allNotes = notesRepository.allNotes
//    val notes: List<Notes> get() = _notesList;

    fun addNote(note: Notes) = viewModelScope.launch{
        if (note.note.isNotBlank()) {
            note.note = note.note.trim()
            notesRepository.insert(note)
//            _notesList.add(note)
        }
    }

    fun deleteNote(note: Notes) = viewModelScope.launch{
        notesRepository.delete(note)
//        _notesList.remove(note)
    }
//    fun clearNotes(){
//        _notesList.clear()
//    }
}