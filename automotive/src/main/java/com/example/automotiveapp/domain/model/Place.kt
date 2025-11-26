package com.example.automotiveapp.domain.model

data class Place(
    val id: String,
    val name: String,
    val type: String,  // restaurant, charging station
    val latitude: Double,
    val longitude: Double
)
