package com.example.gymtracker.data.model

data class Workout(
    val id: Long = 0,
    val name: String = "",
    val exercises: List<String> = emptyList()
)
