package com.example.gymtracker.data.local

import com.example.gymtracker.data.model.Workout

interface WorkoutDao {
    fun getWorkouts(): List<Workout>
    fun insert(workout: Workout)
}
