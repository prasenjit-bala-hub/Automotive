package com.example.automotiveapp.device

import com.example.automotiveapp.domain.model.CarModel

interface CarModelProvider {
    fun getCarModel(): CarModel
}