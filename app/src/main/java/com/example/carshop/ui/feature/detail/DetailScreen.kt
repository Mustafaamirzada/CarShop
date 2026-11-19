package com.example.carshop.ui.feature.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carshop.ShopViewModel
import com.example.carshop.data.Car
import com.example.carshop.data.formatPrice
import com.example.carshop.ui.components.NetworkImage
import com.example.carshop.ui.theme.Gold
import com.example.carshop.ui.theme.InkBlack
import com.example.carshop.ui.theme.MistGray
import com.example.carshop.ui.theme.Slate

@Composable
fun DetailScreen(
    carId: String,
    viewModel: ShopViewModel,
    onBack: () -> Unit,
    onCarClick: (String) -> Unit
) {
    val car = viewModel.carById(carId)
    val favorites by viewModel.favorites.collectAsState()
    val cart by viewModel.cart.collectAsState()

    if (car == null) {
        Box(modifier = Modifier.fillMaxSize())
        LaunchedEffect(Unit) { onBack() }
        return
    }

    val isFavorite = favorites.contains(car.id)
    val qtyInCart = cart[car.id] ?: 0
    val related = remember { viewModel.cars.filter { it.category == car.category && it.id != car.id }.take(6) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(InkBlack)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Box(modifier = Modifier.fillMaxWidth().height(360.dp)) {
                NetworkImage(
                    url = car.imageUrl,
                    contentDescription = car.name,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0f to Color.Black.copy(alpha = 0.45f),
                                0.35f to Color.Transparent,
                                0.75f to Color.Transparent,
                                1f to InkBlack
                            )
                        )
                )
                Row(
                    modifier = Modifier
                        .statusBarsPadding()
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    CircleIconButton(
                        icon = Icons.Filled.ArrowBack,
                        onClick = onBack
                    )
                    CircleIconButton(
                        icon = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        tint = if (isFavorite) Color(0xFFFF5A5F) else Color.White,
                        onClick = { viewModel.toggleFavorite(car.id) }
                    )
                }
            }

            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = car.brand.uppercase(),
                    color = Gold,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = car.name, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = Gold,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "${car.rating}", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "· ${car.category}", color = MistGray, fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "· ${car.fuelType}", color = MistGray, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(18.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SpecCard(modifier = Modifier.weight(1f), icon = Icons.Filled.Star, label = "Power", value = "${car.horsepower} hp")
                    SpecCard(modifier = Modifier.weight(1f), icon = Icons.Filled.Star, label = "0–100 km/h", value = "${car.zeroToHundred} s")
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SpecCard(modifier = Modifier.weight(1f), icon = Icons.Filled.Star, label = "Top Speed", value = "${car.topSpeed} km/h")
                    SpecCard(modifier = Modifier.weight(1f), icon = Icons.Filled.Star, label = "Seats", value = "${car.seats} seats")
                }
                Spacer(modifier = Modifier.height(10.dp))
                SpecCard(
                    modifier = Modifier.fillMaxWidth(),
                    icon = Icons.Filled.Star,
                    label = "Transmission",
                    value = car.transmission,
                    horizontal = true
                )
                Spacer(modifier = Modifier.height(18.dp))
                Text(text = "Description", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = car.description,
                    color = MistGray,
                    fontSize = 14.sp,
                    lineHeight = 22.sp
                )
                if (related.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(22.dp))
                    Text(text = "Similar Cars", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(related, key = { it.id }) { relatedCar ->
                            RelatedCarCard(
                                car = relatedCar,
                                onClick = { onCarClick(relatedCar.id) }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Slate,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Row(
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Total Price", color = MistGray, fontSize = 12.sp)
                    Text(
                        text = car.price.formatPrice(),
                        color = Gold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Button(
                    onClick = { viewModel.addToCart(car.id) },
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = InkBlack)
                ) {
                    Icon(imageVector = Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (qtyInCart > 0) "Add Another ($qtyInCart)" else "Add to Cart",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun CircleIconButton(
    icon: ImageVector,
    onClick: () -> Unit,
    tint: Color = Color.White
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = Color.Black.copy(alpha = 0.45f)
    ) {
        IconButton(onClick = onClick, modifier = Modifier.size(42.dp)) {
            Icon(imageVector = icon, contentDescription = null, tint = tint)
        }
    }
}

@Composable
private fun SpecCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    value: String,
    horizontal: Boolean = false
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = Slate
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = if (horizontal) Arrangement.Start else Arrangement.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = Gold, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(text = label, color = MistGray, fontSize = 11.sp)
                Text(text = value, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            }
        }
    }
}

@Composable
private fun RelatedCarCard(car: Car, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = Slate,
        modifier = Modifier.width(180.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .clip(RoundedCornerShape(18.dp))
            ) {
                NetworkImage(
                    url = car.imageUrl,
                    contentDescription = car.name,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = car.name,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = car.price.formatPrice(), color = Gold, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
    }
}
