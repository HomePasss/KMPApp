package com.yet.home.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Store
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
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.yet.home.ui.component.theme.dashboardBackground
import com.yet.home.ui.components.InvestmentProgressIndicator
import com.yet.home.utils.formatCurrencyRubles
import com.yet.home.utils.formatTwoDecimalCommon
import com.yet.home.viewmodel.PropertyDetailsViewModel
import homepasss.composeapp.generated.resources.Res
import homepasss.composeapp.generated.resources.details_area
import homepasss.composeapp.generated.resources.details_bedrooms
import homepasss.composeapp.generated.resources.details_investment_info
import homepasss.composeapp.generated.resources.details_min_share
import homepasss.composeapp.generated.resources.details_projected_income
import homepasss.composeapp.generated.resources.details_yield
import homepasss.composeapp.generated.resources.invest_flow_amount
import homepasss.composeapp.generated.resources.invest_flow_card_cvv
import homepasss.composeapp.generated.resources.invest_flow_card_cvv_error
import homepasss.composeapp.generated.resources.invest_flow_card_cvv_placeholder
import homepasss.composeapp.generated.resources.invest_flow_card_data
import homepasss.composeapp.generated.resources.invest_flow_card_expiry
import homepasss.composeapp.generated.resources.invest_flow_card_expiry_error
import homepasss.composeapp.generated.resources.invest_flow_card_expiry_placeholder
import homepasss.composeapp.generated.resources.invest_flow_card_holder_name
import homepasss.composeapp.generated.resources.invest_flow_card_holder_name_placeholder
import homepasss.composeapp.generated.resources.invest_flow_card_number
import homepasss.composeapp.generated.resources.invest_flow_card_number_error
import homepasss.composeapp.generated.resources.invest_flow_card_number_placeholder
import homepasss.composeapp.generated.resources.invest_flow_choose_share
import homepasss.composeapp.generated.resources.invest_flow_choose_share_subtitle
import homepasss.composeapp.generated.resources.invest_flow_close
import homepasss.composeapp.generated.resources.invest_flow_confirm_payment
import homepasss.composeapp.generated.resources.invest_flow_continue
import homepasss.composeapp.generated.resources.invest_flow_document_egrn
import homepasss.composeapp.generated.resources.invest_flow_document_ownership
import homepasss.composeapp.generated.resources.invest_flow_document_technical
import homepasss.composeapp.generated.resources.invest_flow_documents
import homepasss.composeapp.generated.resources.invest_flow_income_per_month
import homepasss.composeapp.generated.resources.invest_flow_income_per_year
import homepasss.composeapp.generated.resources.invest_flow_investment_amount
import homepasss.composeapp.generated.resources.invest_flow_investment_details
import homepasss.composeapp.generated.resources.invest_flow_object
import homepasss.composeapp.generated.resources.invest_flow_payment_apple_pay
import homepasss.composeapp.generated.resources.invest_flow_payment_bank_card
import homepasss.composeapp.generated.resources.invest_flow_payment_bank_transfer
import homepasss.composeapp.generated.resources.invest_flow_payment_recommended
import homepasss.composeapp.generated.resources.invest_flow_payment_subtitle
import homepasss.composeapp.generated.resources.invest_flow_payment_title
import homepasss.composeapp.generated.resources.invest_flow_platform_commission
import homepasss.composeapp.generated.resources.invest_flow_review_subtitle
import homepasss.composeapp.generated.resources.invest_flow_review_title
import homepasss.composeapp.generated.resources.invest_flow_security_message
import homepasss.composeapp.generated.resources.invest_flow_share
import homepasss.composeapp.generated.resources.invest_flow_share_ownership
import homepasss.composeapp.generated.resources.invest_flow_total_cost
import homepasss.composeapp.generated.resources.invest_flow_total_to_pay
import homepasss.composeapp.generated.resources.invest_flow_card_type_visa
import homepasss.composeapp.generated.resources.invest_flow_card_type_mastercard
import homepasss.composeapp.generated.resources.common_square_meters
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.number
import kotlinx.datetime.todayIn
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Clock
import kotlin.time.ExperimentalTime


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InvestmentFlowScreen(
    listingId: String,
    navController: NavController,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PropertyDetailsViewModel = koinViewModel()
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
    )
    val coroutineScope = rememberCoroutineScope()

    var previousValue by remember { mutableStateOf<SheetValue?>(null) }

    LaunchedEffect(sheetState.currentValue) {
        if (previousValue == SheetValue.Expanded && sheetState.currentValue == SheetValue.Hidden) {
            onClose()
        }
        previousValue = sheetState.currentValue
    }
    val house by viewModel.house.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // Load property details on first composition
    LaunchedEffect(listingId) {
        viewModel.loadPropertyDetails(listingId)
    }

    // Calculate derived values
    val minShare = viewModel.minShare
    val totalPropertyValue = house?.cost ?: 0.0
    val yield = viewModel.yield

    // Calculate min and max share percentages
    val minSharePercentCalculated = if (totalPropertyValue > 0) {
        ((minShare / totalPropertyValue) * 100).toFloat()
    } else 1.0f
    val maxSharePercentCalculated = 15.0f

    // Ensure min is not greater than max
    val minSharePercent = minSharePercentCalculated.coerceAtMost(maxSharePercentCalculated)
    val maxSharePercent = maxSharePercentCalculated.coerceAtLeast(minSharePercentCalculated)

    // Share percentage state (slider value)
    // Initialize with minSharePercent, but only when data is first loaded
    var sharePercentage by remember { mutableStateOf<Float?>(null) }
    
    // Update sharePercentage when min/max values are available
    LaunchedEffect(minSharePercent, maxSharePercent, isLoading) {
        if (!isLoading && sharePercentage == null) {
            // First time initialization - set to minimum
            sharePercentage = minSharePercent
        } else if (!isLoading && sharePercentage != null) {
            // If values changed and current value is out of bounds, adjust it
            val currentValue = sharePercentage!!
            if (currentValue < minSharePercent || currentValue > maxSharePercent) {
                sharePercentage = currentValue.coerceIn(minSharePercent, maxSharePercent)
            }
        }
    }
    
    // Use minSharePercent as fallback if sharePercentage is null
    val currentSharePercentage = sharePercentage ?: minSharePercent

    // Calculate investment amount based on share percentage
    val investmentValue = (totalPropertyValue * currentSharePercentage.toDouble()) / 100
    val isValidAmount = currentSharePercentage >= minSharePercent && currentSharePercentage <= maxSharePercent

    // Calculate income
    val estimatedIncomePerYear = (investmentValue * yield) / 100
    val estimatedIncomePerMonth = estimatedIncomePerYear / 12

    val propertyTitle = house?.name ?: house?.description ?: ""

    // Pager state
    val pagerState = rememberPagerState(pageCount = { 3 }, initialPage = 0)

    ModalBottomSheet(
        onDismissRequest = {
            coroutineScope.launch {
                sheetState.hide()
            }
        },
        sheetState = sheetState,
        containerColor = Color.Transparent,
        dragHandle = {
            // Custom drag handle with close button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .width(40.dp)
                        .height(4.dp),
                    shape = RoundedCornerShape(2.dp),
                    color = Color.White.copy(alpha = 0.3f)
                ) {}
                // Close button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    IconButton(
                        onClick = {
                            coroutineScope.launch {
                                sheetState.hide()
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = stringResource(Res.string.invest_flow_close),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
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
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                ) {
                    // Progress Indicator
                    InvestmentProgressIndicator(
                        currentStep = pagerState.currentPage + 1,
                        modifier = Modifier.padding(horizontal = 0.dp, vertical = 16.dp)
                    )

                    // Horizontal Pager with 3 pages
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f),
                        userScrollEnabled = true
                    ) { page ->
                        when (page) {
                                    0 -> {
                                        // Page 1: Investment Share Selection
                                        InvestmentSharePage(
                                            sharePercentage = currentSharePercentage,
                                            onSharePercentageChange = { newPercentage ->
                                                sharePercentage = newPercentage.coerceIn(
                                                    minSharePercent,
                                                    maxSharePercent
                                                )
                                            },
                                    minSharePercent = minSharePercent,
                                    maxSharePercent = maxSharePercent,
                                    investmentAmount = investmentValue,
                                    incomePerYear = estimatedIncomePerYear,
                                    incomePerMonth = estimatedIncomePerMonth,
                                    house = house,
                                    viewModel = viewModel,
                                    isValidAmount = isValidAmount,
                                    onNext = {
                                        coroutineScope.launch {
                                            pagerState.animateScrollToPage(1)
                                        }
                                    }
                                )
                            }

                            1 -> {
                                // Page 2: Investment Review
                                InvestmentReviewPage(
                                    sharePercentage = currentSharePercentage,
                                    investmentAmount = investmentValue,
                                    propertyTitle = propertyTitle,
                                    onNext = {
                                        coroutineScope.launch {
                                            pagerState.animateScrollToPage(2)
                                        }
                                    }
                                )
                            }

                            2 -> {
                                // Page 3: Payment
                                PaymentPage(
                                    listingId = listingId,
                                    sharePercentage = currentSharePercentage,
                                    investmentAmount = investmentValue,
                                    propertyTitle = propertyTitle,
                                    navController = navController
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Page 1: Investment Share Selection
@Composable
private fun InvestmentSharePage(
    sharePercentage: Float,
    onSharePercentageChange: (Float) -> Unit,
    minSharePercent: Float,
    maxSharePercent: Float,
    investmentAmount: Double,
    incomePerYear: Double,
    incomePerMonth: Double,
    house: com.yet.domain.model.House?,
    viewModel: PropertyDetailsViewModel,
    isValidAmount: Boolean,
    onNext: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Title and Subtitle
        item {
            Column {
                Text(
                    text = stringResource(Res.string.invest_flow_choose_share),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(Res.string.invest_flow_choose_share_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Property Info Card
        item {
            PropertyInfoCard(
                title = house?.name ?: house?.description ?: "",
                location = house?.address ?: "",
                bedrooms = viewModel.bedrooms,
                area = viewModel.area,
                yield = viewModel.yield
            )
        }

        // Investment Share Card with Slider
        item {
            InvestmentShareCard(
                sharePercentage = sharePercentage,
                onSharePercentageChange = onSharePercentageChange,
                minSharePercent = minSharePercent,
                maxSharePercent = maxSharePercent,
                investmentAmount = investmentAmount,
                incomePerYear = incomePerYear,
                incomePerMonth = incomePerMonth
            )
        }

        // Investment Details Card
        item {
            InvestmentDetailsCard(
                minShare = viewModel.minShare,
                totalValue = house?.cost ?: 0.0,
                yield = viewModel.yield,
                projectedIncomePerYear = viewModel.projectedIncomePerYear
            )
        }

        // Continue Button
        item {
            Button(
                onClick = onNext,
                modifier = Modifier.fillMaxWidth(),
                enabled = isValidAmount,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = stringResource(Res.string.invest_flow_continue),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

// Page 2: Investment Review
@Composable
private fun InvestmentReviewPage(
    sharePercentage: Float,
    investmentAmount: Double,
    propertyTitle: String,
    onNext: () -> Unit
) {
    // Calculate platform commission (0.5% of investment)
    val platformCommission = investmentAmount * 0.005
    val totalToPay = investmentAmount + platformCommission

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Title and Subtitle
        item {
            Column {
                Text(
                    text = stringResource(Res.string.invest_flow_review_title),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(Res.string.invest_flow_review_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Investment Details Card
        item {
            InvestmentDetailsReviewCard(
                propertyTitle = propertyTitle,
                sharePercentage = sharePercentage,
                investmentAmount = investmentAmount,
                platformCommission = platformCommission,
                totalToPay = totalToPay
            )
        }

        // Documents Card
        item {
            DocumentsCard()
        }

        // Continue Button
        item {
            Button(
                onClick = onNext,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = stringResource(Res.string.invest_flow_continue),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

enum class PaymentMethod {
    APPLE_PAY,
    BANK_CARD,
    BANK_TRANSFER
}

// Page 3: Payment
@Composable
private fun PaymentPage(
    listingId: String,
    sharePercentage: Float,
    investmentAmount: Double,
    propertyTitle: String,
    navController: NavController
) {
    var selectedPaymentMethod by remember { mutableStateOf<PaymentMethod?>(null) }

    // Card form fields
    var cardNumber by remember { mutableStateOf("") }
    var cardExpiry by remember { mutableStateOf("") }
    var cardCvv by remember { mutableStateOf("") }
    var cardHolderName by remember { mutableStateOf("") }

    // Validation
    val isCardFormValid = remember(cardNumber, cardExpiry, cardCvv, cardHolderName) {
        isValidCardNumber(cardNumber) &&
                isValidExpiry(cardExpiry) &&
                isValidCvv(cardCvv) &&
                cardHolderName.trim().isNotEmpty()
    }

    val isFormValid = when (selectedPaymentMethod) {
        PaymentMethod.BANK_CARD -> isCardFormValid
        PaymentMethod.APPLE_PAY, PaymentMethod.BANK_TRANSFER -> true
        null -> false
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Title and Subtitle
        item {
            Column {
                Text(
                    text = stringResource(Res.string.invest_flow_payment_title),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(Res.string.invest_flow_payment_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Payment Methods
        item {
            PaymentMethodCard(
                title = stringResource(Res.string.invest_flow_payment_apple_pay),
                subtitle = stringResource(Res.string.invest_flow_payment_recommended),
                icon = Icons.Default.Store,
                iconTint = Color(0xFFFF3B30),
                isSelected = selectedPaymentMethod == PaymentMethod.APPLE_PAY,
                isRecommended = true,
                onClick = { selectedPaymentMethod = PaymentMethod.APPLE_PAY }
            )
        }

        item {
            PaymentMethodCard(
                title = stringResource(Res.string.invest_flow_payment_bank_card),
                icon = Icons.Default.CreditCard,
                iconTint = Color(0xFFFFD700),
                isSelected = selectedPaymentMethod == PaymentMethod.BANK_CARD,
                onClick = { selectedPaymentMethod = PaymentMethod.BANK_CARD }
            )
        }

        item {
            PaymentMethodCard(
                title = stringResource(Res.string.invest_flow_payment_bank_transfer),
                icon = Icons.Default.Store,
                iconTint = Color(0xFFFFD700),
                isSelected = selectedPaymentMethod == PaymentMethod.BANK_TRANSFER,
                onClick = { selectedPaymentMethod = PaymentMethod.BANK_TRANSFER }
            )
        }

        // Card Form (shown only when BANK_CARD is selected)
        if (selectedPaymentMethod == PaymentMethod.BANK_CARD) {
            item {
                CardForm(
                    cardNumber = cardNumber,
                    onCardNumberChange = { cardNumber = formatCardNumber(it) },
                    cardExpiry = cardExpiry,
                    onCardExpiryChange = { cardExpiry = formatExpiry(it) },
                    cardCvv = cardCvv,
                    onCardCvvChange = { cardCvv = formatCvv(it) },
                    cardHolderName = cardHolderName,
                    onCardHolderNameChange = { cardHolderName = it }
                )
            }
        }

        // Security Message
        item {
            SecurityMessageCard()
        }

        // Confirm Payment Button
        item {
            Button(
                onClick = {
                    navController.navigate(
                        com.yet.home.ui.navigation.NavDestination.InvestmentSuccess(
                            listingId = listingId,
                            sharePercentage = sharePercentage,
                            investmentAmount = investmentAmount,
                            propertyTitle = propertyTitle
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = isFormValid,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = stringResource(Res.string.invest_flow_confirm_payment),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

// Shared components for pages
@Composable
private fun PropertyInfoCard(
    title: String,
    location: String,
    bedrooms: Int,
    area: Double,
    yield: Double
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
                text = title,
                style = MaterialTheme.typography.titleLarge,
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
                    text = location,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoItem(
                    label = stringResource(Res.string.details_bedrooms),
                    value = bedrooms.toString(),
                    modifier = Modifier.weight(1f)
                )
                InfoItem(
                    label = stringResource(Res.string.details_area),
                    value = "${area.toInt()} ${stringResource(Res.string.common_square_meters)}",
                    modifier = Modifier.weight(1f)
                )
                InfoItem(
                    label = stringResource(Res.string.details_yield),
                    value = "${yield}%",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun InfoItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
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

@Composable
private fun InvestmentShareCard(
    sharePercentage: Float,
    onSharePercentageChange: (Float) -> Unit,
    minSharePercent: Float,
    maxSharePercent: Float,
    investmentAmount: Double,
    incomePerYear: Double,
    incomePerMonth: Double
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
            modifier = Modifier.padding(20.dp)
        ) {
            // Share of Ownership Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(Res.string.invest_flow_share_ownership),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${formatTwoDecimalCommon(sharePercentage.toDouble())}%",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Slider
            val range = maxSharePercent - minSharePercent
            val calculatedSteps = if (range > 0.5f) {
                ((range / 0.5f).toInt() - 1).coerceAtLeast(0)
            } else {
                0
            }
            Slider(
                value = sharePercentage,
                onValueChange = onSharePercentageChange,
                valueRange = minSharePercent..maxSharePercent,
                steps = calculatedSteps,
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = MaterialTheme.colorScheme.primary,
                    inactiveTrackColor = Color.White.copy(alpha = 0.3f)
                )
            )

            // Min and Max labels
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${formatTwoDecimalCommon(minSharePercent.toDouble())}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${formatTwoDecimalCommon(maxSharePercent.toDouble())}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Investment Amount
            InvestmentInfoRow(
                label = stringResource(Res.string.invest_flow_investment_amount),
                value = formatCurrencyRubles(investmentAmount),
                valueBackgroundColor = MaterialTheme.colorScheme.primaryContainer
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Income per Year
            InvestmentInfoRow(
                label = stringResource(Res.string.invest_flow_income_per_year),
                value = formatCurrencyRubles(incomePerYear),
                valueBackgroundColor = MaterialTheme.colorScheme.tertiaryContainer
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Income per Month
            InvestmentInfoRow(
                label = stringResource(Res.string.invest_flow_income_per_month),
                value = formatCurrencyRubles(incomePerMonth),
                valueBackgroundColor = MaterialTheme.colorScheme.tertiaryContainer
            )
        }
    }
}

@Composable
private fun InvestmentInfoRow(
    label: String,
    value: String,
    valueBackgroundColor: Color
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
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = valueBackgroundColor
        ) {
            Text(
                text = value,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun InvestmentDetailsCard(
    minShare: Double,
    totalValue: Double,
    yield: Double,
    projectedIncomePerYear: Double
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
                    imageVector = Icons.Default.TrendingUp,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            InvestmentDetailRow(
                label = stringResource(Res.string.details_min_share),
                value = formatCurrencyRubles(minShare)
            )
            Spacer(modifier = Modifier.height(12.dp))
            InvestmentDetailRow(
                label = stringResource(Res.string.invest_flow_total_cost),
                value = formatCurrencyRubles(totalValue)
            )
            Spacer(modifier = Modifier.height(12.dp))
            InvestmentDetailRow(
                label = stringResource(Res.string.details_yield),
                value = "${yield}%"
            )
            Spacer(modifier = Modifier.height(12.dp))
            InvestmentDetailRow(
                label = stringResource(Res.string.details_projected_income),
                value = formatCurrencyRubles(projectedIncomePerYear)
            )
        }
    }
}

@Composable
private fun InvestmentDetailRow(
    label: String,
    value: String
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
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun InvestmentDetailsReviewCard(
    propertyTitle: String,
    sharePercentage: Float,
    investmentAmount: Double,
    platformCommission: Double,
    totalToPay: Double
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

            ReviewRow(label = stringResource(Res.string.invest_flow_object), value = propertyTitle)
            Spacer(modifier = Modifier.height(12.dp))
            ReviewRow(
                label = stringResource(Res.string.invest_flow_share),
                value = "${formatTwoDecimalCommon(sharePercentage.toDouble())}%"
            )
            Spacer(modifier = Modifier.height(12.dp))
            ReviewRow(label = stringResource(Res.string.invest_flow_amount), value = formatCurrencyRubles(investmentAmount))

            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White.copy(alpha = 0.1f)
            ) {
                Spacer(modifier = Modifier.height(1.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))

            ReviewRow(
                label = stringResource(Res.string.invest_flow_platform_commission),
                value = formatCurrencyRubles(platformCommission)
            )
            Spacer(modifier = Modifier.height(12.dp))
            ReviewRow(
                label = stringResource(Res.string.invest_flow_total_to_pay),
                value = formatCurrencyRubles(totalToPay),
                valueColor = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun ReviewRow(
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

@Composable
private fun DocumentsCard() {
    val documents = listOf(
        stringResource(Res.string.invest_flow_document_ownership),
        stringResource(Res.string.invest_flow_document_egrn),
        stringResource(Res.string.invest_flow_document_technical)
    )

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
                text = stringResource(Res.string.invest_flow_documents),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(16.dp))

            documents.forEach { document ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = document,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PaymentMethodCard(
    title: String,
    subtitle: String? = null,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    isSelected: Boolean,
    isRecommended: Boolean = false,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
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
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(32.dp)
                )
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (subtitle != null) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }
            RadioButton(
                selected = isSelected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(
                    selectedColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    }
}

@Composable
private fun SecurityMessageCard() {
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
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = null,
                tint = Color(0xFFFFD700),
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = stringResource(Res.string.invest_flow_security_message),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

// Card Form Component
@Composable
private fun CardForm(
    cardNumber: String,
    onCardNumberChange: (String) -> Unit,
    cardExpiry: String,
    onCardExpiryChange: (String) -> Unit,
    cardCvv: String,
    onCardCvvChange: (String) -> Unit,
    cardHolderName: String,
    onCardHolderNameChange: (String) -> Unit
) {
    val isCardNumberValid = isValidCardNumber(cardNumber)
    val cardType = detectCardType(cardNumber)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.12f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(Res.string.invest_flow_card_data),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Card Number
            OutlinedTextField(
                value = cardNumber,
                onValueChange = onCardNumberChange,
                label = { Text(stringResource(Res.string.invest_flow_card_number)) },
                placeholder = { Text(stringResource(Res.string.invest_flow_card_number_placeholder)) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                singleLine = true,
                isError = cardNumber.isNotEmpty() && !isCardNumberValid,
                supportingText = {
                    if (cardNumber.isNotEmpty() && !isCardNumberValid) {
                        Text(
                            text = stringResource(Res.string.invest_flow_card_number_error),
                            color = MaterialTheme.colorScheme.error
                        )
                    } else if (isCardNumberValid && cardType != null) {
                        Text(
                            text = cardType,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                trailingIcon = {
                    if (isCardNumberValid && cardType != null) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                    errorBorderColor = MaterialTheme.colorScheme.error,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                ),
                shape = RoundedCornerShape(12.dp)
            )

            // Expiry and CVV Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Expiry Date
                OutlinedTextField(
                    value = cardExpiry,
                    onValueChange = onCardExpiryChange,
                    label = { Text(stringResource(Res.string.invest_flow_card_expiry)) },
                    placeholder = { Text(stringResource(Res.string.invest_flow_card_expiry_placeholder)) },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Next
                    ),
                    singleLine = true,
                    isError = cardExpiry.isNotEmpty() && !isValidExpiry(cardExpiry),
                    supportingText = {
                        if (cardExpiry.isNotEmpty() && !isValidExpiry(cardExpiry)) {
                            Text(
                                text = stringResource(Res.string.invest_flow_card_expiry_error),
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                        errorBorderColor = MaterialTheme.colorScheme.error,
                        focusedLabelColor = MaterialTheme.colorScheme.primary,
                        unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        focusedTextColor = MaterialTheme.colorScheme.onSurface,
                        unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                // CVV
                OutlinedTextField(
                    value = cardCvv,
                    onValueChange = onCardCvvChange,
                    label = { Text(stringResource(Res.string.invest_flow_card_cvv)) },
                    placeholder = { Text(stringResource(Res.string.invest_flow_card_cvv_placeholder)) },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Next
                    ),
                    singleLine = true,
                    isError = cardCvv.isNotEmpty() && !isValidCvv(cardCvv),
                    supportingText = {
                        if (cardCvv.isNotEmpty() && !isValidCvv(cardCvv)) {
                            Text(
                                text = stringResource(Res.string.invest_flow_card_cvv_error),
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                        errorBorderColor = MaterialTheme.colorScheme.error,
                        focusedLabelColor = MaterialTheme.colorScheme.primary,
                        unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        focusedTextColor = MaterialTheme.colorScheme.onSurface,
                        unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            // Card Holder Name
            OutlinedTextField(
                value = cardHolderName,
                onValueChange = onCardHolderNameChange,
                label = { Text(stringResource(Res.string.invest_flow_card_holder_name)) },
                placeholder = { Text(stringResource(Res.string.invest_flow_card_holder_name_placeholder)) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done
                ),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                ),
                shape = RoundedCornerShape(12.dp)
            )
        }
    }
}

// Validation functions
private fun isValidCardNumber(cardNumber: String): Boolean {
    val digitsOnly = cardNumber.replace(" ", "")
    if (digitsOnly.isEmpty()) return false

    // Visa: starts with 4, 13 or 16 digits
    val isVisa = digitsOnly.matches(Regex("^4\\d{12}(\\d{3})?$"))

    // MasterCard: starts with 5, 16 digits (51-55)
    val isMasterCard = digitsOnly.matches(Regex("^5[1-5]\\d{14}$"))

    return isVisa || isMasterCard
}

@Composable
private fun detectCardType(cardNumber: String): String? {
    val digitsOnly = cardNumber.replace(" ", "")
    if (digitsOnly.isEmpty()) return null

    return when {
        digitsOnly.matches(Regex("^4\\d{12}(\\d{3})?$")) -> stringResource(Res.string.invest_flow_card_type_visa)
        digitsOnly.matches(Regex("^5[1-5]\\d{14}$")) -> stringResource(Res.string.invest_flow_card_type_mastercard)
        else -> null
    }
}

@OptIn(ExperimentalTime::class)
private fun isValidExpiry(expiry: String): Boolean {
    if (expiry.length != 5 || !expiry.matches(Regex("\\d{2}/\\d{2}"))) {
        return false
    }

    val parts = expiry.split("/")
    val month = parts[0].toIntOrNull() ?: return false
    val year = parts[1].toIntOrNull() ?: return false

    if (month < 1 || month > 12) return false

    // Check if expiry is in the future
    val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
    val currentMonth = today.month.number

    // Convert 2-digit year to full year (assuming 20xx for years 00-99)
    val fullYear = 2000 + year

    return try {
        // Compare year and month (card expires at the end of the month)
        if (fullYear > today.year) {
            true // Future year
        } else if (fullYear == today.year) {
            month >= currentMonth // Same year, check month
        } else {
            false // Past year
        }
    } catch (e: Exception) {
        false
    }
}

private fun isValidCvv(cvv: String): Boolean {
    return cvv.matches(Regex("^\\d{3}$"))
}

// Formatting functions
private fun formatCardNumber(input: String): String {
    val digitsOnly = input.filter { it.isDigit() }
    if (digitsOnly.length > 16) return input

    return digitsOnly.chunked(4).joinToString(" ")
}

private fun formatExpiry(input: String): String {
    val digitsOnly = input.filter { it.isDigit() }
    if (digitsOnly.length > 4) return input

    return when {
        digitsOnly.length <= 2 -> digitsOnly
        else -> "${digitsOnly.take(2)}/${digitsOnly.drop(2)}"
    }
}

private fun formatCvv(input: String): String {
    return input.filter { it.isDigit() }.take(3)
}

