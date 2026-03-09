package com.example.compose_function_77530.entities

data class Review(
    val email: String,
    val daysStay: Int,
    val location: Int,
    val value: Int,
    val staff: Int
) {

    fun calculateScore(): Double {
        val locationScore = location * 0.4
        val valueScore = value * 0.3
        val staffScore = staff * 0.3

        return locationScore + valueScore + staffScore
    }

}
