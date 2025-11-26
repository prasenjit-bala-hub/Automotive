package com.example.automotiveapp.data.algorithm

import android.location.Location
import com.example.automotiveapp.domain.model.Place

class BMWFilteringAlgorithm :FilteringAlgorithm {
    override fun filter(rawLocation: Location, rawPlaces: List<Place>): List<Place> {
        return rawPlaces.take(20)
    }
}