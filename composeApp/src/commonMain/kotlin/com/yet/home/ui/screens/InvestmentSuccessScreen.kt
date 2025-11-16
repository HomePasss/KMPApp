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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.yet.home.ui.component.theme.dashboardBackground
import com.yet.home.utils.formatCurrencyRubles
import com.yet.home.utils.formatTwoDecimalCommon
import homepasss.composeapp.generated.resources.Res
import homepasss.composeapp.generated.resources.details_projected_income
import homepasss.composeapp.generated.resources.invest_flow_amount
import homepasss.composeapp.generated.resources.invest_flow_investment_details
import homepasss.composeapp.generated.resources.invest_flow_object
import homepasss.composeapp.generated.resources.invest_success_go_to_portfolio
import homepasss.composeapp.generated.resources.invest_success_message
import homepasss.composeapp.generated.resources.invest_success_share
import homepasss.composeapp.generated.resources.invest_success_title
import homepasss.composeapp.generated.resources.invest_success_your_share
import org.jetbrains.compose.resources.stringResource

@Composable
fun InvestmentSuccessScreen(
    listingId: String,
    sharePercentage: Float,
    investmentAmount: Double,
    propertyTitle: String,
    navController: NavController,
    modifier: Modifier = Modifier
) {
    // Calculate estimated income (12.5% yield as default)
    val yield = 12.5
    val estimatedIncomePerYear = (investmentAmount * yield) / 100
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        content = { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(dashboardBackground)
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = innerPadding.calculateTopPadding())
                        .padding(horizontal = 16.dp),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    item {
                        Spacer(modifier = Modifier.height(32.dp))
                    }

                    // Success Icon
                    item {
                        Surface(
                            modifier = Modifier.size(80.dp),
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.tertiary
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(48.dp)
                                )
                            }
                        }
                    }

                    // Title
                    item {
                        Text(
                            text = stringResource(Res.string.invest_success_title),
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }

                    // Message
                    item {
                        Text(
                            text = stringResource(Res.string.invest_success_message),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }

                    // Investment Details Card
                    item {
                        SuccessInvestmentDetailsCard(
                            propertyTitle = propertyTitle,
                            sharePercentage = sharePercentage,
                            investmentAmount = investmentAmount,
                            estimatedIncomePerYear = estimatedIncomePerYear
                        )
                    }

                    // Action Buttons
                    item {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = {
                                    // Navigate to portfolio
                                    navController.navigate(com.yet.home.ui.navigation.NavDestination.Profile) {
                                        popUpTo(com.yet.home.ui.navigation.NavDestination.Home) {
                                            inclusive = false
                                        }
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                )
                            ) {
                                Text(
                                    text = stringResource(Res.string.invest_success_go_to_portfolio),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            OutlinedButton(
                                onClick = {
                                    // TODO: Implement share functionality
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                )
                            ) {
                                Text(
                                    text = stringResource(Res.string.invest_success_share),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            }
        }
    )
}

@Composable
private fun SuccessInvestmentDetailsCard(
    propertyTitle: String,
    sharePercentage: Float,
    investmentAmount: Double,
    estimatedIncomePerYear: Double
) {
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
                text = stringResource(Res.string.invest_flow_investment_details),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(16.dp))

            SuccessDetailRow(label = stringResource(Res.string.invest_flow_object), value = propertyTitle)
            Spacer(modifier = Modifier.height(12.dp))
            SuccessDetailRow(label = stringResource(Res.string.invest_success_your_share), value = "${formatTwoDecimalCommon(sharePercentage.toDouble())}%")
            Spacer(modifier = Modifier.height(12.dp))
            SuccessDetailRow(label = stringResource(Res.string.invest_flow_amount), value = formatCurrencyRubles(investmentAmount))
            Spacer(modifier = Modifier.height(12.dp))
            SuccessDetailRow(
                label = stringResource(Res.string.details_projected_income),
                value = formatCurrencyRubles(estimatedIncomePerYear),
                valueColor = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

@Composable
private fun SuccessDetailRow(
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
            style = MaterialTheme.typography.bodyLarge,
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

