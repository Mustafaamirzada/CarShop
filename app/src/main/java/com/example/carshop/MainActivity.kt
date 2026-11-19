package com.example.carshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.carshop.ui.navigation.CarShopNavHost
import com.example.carshop.ui.navigation.Routes
import com.example.carshop.ui.theme.Gold
import com.example.carshop.ui.theme.InkBlack
import com.example.carshop.ui.theme.MistGray
import com.example.carshop.ui.theme.Slate

data class BottomDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            com.example.carshop.ui.theme.CarShopTheme {
                val shopViewModel: ShopViewModel = viewModel()
                CarShopApp(shopViewModel)
            }
        }
    }
}

@Composable
fun CarShopApp(viewModel: ShopViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute in Routes.bottomBarRoutes

    Scaffold(
        containerColor = InkBlack,
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    currentRoute = currentRoute,
                    viewModel = viewModel,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(Routes.HOME) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        CarShopNavHost(
            navController = navController,
            viewModel = viewModel,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
private fun BottomNavBar(
    currentRoute: String?,
    viewModel: ShopViewModel,
    onNavigate: (String) -> Unit
) {
    val destinations = listOf(
        BottomDestination(Routes.HOME, "Home", Icons.Filled.Home, Icons.Filled.Home),
        BottomDestination(Routes.SEARCH, "Search", Icons.Filled.Search, Icons.Filled.Search),
        BottomDestination(Routes.CART, "Cart", Icons.Filled.ShoppingCart, Icons.Filled.ShoppingCart),
        BottomDestination(Routes.FAVORITES, "Saved", Icons.Filled.FavoriteBorder, Icons.Filled.Favorite),
        BottomDestination(Routes.PROFILE, "Profile", Icons.Filled.Person, Icons.Filled.Person)
    )
    val cartCount by viewModel.cartCount.collectAsState()

    NavigationBar(containerColor = Slate, tonalElevation = 0.dp) {
        destinations.forEach { destination ->
            val selected = currentRoute == destination.route
            val iconSize by animateDpAsState(
                targetValue = if (selected) 26.dp else 22.dp,
                label = "iconSize"
            )
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(destination.route) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = InkBlack,
                    selectedTextColor = Gold,
                    unselectedIconColor = MistGray,
                    unselectedTextColor = MistGray,
                    indicatorColor = Gold
                ),
                icon = {
                    if (destination.route == Routes.CART) {
                        BadgedBox(badge = {
                            if (cartCount > 0) {
                                Badge(containerColor = Gold) {
                                    Text(text = "$cartCount", color = InkBlack, fontSize = 10.sp)
                                }
                            }
                        }) {
                            Icon(
                                imageVector = if (selected) destination.selectedIcon else destination.icon,
                                contentDescription = destination.label,
                                modifier = Modifier.size(iconSize)
                            )
                        }
                    } else {
                        Icon(
                            imageVector = if (selected) destination.selectedIcon else destination.icon,
                            contentDescription = destination.label,
                            modifier = Modifier.size(iconSize)
                        )
                    }
                },
                label = {
                    Text(
                        text = destination.label,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                    )
                }
            )
        }
    }
}
