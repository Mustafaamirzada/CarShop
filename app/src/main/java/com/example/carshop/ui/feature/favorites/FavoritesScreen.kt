package com.example.carshop.ui.feature.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carshop.ShopViewModel
import com.example.carshop.ui.components.CarCard
import com.example.carshop.ui.theme.Gold
import com.example.carshop.ui.theme.InkBlack
import com.example.carshop.ui.theme.MistGray

@Composable
fun FavoritesScreen(
    viewModel: ShopViewModel,
    onCarClick: (String) -> Unit,
    onExplore: () -> Unit
) {
    val favorites by viewModel.favorites.collectAsState()
    val favoriteCars = remember(favorites) { viewModel.cars.filter { favorites.contains(it.id) } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = "Saved Cars", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(
                text = "${favoriteCars.size} car(s) in your wishlist",
                color = MistGray,
                fontSize = 13.sp
            )
        }
        Spacer(modifier = Modifier.height(14.dp))

        if (favoriteCars.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.FavoriteBorder,
                        contentDescription = null,
                        tint = MistGray,
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "No saved cars yet",
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Tap the heart on any car to save it here",
                        color = MistGray,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = onExplore,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = InkBlack)
                    ) {
                        Text(text = "Explore Cars", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(favoriteCars, key = { it.id }) { car ->
                    CarCard(
                        car = car,
                        isFavorite = true,
                        onCarClick = { onCarClick(car.id) },
                        onFavoriteClick = { viewModel.toggleFavorite(car.id) },
                        modifier = Modifier.animateItem()
                    )
                }
            }
        }
    }
}
