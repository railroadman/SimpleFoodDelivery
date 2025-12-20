package com.example.fooddelivery.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf
import com.example.fooddelivery.data.CartItem
import com.example.fooddelivery.data.ProductFlavorData
import com.example.fooddelivery.data.ProductPreviewState

class CartViewModel : ViewModel() {
    private val _cartItems = mutableStateListOf<CartItem>()
    val cartItems: List<CartItem> get() = _cartItems

    fun addOrUpdateItem(product: ProductPreviewState, flavors: List<ProductFlavorData>, quantity: Int) {
        // Always add a new item to the cart (don't update existing ones)
        _cartItems.add(CartItem(product, flavors, quantity))
    }

    fun removeItem(cartItem: CartItem) {
        _cartItems.remove(cartItem)
    }

    fun increaseQuantity(cartItem: CartItem) {
        cartItem.quantity++
    }

    fun decreaseQuantity(cartItem: CartItem) {
        if (cartItem.quantity > 1) {
            cartItem.quantity--
        } else {
            _cartItems.remove(cartItem)
        }
    }
}
