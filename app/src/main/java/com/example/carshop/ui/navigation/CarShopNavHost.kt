package com.example.carshop.ui.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.carshop.ShopViewModel
import com.example.carshop.ui.feature.cart.CartScreen
import com.example.carshop.ui.feature.detail.DetailScreen
import com.example.carshop.ui.feature.favorites.FavoritesScreen
import com.example.carshop.ui.feature.home.HomeScreen
import com.example.carshop.ui.feature.profile.ProfileScreen
import com.example.carshop.ui.feature.search.SearchScreen

@Composable
fun CarShopNavHost(
    navController: NavHostController,
    viewModel: ShopViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier,
        enterTransition = {
            fadeIn(tween(300)) + slideInHorizontally(tween(300)) { it / 6 }
        },
        exitTransition = {
            fadeOut(tween(200))
        },
        popEnterTransition = {
            fadeIn(tween(300)) + slideInHorizontally(tween(300)) { -it / 6 }
        },
        popExitTransition = {
            fadeOut(tween(200)) + slideOutHorizontally(tween(200)) { it / 6 }
        }
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onCarClick = { navController.navigate(Routes.detail(it)) },
                onOpenSearch = { navController.navigate(Routes.SEARCH) },
                onOpenCart = { navController.navigate(Routes.CART) }
            )
        }
        composable(Routes.SEARCH) {
            SearchScreen(
                viewModel = viewModel,
                onCarClick = { navController.navigate(Routes.detail(it)) }
            )
        }
        composable(Routes.CART) {
            CartScreen(
                viewModel = viewModel,
                onBrowseCars = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Routes.FAVORITES) {
            FavoritesScreen(
                viewModel = viewModel,
                onCarClick = { navController.navigate(Routes.detail(it)) },
                onExplore = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Routes.PROFILE) {
            ProfileScreen(
                viewModel = viewModel,
                onOpenFavorites = { navController.navigate(Routes.FAVORITES) }
            )
        }
        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("carId") { type = NavType.StringType }),
            enterTransition = {
                fadeIn(tween(300)) + scaleIn(initialScale = 0.88f, animationSpec = tween(320))
            },
            popExitTransition = {
                fadeOut(tween(220)) + scaleOut(targetScale = 0.88f, animationSpec = tween(220))
            }
        ) { entry ->
            val carId = entry.arguments?.getString("carId").orEmpty()
            DetailScreen(
                carId = carId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onCarClick = { navController.navigate(Routes.detail(it)) }
            )
        }
    }
}
