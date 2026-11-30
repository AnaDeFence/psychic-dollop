package com.example.mycity.ui

import com.example.mycity.data.Category

object MyCityDestinations {
    const val CATEGORIES = "categories"
    const val PLACES = "places/{categoryRoute}"
    const val DETAILS = "details/{placeId}"

    fun placesRoute(category: Category) = "places/${category.route}"
    fun detailsRoute(placeId: Int) = "details/$placeId"
}