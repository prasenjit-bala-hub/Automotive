package com.example.automotiveapp.data.repository

import com.example.automotiveapp.data.algorithm.AlgorithmSelector
import com.example.automotiveapp.data.datasource.LocationDataSource
import com.example.automotiveapp.data.datasource.PlaceLocalCache
import com.example.automotiveapp.domain.model.Place
import com.example.automotiveapp.domain.repository.LocationRepository

class LocationRepositoryImpl(
    private val locationDataSource: LocationDataSource,
    private val placeLocalCache: PlaceLocalCache,
    private val algorithmSelector: AlgorithmSelector
) : LocationRepository{
    /**
     * REAL DATA USAGE:
     *  1. Fetches real car location (via hardware API inside LocationDataSource implementation)
     *  2. Fetches raw place list (via network API inside LocationDataSource implementation)
     *  3. Applies the correct filtering algorithm based on car model
     */
    override suspend fun getFilteredPlaces(): List<Place> {
        // REAL HARDWARE CALL (Location API) via DataSource implementation
        val rawLocation = locationDataSource.getCurrentLocation()
        // REAL NETWORK CALL (Backend API) via DataSource implementation
        val rawPlaces = locationDataSource.getNearbyPlaces()
        // Choose algorithm dynamically based on the car model
        val algorithm = algorithmSelector.getAlgorithm()
        // Algorithm applies processing on real data
        return algorithm.filter(rawLocation, rawPlaces)
    }

    override suspend fun savePlace(place: Place) {
        placeLocalCache.save(place)
    }

    override suspend fun getStoredPlaces(): List<Place> {
        return placeLocalCache.getAll()
    }
}