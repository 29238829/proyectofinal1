package com.victor.sav

data class CartItem(
    val id: Int,
    val title: String,
    val details: String,
    val imageResourceId: Int,
    var quantity: Int = 1,
    val price: Double = 0.0
)
