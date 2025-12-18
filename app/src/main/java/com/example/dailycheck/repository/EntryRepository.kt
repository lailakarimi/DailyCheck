package com.example.dailycheck.repository

import androidx.lifecycle.LiveData
import com.example.dailycheck.data.dao.EntryDao
import com.example.dailycheck.data.entity.Entry

class EntryRepository(private val entryDao: EntryDao) {

    val allEntries: LiveData<List<Entry>> = entryDao.getAllEntries()

    suspend fun insert(entry: Entry) {
        entryDao.insert(entry)
    }
}
