package com.example.automotiveapp.data.algorithm

import android.location.Location
import com.example.automotiveapp.domain.model.Place

interface FilteringAlgorithm {
    fun filter(rawLocation: Location, rawPlaces: List<Place>): List<Place>
}