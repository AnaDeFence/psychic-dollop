package com.example.mycity.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mycity.data.Category
import com.example.mycity.data.LocalPlacesDataProvider
import com.example.mycity.ui.screens.CategoryScreen
import com.example.mycity.ui.screens.PlaceDetailsScreen
import com.example.mycity.ui.screens.PlacesListScreen

@Composable
fun MyCityNavHost(
    uiState: MyCityUiState,
    viewModel: MyCityViewModel,
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MyCityDestinations.CATEGORIES,
        modifier = modifier,
    ) {
        composable(MyCityDestinations.CATEGORIES) {
            CategoryScreen(
                onCategoryClick = { category ->
                    viewModel.selectCategory(category)
                    navController.navigate(MyCityDestinations.placesRoute(category))
                }
            )
        }

        composable(
            route = MyCityDestinations.PLACES,
            arguments = listOf(navArgument("categoryRoute") { type = NavType.StringType }),
        ) { entry ->
            val category = Category.fromRoute(entry.arguments?.getString("categoryRoute"))
            val places = category?.let { LocalPlacesDataProvider.getPlacesByCategory(it) }.orEmpty()

            PlacesListScreen(
                category = category,
                places = places,
                onPlaceClick = { place ->
                    viewModel.selectPlace(place)
                    navController.navigate(MyCityDestinations.detailsRoute(place.id))
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(
            route = MyCityDestinations.DETAILS,
            arguments = listOf(navArgument("placeId") { type = NavType.IntType }),
        ) { entry ->
            val id = entry.arguments?.getInt("placeId") ?: 0
            val place = LocalPlacesDataProvider.getPlaceById(id)
            PlaceDetailsScreen(
                place = place,
                onBack = { navController.popBackStack() },
            )
        }
    }
}