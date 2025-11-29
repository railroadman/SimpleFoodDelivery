package com.example.fooddelivery.data

data class CartItem(
    val product: ProductPreviewState,
    val flavors: List<ProductFlavorData> = emptyList(),
    var quantity: Int,
    var totalPrice: Double = 0.0
)
