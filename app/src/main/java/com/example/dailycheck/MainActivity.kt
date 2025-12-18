package com.example.dailycheck.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dailycheck.R
import com.example.dailycheck.data.entity.Entry
import com.example.dailycheck.ui.viewmodel.EntryViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val viewModel: EntryViewModel by viewModels()
    private lateinit var adapter: EntryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etMood = findViewById<EditText>(R.id.etMood)
        val etNote = findViewById<EditText>(R.id.etNote)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        adapter = EntryAdapter()
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel.allEntries.observe(this) { entries ->
            adapter.setEntries(entries)
        }

        btnSave.setOnClickListener {
            val mood = etMood.text.toString().toIntOrNull() ?: 0
            val note = etNote.text.toString()

            val date = SimpleDateFormat(
                "MMM dd, yyyy",
                Locale.getDefault()
            ).format(Date())

            val entry = Entry(
                date = date,
                mood = mood,
                note = note
            )

            viewModel.insert(entry)

            etMood.text.clear()
            etNote.text.clear()
        }
    }
}
