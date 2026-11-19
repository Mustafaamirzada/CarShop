package com.example.carshop.ui.navigation

object Routes {
    const val HOME = "home"
    const val SEARCH = "search"
    const val CART = "cart"
    const val FAVORITES = "favorites"
    const val PROFILE = "profile"
    const val DETAIL = "detail/{carId}"

    fun detail(carId: String) = "detail/$carId"

    val bottomBarRoutes = setOf(HOME, SEARCH, CART, FAVORITES, PROFILE)
}
