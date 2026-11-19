package com.example.carshop.ui.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carshop.ShopViewModel
import com.example.carshop.data.Car
import com.example.carshop.ui.components.CarCard
import com.example.carshop.ui.components.NetworkImage
import com.example.carshop.ui.theme.Gold
import com.example.carshop.ui.theme.InkBlack
import com.example.carshop.ui.theme.MistGray
import com.example.carshop.ui.theme.Slate
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    viewModel: ShopViewModel,
    onCarClick: (String) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenCart: () -> Unit
) {
    val favorites by viewModel.favorites.collectAsState()
    val cartCount by viewModel.cartCount.collectAsState()

    var selectedBrand by remember { mutableStateOf("All") }
    var selectedCategory by remember { mutableStateOf("All") }

    val featured = remember { viewModel.cars.sortedByDescending { it.rating }.take(5) }
    val filtered = remember(selectedBrand, selectedCategory) {
        viewModel.cars.filter { car ->
            (selectedBrand == "All" || car.brand == selectedBrand) &&
                (selectedCategory == "All" || car.category == selectedCategory)
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(modifier = Modifier.statusBarsPadding().padding(top = 12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Welcome back",
                            fontSize = 13.sp,
                            color = MistGray
                        )
                        Text(
                            text = "Explore Dream Cars",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    BadgedBox(badge = {
                        if (cartCount > 0) Badge(containerColor = Gold) {
                            Text(text = "$cartCount", color = InkBlack)
                        }
                    }) {
                        IconButton(onClick = onOpenCart) {
                            Icon(
                                imageVector = Icons.Filled.ShoppingCart,
                                contentDescription = "Open cart"
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Surface(
                    onClick = onOpenSearch,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(50),
                    color = Slate
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null,
                            tint = MistGray,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Search your dream car...",
                            color = MistGray,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            FeaturedPager(featured = featured, onCarClick = onCarClick)
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            SectionTitle(text = "Brands")
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(viewModel.brands) { brand ->
                    PillChip(
                        text = brand,
                        selected = brand == selectedBrand,
                        onClick = { selectedBrand = brand }
                    )
                }
            }
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(viewModel.categories) { category ->
                    PillChip(
                        text = category,
                        selected = category == selectedCategory,
                        onClick = { selectedCategory = category },
                        compact = true
                    )
                }
            }
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            SectionTitle(
                text = if (selectedBrand == "All" && selectedCategory == "All") {
                    "All Cars (${filtered.size})"
                } else {
                    "Results (${filtered.size})"
                }
            )
        }
        if (filtered.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Box(
                    modifier = Modifier.fillMaxWidth().height(220.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null,
                            tint = MistGray,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(text = "No cars found", color = MistGray)
                    }
                }
            }
        } else {
            items(filtered, key = { it.id }) { car ->
                CarCard(
                    car = car,
                    isFavorite = favorites.contains(car.id),
                    onCarClick = { onCarClick(car.id) },
                    onFavoriteClick = { viewModel.toggleFavorite(car.id) },
                    modifier = Modifier.animateItem()
                )
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 8.dp, start = 16.dp)
    )
}

@Composable
private fun PillChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    compact: Boolean = false
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (selected) Gold else Slate,
        border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Text(
            text = text,
            color = if (selected) InkBlack else MistGray,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            fontSize = if (compact) 12.sp else 13.sp,
            modifier = Modifier.padding(
                horizontal = if (compact) 14.dp else 18.dp,
                vertical = if (compact) 8.dp else 10.dp
            )
        )
    }
}

@Composable
private fun FeaturedPager(featured: List<Car>, onCarClick: (String) -> Unit) {
    val pagerState = rememberPagerState(pageCount = { featured.size })

    LaunchedEffect(pagerState) {
        while (true) {
            delay(4000)
            val next = if (pagerState.currentPage == featured.lastIndex) 0 else pagerState.currentPage + 1
            pagerState.animateScrollToPage(next)
        }
    }

    Column {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth().padding(top = 20.dp, bottom = 4.dp)
        ) { page ->
            val car = featured[page]
            val pageOffset = (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(210.dp)
                    .graphicsLayer {
                        val shrink = (kotlin.math.abs(pageOffset) * 0.08f).coerceIn(0f, 0.2f)
                        scaleX = 1f - shrink
                        scaleY = 1f - shrink
                    }
                    .clip(RoundedCornerShape(24.dp))
                    .background(MaterialTheme.colorScheme.surface)
            ) {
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
                                0.4f to Color.Transparent,
                                1f to InkBlack
                            )
                        )
                )
                Row(
                    modifier = Modifier.align(Alignment.BottomStart).padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${car.brand} · ${car.category}",
                            color = MistGray,
                            fontSize = 12.sp
                        )
                        Text(
                            text = car.name,
                            color = androidx.compose.ui.graphics.Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Surface(
                        onClick = { onCarClick(car.id) },
                        shape = CircleShape,
                        color = Gold
                    ) {
                        Box(modifier = Modifier.size(40.dp), contentAlignment = Alignment.Center) {
                            Text(text = "→", color = InkBlack, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(featured.size) { index ->
                val selected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(width = if (selected) 22.dp else 7.dp, height = 7.dp)
                        .background(
                            if (selected) Gold else MistGray.copy(alpha = 0.35f),
                            CircleShape
                        )
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
    }
}
