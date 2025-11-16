package com.yet.home.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.yet.home.ui.component.theme.dashboardBackground
import com.yet.home.utils.formatCurrencyRubles
import com.yet.home.utils.formatCurrencyRublesCompact
import com.yet.home.utils.formatNumberWithSpaces
import com.yet.home.utils.formatTwoDecimalCommon
import com.yet.home.viewmodel.AuthViewModel
import com.yet.home.viewmodel.ProfileViewModel
import homepasss.composeapp.generated.resources.Res
import homepasss.composeapp.generated.resources.guest
import homepasss.composeapp.generated.resources.portfolio_empty
import homepasss.composeapp.generated.resources.profile_asset_commercial
import homepasss.composeapp.generated.resources.profile_asset_distribution
import homepasss.composeapp.generated.resources.profile_asset_land
import homepasss.composeapp.generated.resources.profile_asset_legend
import homepasss.composeapp.generated.resources.profile_asset_parking
import homepasss.composeapp.generated.resources.profile_asset_residential
import homepasss.composeapp.generated.resources.profile_auth_required
import homepasss.composeapp.generated.resources.profile_details
import homepasss.composeapp.generated.resources.profile_in_portfolio
import homepasss.composeapp.generated.resources.profile_login_button
import homepasss.composeapp.generated.resources.profile_logout
import homepasss.composeapp.generated.resources.profile_monthly_income
import homepasss.composeapp.generated.resources.profile_my_objects
import homepasss.composeapp.generated.resources.profile_objects
import homepasss.composeapp.generated.resources.profile_per_month
import homepasss.composeapp.generated.resources.profile_portfolio_dynamics
import homepasss.composeapp.generated.resources.profile_share
import homepasss.composeapp.generated.resources.profile_title
import homepasss.composeapp.generated.resources.profile_total_income
import homepasss.composeapp.generated.resources.profile_total_value_title
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel = koinViewModel(),
    profileViewModel: ProfileViewModel = koinViewModel(),
    onLogout: () -> Unit,
    onNavigateToAuth: () -> Unit
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    val propertyShares by profileViewModel.propertyShares.collectAsState()
    val totalValue by profileViewModel.totalValue.collectAsState()
    val isLoading by profileViewModel.isLoading.collectAsState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(Res.string.profile_title),
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors().copy(
                    containerColor = Color.Transparent
                )
            )
        },
        content = { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(dashboardBackground)
            ) {
                currentUser?.let { user ->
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
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(top = innerPadding.calculateTopPadding())
                                .padding(horizontal = 16.dp),
                            contentPadding = PaddingValues(vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            item {
                                Spacer(modifier = Modifier.height(8.dp))
                            }

                            // User Avatar and Info Card
                            item {
                                UserProfileCard(
                                    userName = currentUser?.name ?: "",
                                    userEmail = currentUser?.email ?: "",
                                    onLogoutClick = {
                                        authViewModel.logout()
                                        onLogout()
                                    }
                                )
                            }

                            // Total Value Card
                            item {
                                TotalValueCard(totalValue = totalValue)
                            }

                            // Portfolio Dynamics Card (simplified chart placeholder)
                            item {
                                PortfolioDynamicsCard()
                            }

                            // Asset Distribution Card (simplified pie chart placeholder)
                            item {
                                AssetDistributionCard(propertyShares = propertyShares)
                            }

                            // My Objects Section
                            item {
                                Text(
                                    text = stringResource(Res.string.profile_my_objects),
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }

                            // Property Shares as Objects
                            items(propertyShares) { share ->
                                PropertyObjectCard(share = share)
                            }

                            // If no objects, show empty state
                            if (propertyShares.isEmpty()) {
                                item {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(32.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = stringResource(Res.string.portfolio_empty),
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            // Summary Cards Row
                            item {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    SummaryCard(
                                        title = stringResource(Res.string.profile_total_income),
                                        value = calculateTotalIncome(propertyShares),
                                        subtitle = stringResource(Res.string.profile_per_month),
                                        modifier = Modifier.weight(1f)
                                    )
                                    SummaryCard(
                                        title = stringResource(Res.string.profile_objects),
                                        value = propertyShares.size.toString(),
                                        subtitle = stringResource(Res.string.profile_in_portfolio),
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }

                            item {
                                Spacer(modifier = Modifier.height(80.dp))
                            }
                        }
                    }
                } ?: run {
                    // User not authenticated - show auth prompt
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = stringResource(Res.string.profile_auth_required),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = onNavigateToAuth,
                            modifier = Modifier.fillMaxWidth(0.8f)
                        ) {
                            Text(stringResource(Res.string.profile_login_button))
                        }
                    }
                }
            }
        }
    )
}

