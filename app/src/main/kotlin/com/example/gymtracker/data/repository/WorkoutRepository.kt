package com.example.gymtracker.data.repository

import com.example.gymtracker.data.model.Workout

class WorkoutRepository {
    // Minimal in-memory placeholder repository
    private val workouts = mutableListOf<Workout>()

    fun getAll(): List<Workout> = workouts.toList()
    fun add(workout: Workout) { workouts.add(workout) }
}
