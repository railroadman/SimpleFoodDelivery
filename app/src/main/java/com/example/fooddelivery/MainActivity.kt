package com.example.fooddelivery

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fooddelivery.data.OrderState
import com.example.fooddelivery.data.productFlavorsData
import com.example.fooddelivery.ui.screen.CartScreen
import com.example.fooddelivery.ui.screen.ProductDetailsScreen
import com.example.fooddelivery.ui.theme.AppTheme
import com.example.fooddelivery.viewmodel.CartViewModel

private const val PRODUCT_PRICE_PER_UNIT = 5.25
private const val PRODUCT_CURRENCY = "$"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppTheme {
                val navController = rememberNavController()
                val cartViewModel: CartViewModel = viewModel()

                var amount by remember { mutableIntStateOf(1) }
                var productFlavors by remember { mutableStateOf(productFlavorsData) }
                val totalPrice by remember {
                    derivedStateOf {
                        val basePrice = amount * PRODUCT_PRICE_PER_UNIT
                        val flavorsPrice = productFlavors
                            .filter { it.isSelected }
                            .sumOf { flavor ->
                                flavor.price.removePrefix("$").toDoubleOrNull() ?: 0.0
                            }
                        // Each item has the selected flavors, so multiply by amount
                        basePrice + (flavorsPrice * amount)
                    }
                }

                NavHost(navController = navController, startDestination = "product_details_screen") {
                    composable("product_details_screen") {
                        ProductDetailsScreen(
                            navController = navController,
                            orderState = OrderState(
                                amount = amount,
                                totalPrice = "$PRODUCT_CURRENCY${String.format("%.2f", totalPrice)}"
                            ),
                            productFlavors = productFlavors,
                            cartViewModel = cartViewModel,
                            onCartClicked = {
                                navController.navigate("cart_screen")
                            }
                        )
                    }
                    composable("cart_screen") {
                        CartScreen(
                            onBackClicked = { navController.popBackStack() },
                            cartViewModel = cartViewModel
                        )
                    }
                }
            }
        }
    }
}

