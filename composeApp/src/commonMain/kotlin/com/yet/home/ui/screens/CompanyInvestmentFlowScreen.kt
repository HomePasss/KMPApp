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
import androidx.compose.material.icons.filled.Store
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
import com.yet.home.ui.navigation.NavDestination
import com.yet.home.utils.formatCurrencyRubles
import com.yet.home.viewmodel.ConstructionCompanyDetailsViewModel
import homepasss.composeapp.generated.resources.Res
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
import homepasss.composeapp.generated.resources.invest_flow_card_type_mastercard
import homepasss.composeapp.generated.resources.invest_flow_card_type_visa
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
import homepasss.composeapp.generated.resources.invest_flow_review_subtitle
import homepasss.composeapp.generated.resources.invest_flow_review_title
import homepasss.composeapp.generated.resources.invest_flow_security_message
import homepasss.composeapp.generated.resources.invest_flow_total_to_pay
import kotlinx.coroutines.launch
import kotlin.time.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.number
import kotlinx.datetime.todayIn
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompanyInvestmentFlowScreen(
    companyId: String,
    navController: NavController,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ConstructionCompanyDetailsViewModel = koinViewModel()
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
    
    val company by viewModel.company.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // Load company details on first composition
    LaunchedEffect(companyId) {
        viewModel.loadCompanyDetails(companyId)
    }

    // Calculate derived values
    val minInvestment = company?.minInvestmentAmount ?: 0.0
    val maxInvestment = company?.let { 
        (it.totalInvestmentAmount - it.currentInvestmentAmount).coerceAtLeast(minInvestment)
    } ?: minInvestment
    val expectedReturn = company?.expectedReturn ?: 0.0

    // Investment amount state (slider value)
    var investmentAmount by remember { mutableStateOf<Double?>(null) }
    
    // Update investmentAmount when min/max values are available
    LaunchedEffect(minInvestment, maxInvestment, isLoading) {
        if (!isLoading && investmentAmount == null && minInvestment > 0) {
            investmentAmount = minInvestment
        } else if (!isLoading && investmentAmount != null) {
            val currentValue = investmentAmount!!
            if (currentValue < minInvestment || currentValue > maxInvestment) {
                investmentAmount = currentValue.coerceIn(minInvestment, maxInvestment)
            }
        }
    }
    
    val currentInvestmentAmount = investmentAmount ?: minInvestment
    val isValidAmount = currentInvestmentAmount >= minInvestment && currentInvestmentAmount <= maxInvestment

    // Calculate income
    val estimatedIncomePerYear = (currentInvestmentAmount * expectedReturn) / 100
    val estimatedIncomePerMonth = estimatedIncomePerYear / 12

    val companyName = company?.name ?: ""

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
                                // Page 1: Investment Amount Selection
                                CompanyInvestmentAmountPage(
                                    investmentAmount = currentInvestmentAmount,
                                    onInvestmentAmountChange = { newAmount ->
                                        investmentAmount = newAmount.coerceIn(minInvestment, maxInvestment)
                                    },
                                    minInvestment = minInvestment,
                                    maxInvestment = maxInvestment,
                                    incomePerYear = estimatedIncomePerYear,
                                    incomePerMonth = estimatedIncomePerMonth,
                                    company = company,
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
                                CompanyInvestmentReviewPage(
                                    investmentAmount = currentInvestmentAmount,
                                    companyName = companyName,
                                    onNext = {
                                        coroutineScope.launch {
                                            pagerState.animateScrollToPage(2)
                                        }
                                    }
                                )
                            }

                            2 -> {
                                // Page 3: Payment
                                CompanyPaymentPage(
                                    investmentAmount = currentInvestmentAmount,
                                    companyName = companyName,
                                    onConfirm = {
                                        // Navigate to success screen
                                        navController.navigate(
                                            NavDestination.InvestmentSuccess(
                                                listingId = companyId,
                                                sharePercentage = ((currentInvestmentAmount / (company?.totalInvestmentAmount ?: 1.0)) * 100).toFloat(),
                                                investmentAmount = currentInvestmentAmount,
                                                propertyTitle = companyName
                                            )
                                        ) {
                                            popUpTo(NavDestination.Investments) {
                                                inclusive = false
                                            }
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Page 1: Investment Amount Selection
@Composable
private fun CompanyInvestmentAmountPage(
    investmentAmount: Double,
    onInvestmentAmountChange: (Double) -> Unit,
    minInvestment: Double,
    maxInvestment: Double,
    incomePerYear: Double,
    incomePerMonth: Double,
    company: com.yet.domain.model.ConstructionCompany?,
    isValidAmount: Boolean,
    onNext: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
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

        // Company Info Card
        item {
            if (company != null) {
                CompanyInfoCard(company = company)
            }
        }

        // Investment Amount Slider Card
        item {
            CompanyInvestmentAmountCard(
                investmentAmount = investmentAmount,
                onInvestmentAmountChange = onInvestmentAmountChange,
                minInvestment = minInvestment,
                maxInvestment = maxInvestment,
                incomePerYear = incomePerYear,
                incomePerMonth = incomePerMonth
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

@Composable
private fun CompanyInfoCard(company: com.yet.domain.model.ConstructionCompany) {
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
                text = stringResource(Res.string.invest_flow_object),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = company.name,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CompanyInvestmentAmountCard(
    investmentAmount: Double,
    onInvestmentAmountChange: (Double) -> Unit,
    minInvestment: Double,
    maxInvestment: Double,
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
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Investment Amount Display
            Column {
                Text(
                    text = stringResource(Res.string.invest_flow_investment_amount),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = formatCurrencyRubles(investmentAmount),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            // Slider
            val sliderValue = ((investmentAmount - minInvestment) / (maxInvestment - minInvestment).coerceAtLeast(1.0)).toFloat().coerceIn(0f, 1f)
            Slider(
                value = sliderValue,
                onValueChange = { newValue ->
                    val newAmount = minInvestment + (newValue * (maxInvestment - minInvestment))
                    onInvestmentAmountChange(newAmount)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = SliderDefaults.colors(
                    thumbColor = MaterialTheme.colorScheme.primary,
                    activeTrackColor = MaterialTheme.colorScheme.primary
                )
            )

            // Min/Max labels
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = formatCurrencyRubles(minInvestment),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = formatCurrencyRubles(maxInvestment),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Income Info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = stringResource(Res.string.invest_flow_income_per_year),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = formatCurrencyRubles(incomePerYear),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
                Column {
                    Text(
                        text = stringResource(Res.string.invest_flow_income_per_month),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = formatCurrencyRubles(incomePerMonth),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
        }
    }
}

// Page 2: Investment Review
@Composable
private fun CompanyInvestmentReviewPage(
    investmentAmount: Double,
    companyName: String,
    onNext: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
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
            CompanyInvestmentDetailsCard(
                investmentAmount = investmentAmount,
                companyName = companyName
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

@Composable
private fun CompanyInvestmentDetailsCard(
    investmentAmount: Double,
    companyName: String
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
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(Res.string.invest_flow_investment_details),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            ReviewDetailRow(
                label = stringResource(Res.string.invest_flow_object),
                value = companyName
            )
            ReviewDetailRow(
                label = stringResource(Res.string.invest_flow_amount),
                value = formatCurrencyRubles(investmentAmount)
            )
        }
    }
}

@Composable
private fun ReviewDetailRow(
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
            style = MaterialTheme.typography.bodyLarge,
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

// Page 3: Payment
@Composable
private fun CompanyPaymentPage(
    investmentAmount: Double,
    companyName: String,
    onConfirm: () -> Unit
) {
    var selectedPaymentMethod by remember { mutableStateOf<PaymentMethod?>(null) }
    var showCardForm by remember { mutableStateOf(false) }
    
    var cardNumber by remember { mutableStateOf("") }
    var cardExpiry by remember { mutableStateOf("") }
    var cardCvv by remember { mutableStateOf("") }
    var cardHolderName by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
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
                onClick = {
                    selectedPaymentMethod = PaymentMethod.APPLE_PAY
                    showCardForm = false
                }
            )
        }

        item {
            PaymentMethodCard(
                title = stringResource(Res.string.invest_flow_payment_bank_card),
                icon = Icons.Default.CreditCard,
                iconTint = Color(0xFFFFD700),
                isSelected = selectedPaymentMethod == PaymentMethod.BANK_CARD,
                onClick = {
                    selectedPaymentMethod = PaymentMethod.BANK_CARD
                    showCardForm = true
                }
            )
        }

        item {
            PaymentMethodCard(
                title = stringResource(Res.string.invest_flow_payment_bank_transfer),
                icon = Icons.Default.Store,
                iconTint = Color(0xFFFFD700),
                isSelected = selectedPaymentMethod == PaymentMethod.BANK_TRANSFER,
                onClick = {
                    selectedPaymentMethod = PaymentMethod.BANK_TRANSFER
                    showCardForm = false
                }
            )
        }

        // Card Form (if Bank Card is selected)
        if (showCardForm && selectedPaymentMethod == PaymentMethod.BANK_CARD) {
            item {
                CardForm(
                    cardNumber = cardNumber,
                    onCardNumberChange = { cardNumber = formatCardNumber(it) },
                    cardExpiry = cardExpiry,
                    onCardExpiryChange = { cardExpiry = formatExpiry(it) },
                    cardCvv = cardCvv,
                    onCardCvvChange = { cardCvv = formatCvv(it) },
                    cardHolderName = cardHolderName,
                    onCardHolderNameChange = { cardHolderName = it.uppercase() }
                )
            }
        }

        // Security Message
        item {
            SecurityMessageCard()
        }

        // Total Amount
        item {
            TotalAmountCard(investmentAmount = investmentAmount)
        }

        // Confirm Payment Button
        item {
            val isFormValid = if (selectedPaymentMethod == PaymentMethod.BANK_CARD) {
                isValidCardNumber(cardNumber) &&
                isValidExpiry(cardExpiry) &&
                isValidCvv(cardCvv) &&
                cardHolderName.isNotBlank()
            } else {
                selectedPaymentMethod != null
            }

            Button(
                onClick = onConfirm,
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

@Composable
private fun TotalAmountCard(investmentAmount: Double) {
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
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(Res.string.invest_flow_total_to_pay),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = formatCurrencyRubles(investmentAmount),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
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
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = stringResource(Res.string.invest_flow_security_message),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


// Copy validation and formatting functions from InvestmentFlowScreen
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
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
            } else {
                Color.White.copy(alpha = 0.12f)
            }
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

// Import CardForm and validation functions from InvestmentFlowScreen
// For now, I'll add simplified versions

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
    val cardType = detectCardType(cardNumber)
    val isCardNumberValid = isValidCardNumber(cardNumber)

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

// Validation and formatting functions (copy from InvestmentFlowScreen)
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

private fun isValidCardNumber(cardNumber: String): Boolean {
    val digitsOnly = cardNumber.replace(" ", "")
    return digitsOnly.matches(Regex("^4\\d{12}(\\d{3})?$")) || // Visa
           digitsOnly.matches(Regex("^5[1-5]\\d{14}$")) // MasterCard
}

private fun formatCardNumber(input: String): String {
    val digitsOnly = input.filter { it.isDigit() }
    return digitsOnly.chunked(4).joinToString(" ").take(19)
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

private fun formatExpiry(input: String): String {
    val digitsOnly = input.filter { it.isDigit() }
    return when {
        digitsOnly.length <= 2 -> digitsOnly
        else -> "${digitsOnly.take(2)}/${digitsOnly.drop(2).take(2)}"
    }
}

private fun isValidCvv(cvv: String): Boolean {
    return cvv.length == 3 && cvv.all { it.isDigit() }
}

private fun formatCvv(input: String): String {
    return input.filter { it.isDigit() }.take(3)
}

