package com.example.aplikasiroomnotes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aplikasiroomnotes.data.NoteRepository
import kotlinx.coroutines.launch

class NoteViewModel(private val repo: NoteRepository) : ViewModel() {

    val notes = repo.notes

    fun insert(title: String, desc: String) = viewModelScope.launch {
        repo.insert(title, desc)
    }

    fun update(id: Long, title: String, desc: String) = viewModelScope.launch {
        repo.update(id, title, desc)
    }

    fun delete(note: com.example.aplikasiroomnotes.data.Note) =
        viewModelScope.launch {
            repo.delete(note)
        }
}
