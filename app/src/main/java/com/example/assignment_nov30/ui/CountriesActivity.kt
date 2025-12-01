/**
 * Course: MAD204 - Assignment 2
 * Student: Your Full Name (A0019432)
 * Date: 2025-11-30
 * Description: MainActivity handles login validation and navigation to Dashboard.
 */

package com.example.assignment_nov30.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.assignment_nov30.R
import com.example.assignment_nov30.model.Country
import com.example.assignment_nov30.ui.adapter.CountryAdapter
import com.google.android.material.snackbar.Snackbar

class CountriesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvEmpty: TextView
    private lateinit var btnSort: Button
    private lateinit var rootView: View

    private lateinit var adapter: CountryAdapter

    private val items = mutableListOf(
        Country("Canada", R.drawable.ic_flag_placeholder),
        Country("USA", R.drawable.ic_flag_placeholder),
        Country("Mexico", R.drawable.ic_flag_placeholder),
        Country("Brazil", R.drawable.ic_flag_placeholder),
        Country("UK", R.drawable.ic_flag_placeholder),
        Country("France", R.drawable.ic_flag_placeholder),
        Country("Germany", R.drawable.ic_flag_placeholder),
        Country("Japan", R.drawable.ic_flag_placeholder),
        Country("India", R.drawable.ic_flag_placeholder),
        Country("Australia", R.drawable.ic_flag_placeholder)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_countries)

        rootView = findViewById(android.R.id.content)
        recyclerView = findViewById(R.id.recyclerView)
        tvEmpty = findViewById(R.id.tvEmpty)
        btnSort = findViewById(R.id.btnSort)

        adapter = CountryAdapter(
            items,
            onClick = { country ->
                Toast.makeText(this, "You selected: ${country.name}", Toast.LENGTH_SHORT).show()
            },
            onRemove = { pos, country ->
                removeWithUndo(pos, country)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        updateEmptyState()
        enableSwipeToDelete()

        btnSort.setOnClickListener {
            items.sortBy { it.name }
            adapter.notifyDataSetChanged()
        }
    }

    private fun removeWithUndo(position: Int, country: Country) {
        items.removeAt(position)
        adapter.notifyItemRemoved(position)
        updateEmptyState()

        Snackbar.make(rootView, "Removed ${country.name}", Snackbar.LENGTH_LONG)
            .setAction("UNDO") {
                items.add(position, country)
                adapter.notifyItemInserted(position)
                updateEmptyState()
            }.show()
    }

    private fun updateEmptyState() {
        if (items.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            tvEmpty.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }

    private fun enableSwipeToDelete() {
        val callback = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                rv: RecyclerView,
                vh: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val pos = viewHolder.adapterPosition
                val country = items[pos]
                removeWithUndo(pos, country)
            }
        }

        ItemTouchHelper(callback).attachToRecyclerView(recyclerView)
    }
}
