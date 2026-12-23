package com.example.bai8

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class ForcastAdapter(val context: Context) : RecyclerView.Adapter<ForcastHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ForcastHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_weather, parent, false)
        return ForcastHolder(view)
    }

    override fun onBindViewHolder(holder: ForcastHolder, position: Int) {
        val forcast = forcastList[position]
        holder.icon.setImageResource(forcast.icon)
        holder.date.text = forcast.date
        holder.tempmax.text = forcast.tempmax
        holder.tempmin.text = forcast.tempmin
    }

    override fun getItemCount(): Int {
        return forcastList.size
    }

}