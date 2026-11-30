package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import com.example.mycity.data.Category
import com.example.mycity.data.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class MyCityViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MyCityUiState())
    val uiState: StateFlow<MyCityUiState> = _uiState

    fun selectCategory(category: Category) {
        _uiState.update { it.copy(currentCategory = category, currentPlace = null) }
    }

    fun selectPlace(place: Place) {
        _uiState.update { it.copy(currentPlace = place) }
    }

    fun clearPlace() {
        _uiState.update { it.copy(currentPlace = null) }
    }

    fun reset() {
        _uiState.update { MyCityUiState() }
    }
}