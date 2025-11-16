package com.yet.home.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.yet.home.ui.navigation.NavDestination
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertyDetailsBottomSheet(
    listingId: String,
    navController: NavController,
    onClose: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
    )
    val coroutineScope = rememberCoroutineScope()

    // Track previous value to detect transition from Expanded to Hidden
    var previousValue by remember { mutableStateOf<SheetValue?>(null) }
    var isNavigatingToInvest by remember { mutableStateOf(false) }
    var investListingId by remember { mutableStateOf<String?>(null) }

    // Handle sheet dismissal - only call onClose when sheet transitions from Expanded to Hidden
    LaunchedEffect(sheetState.currentValue) {
        if (previousValue == SheetValue.Expanded && sheetState.currentValue == SheetValue.Hidden) {
            // Small delay to ensure the sheet animation completes
            delay(200)
            if (isNavigatingToInvest && investListingId != null) {
                // Navigate to invest screen after sheet is closed
                navController.navigate(NavDestination.Invest(listingId = investListingId!!))
                investListingId = null
                isNavigatingToInvest = false
            } else if (!isNavigatingToInvest) {
                onClose()
            }
        }
        previousValue = sheetState.currentValue
    }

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
                            contentDescription = "Закрыть",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    ) {
        PropertyDetailsScreen(
            listingId = listingId,
            sheetState = sheetState,
            onClose = {
                coroutineScope.launch {
                    sheetState.hide()
                }
            },
            onInvest = {
                // Set flag and store listingId for navigation after sheet closes
                isNavigatingToInvest = true
                investListingId = listingId
                // Hide the sheet - navigation will happen in LaunchedEffect after sheet closes
                coroutineScope.launch {
                    sheetState.hide()
                }
            },
            onFullPurchase = {
                coroutineScope.launch {
                    sheetState.hide()
                }
            }
        )
    }
}

