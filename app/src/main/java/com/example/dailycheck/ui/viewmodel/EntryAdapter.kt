package com.example.dailycheck.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dailycheck.R
import com.example.dailycheck.data.entity.Entry

class EntryAdapter : RecyclerView.Adapter<EntryAdapter.EntryViewHolder>() {

    private var entries = listOf<Entry>()

    fun setEntries(entries: List<Entry>) {
        this.entries = entries
        notifyDataSetChanged()
    }

    class EntryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val tvMood: TextView = itemView.findViewById(R.id.tvMood)
        val tvNote: TextView = itemView.findViewById(R.id.tvNote)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_entry, parent, false)
        return EntryViewHolder(view)
    }

    override fun onBindViewHolder(holder: EntryViewHolder, position: Int) {
        val entry = entries[position]
        holder.tvDate.text = entry.date
        holder.tvMood.text = "Mood: ${entry.mood}"
        holder.tvNote.text = entry.note
    }

    override fun getItemCount() = entries.size
}
