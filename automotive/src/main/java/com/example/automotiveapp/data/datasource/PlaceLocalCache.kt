package com.example.automotiveapp.data.datasource

import com.example.automotiveapp.domain.model.Place

class PlaceLocalCache {
    private val cache = mutableListOf<Place>()

    fun save(place: Place) {
        cache.add(place)
    }
    fun getAll(): List<Place> = cache.toList()
}