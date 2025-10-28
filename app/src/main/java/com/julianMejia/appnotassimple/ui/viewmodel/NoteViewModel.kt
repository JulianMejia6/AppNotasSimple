package com.julianMejia.appnotassimple.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.julianMejia.appnotassimple.data.model.Note
import com.julianMejia.appnotassimple.data.repository.NoteRepository

class NoteViewModel : ViewModel() {
    private val repository = NoteRepository()

    private val _notes = MutableLiveData<List<Note>>()
    val notes: LiveData<List<Note>> = _notes

    fun loadNotes() {
        _notes.value = repository.getNotes()
    }

    fun addNote(title: String, content: String) {
        val newNote = Note(repository.getNotes().size + 1, title, content)
        repository.addNote(newNote)
        loadNotes()
    }

    fun deleteNote(note: Note) {
        repository.deleteNote(note)
        loadNotes()
    }
}