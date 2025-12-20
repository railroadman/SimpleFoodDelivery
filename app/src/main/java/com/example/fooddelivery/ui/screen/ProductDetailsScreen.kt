package com.example.fooddelivery.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Badge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.fooddelivery.R
import com.example.fooddelivery.data.OrderData
import com.example.fooddelivery.data.OrderState
import com.example.fooddelivery.data.ProductDescriptionData
import com.example.fooddelivery.data.ProductFlavorData
import com.example.fooddelivery.data.productFlavorsData
import com.example.fooddelivery.data.ProductNutritionData
import com.example.fooddelivery.data.ProductNutritionState
import com.example.fooddelivery.data.ProductPreviewState
import com.example.fooddelivery.ui.screen.components.FlavorSection
import com.example.fooddelivery.ui.screen.components.OrderActionBar
import com.example.fooddelivery.ui.screen.components.ProductDescriptionSection
import com.example.fooddelivery.ui.screen.components.ProductNutritionSection
import com.example.fooddelivery.ui.screen.components.ProductPreviewSection
import com.example.fooddelivery.ui.theme.AppTheme
import com.example.fooddelivery.viewmodel.CartViewModel

@Composable
fun ProductDetailsScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    productPreviewState: ProductPreviewState = ProductPreviewState(),
    productFlavors: List<ProductFlavorData> = productFlavorsData,
    productNutritionState: ProductNutritionState = ProductNutritionData,
    productDescription: String = ProductDescriptionData,
    orderState: OrderState = OrderData,
    cartViewModel: CartViewModel = viewModel(),
    onCartClicked: () -> Unit = {}
) {
    val selectedFlavors = remember { mutableStateListOf<ProductFlavorData>() }
    val flavorsState = remember { mutableStateOf(productFlavors) }
    var quantity by remember { mutableStateOf(1) }

    // Calculate total cart items from the actual cart state
    val totalCartItems by remember(cartViewModel.cartItems) {
        derivedStateOf {
            cartViewModel.cartItems.sumOf { it.quantity }
        }
    }

    val totalPrice by remember(quantity) {
        derivedStateOf {
            val basePrice = productPreviewState.price.removePrefix("$").toDoubleOrNull() ?: 0.0
            val flavorsPrice = selectedFlavors.sumOf {
                it.price.replace(Regex("^[+$]"), "").toDoubleOrNull() ?: 0.0
            }
            "$" + "%.2f".format((basePrice + flavorsPrice) * quantity)
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomCenter
    ) {
        Content(
            productDescription = productDescription,
            productFlavors = flavorsState.value,
            productNutritionState = productNutritionState,
            productPreviewState = productPreviewState,
            badgeCount = totalCartItems,
            onFlavorClicked = { flavor ->
                val isSelected = selectedFlavors.any { it.name == flavor.name }
                if (isSelected) {
                    selectedFlavors.removeAll { it.name == flavor.name }
                } else {
                    selectedFlavors.add(flavor)
                }
                flavorsState.value = flavorsState.value.map {
                    it.copy(isSelected = selectedFlavors.any { selected -> selected.name == it.name })
                }
            },
            onCartClicked = onCartClicked
        )
        
        // Fixed cart button at top right
        CartButton(
            badgeCount = totalCartItems,
            onClick = onCartClicked,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .statusBarsPadding()
                .padding(top = 16.dp, end = 16.dp)
        )
        
        OrderActionBar(
            state = orderState.copy(amount = quantity, totalPrice = totalPrice),
            onAddItemClicked = { quantity++ },
            onRemoveItemClicked = { if (quantity > 1) quantity-- },
            onCheckOutClicked = {
                cartViewModel.addOrUpdateItem(productPreviewState, selectedFlavors.toList(), quantity)
                quantity = 1
                selectedFlavors.clear()
                flavorsState.value = flavorsState.value.map { it.copy(isSelected = false) }
            },
            modifier = Modifier
                .navigationBarsPadding()
                .padding(
                    horizontal = 18.dp,
                    vertical = 8.dp
                )
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CartButton(
    modifier: Modifier = Modifier,
    badgeCount: Int = 0,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .size(52.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color.Transparent,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            BadgedBox(
                badge = {
                    if (badgeCount > 0) {
                        Badge(
                            modifier = Modifier.size(30.dp)
                        ) {
                            Text(text = badgeCount.toString())
                        }
                    }
                }
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.basket), // Cart icon
                    contentDescription = null,
                    modifier = Modifier.size(50.dp)
                )
            }
        }
    }
}

@Composable
private fun Content(
    modifier: Modifier = Modifier,
    productPreviewState: ProductPreviewState,
    productFlavors: List<ProductFlavorData>,
    productNutritionState: ProductNutritionState,
    productDescription: String,
    badgeCount: Int,
    onFlavorClicked: (ProductFlavorData) -> Unit,
    onCartClicked: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.verticalScroll(scrollState)
    ) {
        ProductPreviewSection(
            state = productPreviewState
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        FlavorSection(
            data = productFlavors,
            onFlavorClicked = onFlavorClicked,
            modifier = Modifier.padding(horizontal = 18.dp)
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        ProductNutritionSection(
            state = productNutritionState,
            modifier = Modifier.padding(horizontal = 18.dp)
        )
        Spacer(
            modifier = Modifier.height(32.dp)
        )
        ProductDescriptionSection(
            productDescription = productDescription,
            modifier = Modifier
                .navigationBarsPadding()
                .padding(horizontal = 18.dp)
                .padding(bottom = 128.dp)
        )
    }
}