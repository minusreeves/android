package com.example.bai8

data class ForcastClass(
    val icon: Int,
    val date: String,
    val tempmax: String,
    val tempmin: String
)

val forcastList = mutableListOf<ForcastClass>()
