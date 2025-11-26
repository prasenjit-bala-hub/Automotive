package com.example.automotiveapp.data.datasource

import android.location.Location
import com.example.automotiveapp.domain.model.Place

interface LocationDataSource {
    /**
     * REAL HARDWARE CALL (Implementation)
     * Example source:
     *  - LocationManager (GPS)
     *  - CarLocationManager (OEM service)
     *  - CarPropertyManager (vehicle location sensors)
     */
    suspend fun getCurrentLocation(): Location
    /**
     * REAL NETWORK CALL (Implementation)
     * Example:
     *  - Retrofit call to /nearby-places
     *  - Cloud backend API
     */
    suspend fun getNearbyPlaces(): List<Place>
}