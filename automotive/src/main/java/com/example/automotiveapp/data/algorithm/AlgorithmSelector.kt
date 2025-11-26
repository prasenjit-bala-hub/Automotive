package com.example.automotiveapp.data.algorithm

import com.example.automotiveapp.domain.model.CarModel
import com.example.automotiveapp.device.CarModelProvider

class AlgorithmSelector (private val carModelProvider: CarModelProvider) {
    fun getAlgorithm(): FilteringAlgorithm {
        return when (carModelProvider.getCarModel()) {
            CarModel.TESLA -> TeslaFilteringAlgorithm()
            CarModel.BMW -> BMWFilteringAlgorithm()
            else -> DefaultFilteringAlgorithm()
        }
    }
}