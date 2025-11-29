package com.example.fooddelivery.data

import androidx.annotation.DrawableRes
import com.example.fooddelivery.R

data class ProductFlavorData(
    val name: String,
    val price: String,
    @DrawableRes val imgRes: Int,
    val isSelected: Boolean = false
)

val productFlavorsData = listOf(
    ProductFlavorData(
        imgRes = R.drawable.img_cheese,
        name = "Chedder",
        price = "$0.79"
    ),
    ProductFlavorData(
        imgRes = R.drawable.img_bacon,
        name = "Bacon",
        price = "$0.52"
    ),
    ProductFlavorData(
        imgRes = R.drawable.img_onion,
        name = "Onion",
        price = "$0.28"
    )
)