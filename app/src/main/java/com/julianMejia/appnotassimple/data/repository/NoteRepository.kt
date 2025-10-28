package com.julianMejia.appnotassimple.data.repository

import com.julianMejia.appnotassimple.data.model.Note

class NoteRepository{
    private val notes = mutableListOf<Note>()

    fun getNotes(): List<Note> = notes

    fun addNote(note: Note) {
        notes.add(note)
    }

    fun deleteNote(note: Note) {
        notes.remove(note)
    }
}