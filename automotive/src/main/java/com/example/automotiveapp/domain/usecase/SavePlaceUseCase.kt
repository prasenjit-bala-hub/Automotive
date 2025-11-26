package com.example.automotiveapp.domain.usecase

import com.example.automotiveapp.domain.model.Place
import com.example.automotiveapp.domain.repository.LocationRepository

class SavePlaceUseCase(private val repo: LocationRepository) {
    suspend operator fun invoke(place: Place) = repo.savePlace(place)
}