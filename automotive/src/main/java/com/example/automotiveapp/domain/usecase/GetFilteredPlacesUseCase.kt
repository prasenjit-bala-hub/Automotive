package com.example.automotiveapp.domain.usecase

import com.example.automotiveapp.domain.model.Place
import com.example.automotiveapp.domain.repository.LocationRepository

class GetFilteredPlacesUseCase(private val repo: LocationRepository) {
    suspend operator fun invoke(): List<Place> = repo.getFilteredPlaces()
}