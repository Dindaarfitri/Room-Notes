package com.example.aplikasiroomnotes.data

class NoteRepository(private val dao: NoteDao) {

    val notes = dao.getAll()

    suspend fun insert(title: String, desc: String) {
        dao.insert(Note(title = title, description = desc))
    }

    suspend fun update(id: Long, title: String, desc: String) {
        dao.update(Note(id = id, title = title, description = desc))
    }

    suspend fun delete(note: Note) {
        dao.delete(note)
    }
}
