package com.yet.home.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.yet.home.ui.component.theme.dashboardBackground
import com.yet.home.utils.formatCurrencyRubles
import com.yet.home.viewmodel.PropertyDetailsViewModel
import homepasss.composeapp.generated.resources.Res
import homepasss.composeapp.generated.resources.details_area
import homepasss.composeapp.generated.resources.details_available
import homepasss.composeapp.generated.resources.details_bedrooms
import homepasss.composeapp.generated.resources.details_current_investors
import homepasss.composeapp.generated.resources.details_description
import homepasss.composeapp.generated.resources.details_from
import homepasss.composeapp.generated.resources.details_full_purchase
import homepasss.composeapp.generated.resources.details_invest
import homepasss.composeapp.generated.resources.details_investment_info
import homepasss.composeapp.generated.resources.details_min_share
import homepasss.composeapp.generated.resources.details_projected_income
import homepasss.composeapp.generated.resources.details_yield
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertyDetailsScreen(
    listingId: String,
    sheetState: SheetState,
    modifier: Modifier = Modifier,
    viewModel: PropertyDetailsViewModel = koinViewModel(),
    onClose: () -> Unit,
    onInvest: () -> Unit = {},
    onFullPurchase: () -> Unit = {}
) {
    val house by viewModel.house.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val currentImageIndex by viewModel.currentImageIndex.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    // Load property details on first composition
    LaunchedEffect(listingId) {
        viewModel.loadPropertyDetails(listingId)
    }

    // Content only - ModalBottomSheet is handled by PropertyDetailsBottomSheet
    BottomSheetContent(
            house = house,
            isLoading = isLoading,
            currentImageIndex = currentImageIndex,
            viewModel = viewModel,
            onClose = {
                coroutineScope.launch {
                    sheetState.hide()
                }
            },
            onInvest = {
                onInvest()
                coroutineScope.launch {
                    sheetState.hide()
                }
            },
            onFullPurchase = {
                onFullPurchase()
                coroutineScope.launch {
                    sheetState.hide()
                }
            }
        )
    }

@Composable
private fun BottomSheetContent(
    house: com.yet.domain.model.House?,
    isLoading: Boolean,
    currentImageIndex: Int,
    viewModel: PropertyDetailsViewModel,
    onClose: () -> Unit,
    onInvest: () -> Unit,
    onFullPurchase: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(dashboardBackground)
    ) {
        if (isLoading) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Image Gallery
                item {
                    ImageGallery(
                        images = house?.images ?: emptyList(),
                        currentIndex = currentImageIndex,
                        onPreviousClick = { viewModel.previousImage() },
                        onNextClick = { viewModel.nextImage() },
                        onIndexChange = { viewModel.setCurrentImageIndex(it) }
                    )
                }

                // Property Title and Location
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Text(
                            text = house?.name ?: house?.description ?: "",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = house?.address ?: "",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Property Characteristics Cards
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        CharacteristicCard(
                            icon = Icons.Default.Home,
                            label = stringResource(Res.string.details_bedrooms),
                            value = viewModel.bedrooms.toString(),
                            modifier = Modifier.weight(1f)
                        )
                        CharacteristicCard(
                            icon = Icons.Default.Home,
                            label = stringResource(Res.string.details_area),
                            value = "${viewModel.area.toInt()} м²",
                            modifier = Modifier.weight(1f)
                        )
                        CharacteristicCard(
                            icon = Icons.Default.TrendingUp,
                            label = stringResource(Res.string.details_yield),
                            value = "${viewModel.yield}%",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Investment Information Card
                item {
                    InvestmentInfoCard(
                        minShare = viewModel.minShare,
                        currentInvestors = viewModel.currentInvestors,
                        availablePercent = viewModel.availablePercent,
                        projectedIncome = viewModel.projectedIncomePerYear,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }

                // Description Card
                item {
                    DescriptionCard(
                        description = house?.description ?: house?.name ?: "",
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }

                // Action Buttons
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = onFullPurchase,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = MaterialTheme.colorScheme.onSurface
                            )
                        ) {
                            Text(stringResource(Res.string.details_full_purchase))
                        }
                        Button(
                            onClick = onInvest,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text(stringResource(Res.string.details_invest))
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun ImageGallery(
    images: List<String>,
    currentIndex: Int,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    onIndexChange: (Int) -> Unit
) {
    if (images.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(Color.White.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Нет изображений",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    val pagerState = rememberPagerState(pageCount = { images.size }, initialPage = currentIndex)
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(currentIndex) {
        if (pagerState.currentPage != currentIndex) {
            pagerState.animateScrollToPage(currentIndex)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                AsyncImage(
                    model = images[page],
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    onError = {}
                )
            }
        }

        // Navigation buttons
        if (images.size > 1) {
            // Previous button
            IconButton(
                onClick = {
                    coroutineScope.launch {
                        val prevPage = if (pagerState.currentPage == 0) {
                            images.size - 1
                        } else {
                            pagerState.currentPage - 1
                        }
                        pagerState.animateScrollToPage(prevPage)
                        onIndexChange(prevPage)
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(8.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.3f)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Предыдущее",
                        modifier = Modifier.padding(8.dp),
                        tint = Color.White
                    )
                }
            }

            // Next button
            IconButton(
                onClick = {
                    coroutineScope.launch {
                        val nextPage = (pagerState.currentPage + 1) % images.size
                        pagerState.animateScrollToPage(nextPage)
                        onIndexChange(nextPage)
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(8.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.3f)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "Следующее",
                        modifier = Modifier.padding(8.dp),
                        tint = Color.White
                    )
                }
            }

            // Page indicators
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                images.forEachIndexed { index, _ ->
                    Box(
                        modifier = Modifier
                            .size(if (index == pagerState.currentPage) 8.dp else 6.dp)
                            .clip(CircleShape)
                            .background(
                                if (index == pagerState.currentPage) {
                                    Color.White
                                } else {
                                    Color.White.copy(alpha = 0.5f)
                                }
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun CharacteristicCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.12f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun InvestmentInfoCard(
    minShare: Double,
    currentInvestors: Int,
    availablePercent: Int,
    projectedIncome: Double,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.12f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(Res.string.details_investment_info),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Icon(
                    imageVector = Icons.Default.People,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            InvestmentInfoRow(
                label = stringResource(Res.string.details_min_share),
                value = "${stringResource(Res.string.details_from)} ${formatCurrencyRubles(minShare)}"
            )
            Spacer(modifier = Modifier.height(12.dp))
            InvestmentInfoRow(
                label = stringResource(Res.string.details_current_investors),
                value = currentInvestors.toString()
            )
            Spacer(modifier = Modifier.height(12.dp))
            InvestmentInfoRow(
                label = stringResource(Res.string.details_available),
                value = "$availablePercent%",
                valueColor = MaterialTheme.colorScheme.tertiary
            )
            Spacer(modifier = Modifier.height(12.dp))
            InvestmentInfoRow(
                label = stringResource(Res.string.details_projected_income),
                value = formatCurrencyRubles(projectedIncome)
            )
        }
    }
}

@Composable
private fun InvestmentInfoRow(
    label: String,
    value: String,
    valueColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
    }
}

@Composable
private fun DescriptionCard(
    description: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.12f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = stringResource(Res.string.details_description),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 1.5
            )
        }
    }
}

