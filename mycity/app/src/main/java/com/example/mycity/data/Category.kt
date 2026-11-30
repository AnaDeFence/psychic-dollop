package com.example.mycity.data

import androidx.compose.ui.graphics.vector.ImageVector
import com.example.mycity.R

enum class Category(
    val titleRes: Int,
    val icon: ImageVector,
    val route: String,
) {
    COFFEE(R.string.category_coffee, Icons.Default.LocalCafe, "coffee"),
    RESTAURANTS(R.string.category_restaurants, Icons.Default.Restaurant, "restaurants"),
    CINEMAS(R.string.category_cinemas, Icons.Default.Movie, "cinemas"),
    MUSEUMS(R.string.category_museums, Icons.Default.Museum, "museums");

    companion object {
        fun fromRoute(route: String?): Category? =
            entries.firstOrNull { it.route == route }
    }
}