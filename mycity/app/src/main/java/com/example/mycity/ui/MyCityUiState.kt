package com.example.mycity.ui

import com.example.mycity.data.Category
import com.example.mycity.data.Place

data class MyCityUiState(
    val currentCategory: Category? = null,
    val currentPlace: Place? = null,
)