@Composable
private fun UserProfileCard(
    userName: String,
    userEmail: String,
    onLogoutClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.12f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Surface(
                modifier = Modifier.size(64.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            // Name and Email
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = userName.ifEmpty { stringResource(Res.string.guest) },
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = userEmail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Logout Icon
            IconButton(
                onClick = onLogoutClick
            ) {
                Icon(
                    imageVector = Icons.Default.ExitToApp,
                    contentDescription = stringResource(Res.string.profile_logout),
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
private fun TotalValueCard(totalValue: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
                text = stringResource(Res.string.profile_total_value_title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            val displayValue = if (totalValue > 0) totalValue else 8450000.0
            Text(
                text = formatCurrencyRubles(displayValue),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Mock change data
            val changeAmount = 145230.0
            val changePercentage = 1.75
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowUpward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.tertiary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "+${formatCurrencyRublesCompact(changeAmount)} (+${
                        formatTwoDecimalCommon(
                            changePercentage
                        )
                    }%)",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
        }
    }
}

@Composable
private fun PortfolioDynamicsCard() {
    // Mock data for portfolio growth over 5 years
    val portfolioData = listOf(
        7500000.0, // 2020
        7800000.0, // 2021
        8100000.0, // 2022
        8300000.0, // 2023
        8450000.0  // 2024
    )
    
    val years = listOf("2020", "2021", "2022", "2023", "2024")
    
    Card(
        modifier = Modifier.fillMaxWidth(),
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
                text = stringResource(Res.string.profile_portfolio_dynamics),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Chart
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .padding(vertical = 8.dp, horizontal = 4.dp)
            ) {
                // Y-axis labels
                val minValue = portfolioData.minOrNull() ?: 0.0
                val maxValue = portfolioData.maxOrNull() ?: 1.0
                val range = maxValue - minValue
                
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(end = 8.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = formatCompactNumber(maxValue),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                        modifier = Modifier.padding(start = 4.dp)
                    )
                    Text(
                        text = formatCompactNumber(minValue + range / 2),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                        modifier = Modifier.padding(start = 4.dp)
                    )
                    Text(
                        text = formatCompactNumber(minValue),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }

                // Chart area with graph
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 50.dp, end = 8.dp, bottom = 24.dp, top = 8.dp)
                ) {
                    PortfolioChart(
                        data = portfolioData,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // X-axis labels (years)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 50.dp, end = 8.dp, bottom = 4.dp)
                        .align(Alignment.BottomStart),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    years.forEach { year ->
                        Text(
                            text = year,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PortfolioChart(
    data: List<Double>,
    modifier: Modifier = Modifier
) {
    val primaryColor = MaterialTheme.colorScheme.primary
    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        
        // Calculate min and max values
        val minValue = data.minOrNull() ?: 0.0
        val maxValue = data.maxOrNull() ?: 1.0
        val range = maxValue - minValue
        
        // Calculate points
        val points = data.mapIndexed { index, value ->
            val x = (index.toFloat() / (data.size - 1).coerceAtLeast(1)) * width
            val normalizedValue = ((value - minValue) / range.coerceAtLeast(0.1))
            val y = height - (normalizedValue * height)
            Offset(x, y.toFloat())
        }
        
        // Draw grid lines
        val gridColor = Color.White.copy(alpha = 0.1f)
        for (i in 0..2) {
            val y = (i * height / 2)
            drawLine(
                color = gridColor,
                start = Offset(0f, y),
                end = Offset(width, y),
                strokeWidth = 1.dp.toPx()
            )
        }
        
        // Draw line
        if (points.size > 1) {
            val path = Path().apply {
                moveTo(points[0].x, points[0].y)
                for (i in 1 until points.size) {
                    lineTo(points[i].x, points[i].y)
                }
            }
            
            drawPath(
                path = path,
                color = primaryColor,
                style = Stroke(
                    width = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )
            )
        }
        
        // Draw points
        points.forEach { point ->
            drawCircle(
                color = primaryColor,
                radius = 4.dp.toPx(),
                center = point
            )
            // White center for points
            drawCircle(
                color = Color.White,
                radius = 2.dp.toPx(),
                center = point
            )
        }
    }
}

@Composable
private fun AssetDistributionCard(propertyShares: List<com.yet.domain.model.PropertyShare>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
                text = stringResource(Res.string.profile_asset_distribution),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Simplified pie chart placeholder
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.05f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "45%",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                // Legend
                Column(
                    modifier = Modifier.padding(start = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LegendItem(
                        label = stringResource(Res.string.profile_asset_residential),
                        percentage = 45,
                        color = Color(0xFF3B82F6)
                    )
                    LegendItem(
                        label = stringResource(Res.string.profile_asset_commercial),
                        percentage = 30,
                        color = Color(0xFF8B5CF6)
                    )
                    LegendItem(
                        label = stringResource(Res.string.profile_asset_land),
                        percentage = 15,
                        color = Color(0xFFEC4899)
                    )
                    LegendItem(
                        label = stringResource(Res.string.profile_asset_parking),
                        percentage = 10,
                        color = Color(0xFF06B6D4)
                    )
                }
            }
        }
    }
}

@Composable
private fun LegendItem(label: String, percentage: Int, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = stringResource(Res.string.profile_asset_legend, label, percentage),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PropertyObjectCard(share: com.yet.domain.model.PropertyShare) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = share.propertyTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Москва, Сити", // Mock location
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = formatCurrencyRubles(share.currentValue),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowUpward,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "+6%", // Mock change
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                    Text(
                        text = "${stringResource(Res.string.profile_share)} ${formatTwoDecimalCommon(share.percentage)}%",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = stringResource(Res.string.profile_monthly_income),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = formatCurrencyRublesCompact(12500.0), // Mock income
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(
                onClick = { /* Navigate to details */ }
            ) {
                Text(
                    text = stringResource(Res.string.profile_details),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun SummaryCard(
    title: String,
    value: String,
    subtitle: String,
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
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun calculateTotalIncome(propertyShares: List<com.yet.domain.model.PropertyShare>): String {
    // Mock calculation: 12500 per share
    val totalIncome = propertyShares.size * 12500.0
    return formatCurrencyRubles(totalIncome)
}

private fun formatCompactNumber(value: Double): String {
    return when {
        value >= 1_000_000_000 -> {
            val billions = value / 1_000_000_000
            "${formatTwoDecimalCommon(billions)}B"
        }
        value >= 1_000_000 -> {
            val millions = value / 1_000_000
            "${formatTwoDecimalCommon(millions)}M"
        }
        value >= 1_000 -> {
            val thousands = value / 1_000
            "${formatTwoDecimalCommon(thousands)}K"
        }
        else -> {
            value.toLong().toString()
        }
    }
}
