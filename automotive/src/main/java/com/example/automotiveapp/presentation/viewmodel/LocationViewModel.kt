package com.example.automotiveapp.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.automotiveapp.domain.model.Place
import com.example.automotiveapp.domain.usecase.GetFilteredPlacesUseCase
import com.example.automotiveapp.domain.usecase.SavePlaceUseCase
import kotlinx.coroutines.launch

class LocationViewModel(
    // have to create repository object

    private val getFilteredPlacesUseCase: GetFilteredPlacesUseCase,
    private val savePlaceUseCase: SavePlaceUseCase
) : ViewModel() {
    private val _places = MutableLiveData<List<Place>>()
    val places: LiveData<List<Place>> get() = _places

    fun loadPlaces() {
        viewModelScope.launch {
            _places.value = getFilteredPlacesUseCase()
        }
    }

    fun savePlace(place: Place) {
        viewModelScope.launch {
            savePlaceUseCase(place)
        }
    }
}