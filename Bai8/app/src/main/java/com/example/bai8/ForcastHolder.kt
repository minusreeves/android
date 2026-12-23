package com.example.bai8

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ForcastHolder(view: View) : RecyclerView.ViewHolder(view) {
    val icon = view.findViewById<ImageView>(R.id.imgIcon)
    val date = view.findViewById<TextView>(R.id.txtDate)
    val tempmax = view.findViewById<TextView>(R.id.txtMax)
    val tempmin = view.findViewById<TextView>(R.id.txtMin)
}