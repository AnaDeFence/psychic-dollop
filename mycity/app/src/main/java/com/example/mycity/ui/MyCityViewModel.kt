package com.example.mycity.ui

import androidx.lifecycle.ViewModel

class MyCityViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MyCityUiState())
    val uiState: StateFlow<MyCityUiState> = _uiState

    fun selectCategory(category: Category) {
        _uiState.update {
            it.copy(
                currentCategory = category,
                currentPlace = null,
                places = LocalPlacesDataProvider.getPlacesByCategory(category)
            )
        }
    }

    fun selectPlace(place: Place) {
        _uiState.update { it.copy(currentPlace = place) }
    }

    fun backToCategories() {
        _uiState.update {
            it.copy(currentCategory = null, currentPlace = null, places = emptyList())
        }
    }

    fun backToPlaces() {
        _uiState.update { it.copy(currentPlace = null) }
    }
}