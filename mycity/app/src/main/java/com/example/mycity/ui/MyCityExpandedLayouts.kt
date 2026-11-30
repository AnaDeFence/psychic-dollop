package com.example.mycity.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.mycity.data.LocalPlacesDataProvider
import com.example.mycity.ui.screens.CategoryScreen
import com.example.mycity.ui.screens.PlaceDetailsScreen
import com.example.mycity.ui.screens.PlacesListScreen

@Composable
fun MyCityExpandedLayout(
    uiState: MyCityUiState,
    viewModel: MyCityViewModel,
    modifier: Modifier = Modifier,
) {
    val category = uiState.currentCategory
    val places = category?.let { LocalPlacesDataProvider.getPlacesByCategory(it) }.orEmpty()

    Row(modifier = modifier.fillMaxSize()) {
        // Левая панель: категории ИЛИ список мест
        if (category == null) {
            CategoryScreen(
                onCategoryClick = viewModel::selectCategory,
                modifier = Modifier.weight(1f),
            )
        } else {
            PlacesListScreen(
                category = category,
                places = places,
                onPlaceClick = viewModel::selectPlace,
                onBack = viewModel::reset,
                modifier = Modifier.weight(1f),
            )
        }

        // Правая панель: детали выбранного места
        PlaceDetailsScreen(
            place = uiState.currentPlace,
            onBack = viewModel::clearPlace,
            modifier = Modifier.weight(2f),
        )
    }
}