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
    ),
    ProductFlavorData(
        imgRes = R.drawable.img_pickle,
        name = "Pickles",
        price = "$3.65"
    ),
    ProductFlavorData(
        imgRes = R.drawable.img_tomato,
        name = "Tomato slice",
        price = "$0.45"
    ),
    ProductFlavorData(
        imgRes = R.drawable.img_lettuce,
        name = "Lettuce",
        price = "$0.99"
    )
)