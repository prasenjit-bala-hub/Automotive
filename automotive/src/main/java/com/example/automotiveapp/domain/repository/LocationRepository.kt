package com.example.automotiveapp.domain.repository

import com.example.automotiveapp.domain.model.Place

interface LocationRepository {
    suspend fun getFilteredPlaces(): List<Place>
    suspend fun savePlace(place: Place)
    suspend fun getStoredPlaces(): List<Place>
}