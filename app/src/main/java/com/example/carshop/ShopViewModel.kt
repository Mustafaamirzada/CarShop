package com.example.carshop

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carshop.data.Car
import com.example.carshop.data.CarRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class ShopViewModel : ViewModel() {

    val cars: List<Car> = CarRepository.cars
    val brands: List<String> = CarRepository.brands
    val categories: List<String> = CarRepository.categories

    private val _cart = MutableStateFlow<Map<String, Int>>(emptyMap())
    val cart: StateFlow<Map<String, Int>> = _cart.asStateFlow()

    private val _favorites = MutableStateFlow<Set<String>>(emptySet())
    val favorites: StateFlow<Set<String>> = _favorites.asStateFlow()

    val cartCount: StateFlow<Int> = _cart
        .map { it.values.sum() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    val cartTotal: StateFlow<Double> = _cart
        .map { entries ->
            entries.entries.sumOf { entry: Map.Entry<String, Int> ->
                (carById(entry.key)?.price ?: 0.0) * entry.value
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0.0)

    fun carById(id: String): Car? = cars.find { it.id == id }

    fun searchCars(query: String, brand: String?): List<Car> {
        val trimmed = query.trim()
        return cars.filter { car ->
            val matchesQuery = trimmed.isBlank() ||
                car.name.contains(trimmed, ignoreCase = true) ||
                car.brand.contains(trimmed, ignoreCase = true) ||
                car.category.contains(trimmed, ignoreCase = true)
            val matchesBrand = brand == null || brand == "All" || car.brand == brand
            matchesQuery && matchesBrand
        }
    }

    fun toggleFavorite(carId: String) {
        _favorites.value = _favorites.value.toMutableSet().apply {
            if (!add(carId)) remove(carId)
        }
    }

    fun addToCart(carId: String) {
        _cart.value = _cart.value + (carId to (_cart.value[carId] ?: 0) + 1)
    }

    fun removeFromCart(carId: String) {
        val current = _cart.value[carId] ?: return
        _cart.value = if (current <= 1) _cart.value - carId else _cart.value + (carId to current - 1)
    }

    fun removeItem(carId: String) {
        _cart.value = _cart.value - carId
    }

    fun clearCart() {
        _cart.value = emptyMap()
    }
}
