package com.example.carshop.data

import java.text.DecimalFormat

data class Car(
    val id: String,
    val name: String,
    val brand: String,
    val category: String,
    val price: Double,
    val horsepower: Int,
    val zeroToHundred: Double,
    val topSpeed: Int,
    val seats: Int,
    val transmission: String,
    val fuelType: String,
    val rating: Double,
    val description: String,
    val imageUrl: String
)

fun Double.formatPrice(): String = "$" + DecimalFormat("#,###").format(this)
