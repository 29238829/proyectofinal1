package com.victor.sav

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CartViewModel : ViewModel() {
    private val _cartItems = MutableLiveData<List<CartItem>>(emptyList())
    val cartItems: LiveData<List<CartItem>> = _cartItems

    private val _totalPrice = MutableLiveData(0.0)
    val totalPrice: LiveData<Double> = _totalPrice

    fun addToCart(item: CartItem) {
        val currentCart = _cartItems.value?.toMutableList() ?: mutableListOf()

        // Verificar si el producto ya existe en el carrito
        val existingItem = currentCart.find { it.id == item.id }

        if (existingItem != null) {
            existingItem.quantity++
        } else {
            currentCart.add(item)
        }

        _cartItems.value = currentCart
        updateTotalPrice()
    }

    fun removeFromCart(itemId: Int) {
        val currentCart = _cartItems.value?.toMutableList() ?: mutableListOf()
        currentCart.removeAll { it.id == itemId }
        _cartItems.value = currentCart
        updateTotalPrice()
    }

    fun updateQuantity(itemId: Int, quantity: Int) {
        val currentCart = _cartItems.value?.toMutableList() ?: mutableListOf()
        val item = currentCart.find { it.id == itemId }

        if (item != null) {
            if (quantity <= 0) {
                currentCart.removeAll { it.id == itemId }
            } else {
                item.quantity = quantity
            }
        }

        _cartItems.value = currentCart
        updateTotalPrice()
    }

    fun clearCart() {
        _cartItems.value = emptyList()
        updateTotalPrice()
    }

    private fun updateTotalPrice() {
        val total = _cartItems.value?.sumOf { it.price * it.quantity } ?: 0.0
        _totalPrice.value = total
    }

    fun getCartSize(): Int {
        return _cartItems.value?.size ?: 0
    }
}
