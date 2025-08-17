package com.example.notes.model

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name="notes")
class NotesDataStore(private val context:Context) {
    companion object{
        val NOTES_KEY = stringPreferencesKey("notes_list")
    }

    suspend fun saveNotes(notes: List<Notes>){
        context.dataStore.edit { preferences ->
            preferences[NOTES_KEY] = Json.encodeToString<List<Notes>>(notes)

        }
    }
    fun getNotes() = context.dataStore.data
        .map { preferences ->
            val notesJson = preferences[NOTES_KEY]?:"[]"
            Json.decodeFromString<List<Notes>>(notesJson)
        }
}