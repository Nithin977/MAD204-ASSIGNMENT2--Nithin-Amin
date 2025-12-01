/**
 * Course: MAD204 - Assignment 2
 * Student: Your Full Name (A0019432)
 * Date: 2025-11-30
 * Description: MainActivity handles login validation and navigation to Dashboard.
 */
package com.example.assignment_nov30.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.assignment_nov30.R
import com.example.assignment_nov30.model.Country

class CountryAdapter(
    private val items: MutableList<Country>,
    private val onClick: (Country) -> Unit,
    private val onRemove: (Int, Country) -> Unit
) : RecyclerView.Adapter<CountryAdapter.CountryViewHolder>() {

    inner class CountryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCountryName: TextView = itemView.findViewById(R.id.tvCountryName)
        val ivFlag: ImageView = itemView.findViewById(R.id.ivFlag)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_country, parent, false)
        return CountryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        val country = items[position]

        holder.tvCountryName.text = country.name
        holder.ivFlag.setImageResource(country.flagRes)

        holder.itemView.setOnClickListener {
            onClick(country)
        }

        holder.itemView.setOnLongClickListener {
            onRemove(holder.adapterPosition, country)
            true
        }
    }

    override fun getItemCount(): Int = items.size
}
