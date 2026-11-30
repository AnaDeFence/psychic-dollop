package com.example.mycity.data

import com.example.mycity.R

object LocalPlacesDataProvider {

    private val coffee = listOf(
        Place(1, Category.COFFEE, R.string.coffee_1_name, R.string.coffee_1_description, R.string.coffee_1_address),
        Place(2, Category.COFFEE, R.string.coffee_2_name, R.string.coffee_2_description, R.string.coffee_2_address),
        Place(3, Category.COFFEE, R.string.coffee_3_name, R.string.coffee_3_description, R.string.coffee_3_address),
        Place(4, Category.COFFEE, R.string.coffee_4_name, R.string.coffee_4_description, R.string.coffee_4_address),
    )

    private val restaurants = listOf(
        Place(10, Category.RESTAURANTS, R.string.restaurant_1_name, R.string.restaurant_1_description, R.string.restaurant_1_address),
        Place(11, Category.RESTAURANTS, R.string.restaurant_2_name, R.string.restaurant_2_description, R.string.restaurant_2_address),
        Place(12, Category.RESTAURANTS, R.string.restaurant_3_name, R.string.restaurant_3_description, R.string.restaurant_3_address),
        Place(13, Category.RESTAURANTS, R.string.restaurant_4_name, R.string.restaurant_4_description, R.string.restaurant_4_address),
    )

    private val cinemas = listOf(
        Place(20, Category.CINEMAS, R.string.cinema_1_name, R.string.cinema_1_description, R.string.cinema_1_address),
        Place(21, Category.CINEMAS, R.string.cinema_2_name, R.string.cinema_2_description, R.string.cinema_2_address),
        Place(22, Category.CINEMAS, R.string.cinema_3_name, R.string.cinema_3_description, R.string.cinema_3_address),
        Place(23, Category.CINEMAS, R.string.cinema_4_name, R.string.cinema_4_description, R.string.cinema_4_address),
    )

    private val museums = listOf(
        Place(30, Category.MUSEUMS, R.string.museum_1_name, R.string.museum_1_description, R.string.museum_1_address),
        Place(31, Category.MUSEUMS, R.string.museum_2_name, R.string.museum_2_description, R.string.museum_2_address),
        Place(32, Category.MUSEUMS, R.string.museum_3_name, R.string.museum_3_description, R.string.museum_3_address),
        Place(33, Category.MUSEUMS, R.string.museum_4_name, R.string.museum_4_description, R.string.museum_4_address),
        Place(34, Category.MUSEUMS, R.string.museum_5_name, R.string.museum_5_description, R.string.museum_5_address),
    )

    val allPlaces: List<Place> = coffee + restaurants + cinemas + museums

    fun getPlacesByCategory(category: Category): List<Place> =
        allPlaces.filter { it.category == category }

    fun getPlaceById(id: Int): Place? =
        allPlaces.firstOrNull { it.id == id }
}