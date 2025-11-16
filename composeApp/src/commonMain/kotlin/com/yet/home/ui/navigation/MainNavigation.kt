package com.yet.home.ui.navigation

import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.yet.home.ui.screens.AuthScreen
import com.yet.home.ui.screens.CompanyInvestmentFlowScreen
import com.yet.home.ui.screens.ConstructionCompanyDetailsBottomSheet
import com.yet.home.ui.screens.HomeScreen
import com.yet.home.ui.screens.InvestmentFlowScreen
import com.yet.home.ui.screens.InvestmentSuccessScreen
import com.yet.home.ui.screens.InvestmentsScreen
import com.yet.home.ui.screens.ProfileScreen
import com.yet.home.ui.screens.PropertyDetailsBottomSheet
import com.yet.home.ui.screens.SearchScreen
import com.yet.home.viewmodel.BottomNavTab
import com.yet.home.viewmodel.MainViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainNavigation() {
    val viewModel = koinViewModel<MainViewModel>()
    val selectedTab by viewModel.selectedTab.collectAsState()
    var showAuthScreen by remember { mutableStateOf(false) }
    val navController = rememberNavController()

    if (showAuthScreen) {
        AuthScreen(
            onAuthSuccess = {
                showAuthScreen = false
            }
        )
    } else {
        NavigationSuiteScaffold(
            navigationSuiteItems = {
                bottomNavigationBarItem(
                    selectedTab = selectedTab,
                    onTabSelected = { viewModel.selectTab(it) }
                )
            },
            content = {
                NavHost(
                    navController = navController,
                    startDestination = when (selectedTab) {
                        BottomNavTab.HOME -> NavDestination.Home
                        BottomNavTab.SEARCH -> NavDestination.Search
                        BottomNavTab.INVESTMENTS -> NavDestination.Investments
                        BottomNavTab.PROFILE -> NavDestination.Profile
                    },
                ) {
                    composable<NavDestination.Home> {
                        HomeScreen(navController = navController)
                    }
                    
                    composable<NavDestination.Search> {
                        SearchScreen(navController = navController)
                    }
                    
                    composable<NavDestination.Investments> {
                        InvestmentsScreen(navController = navController)
                    }
                    
                    composable<NavDestination.Profile> {
                        ProfileScreen(
                            onLogout = {
                                // Handle logout if needed
                            },
                            onNavigateToAuth = {
                                showAuthScreen = true
                            }
                        )
                    }
                    
                    // Property Details as bottom sheet
                    composable<NavDestination.PropertyDetails> { backStackEntry: NavBackStackEntry ->
                        val property = backStackEntry.toRoute<NavDestination.PropertyDetails>()

                        PropertyDetailsBottomSheet(
                            listingId = property.listingId,
                            navController = navController,
                            onClose = {
                                navController.popBackStack()
                            }
                        )
                    }
                    
                    // Investment Flow Screen (with 3 pages) as Bottom Sheet
                    composable<NavDestination.Invest> { backStackEntry: NavBackStackEntry ->
                        val invest = backStackEntry.toRoute<NavDestination.Invest>()
                        
                        InvestmentFlowScreen(
                            listingId = invest.listingId,
                            navController = navController,
                            onClose = {
                                navController.popBackStack()
                            }
                        )
                    }
                    
                    // Investment Success Screen
                    composable<NavDestination.InvestmentSuccess> { backStackEntry: NavBackStackEntry ->
                        val success = backStackEntry.toRoute<NavDestination.InvestmentSuccess>()
                        
                        InvestmentSuccessScreen(
                            listingId = success.listingId,
                            sharePercentage = success.sharePercentage,
                            investmentAmount = success.investmentAmount,
                            propertyTitle = success.propertyTitle,
                            navController = navController
                        )
                    }
                    
                    // Construction Company Details as bottom sheet
                    composable<NavDestination.ConstructionCompanyDetails> { backStackEntry: NavBackStackEntry ->
                        val company = backStackEntry.toRoute<NavDestination.ConstructionCompanyDetails>()
                        ConstructionCompanyDetailsBottomSheet(
                            companyId = company.companyId,
                            navController = navController,
                            onClose = {
                                navController.popBackStack()
                            }
                        )
                    }
                    
                    // Company Investment Flow Screen (with 3 pages) as Bottom Sheet
                    composable<NavDestination.InvestInCompany> { backStackEntry: NavBackStackEntry ->
                        val invest = backStackEntry.toRoute<NavDestination.InvestInCompany>()
                        
                        CompanyInvestmentFlowScreen(
                            companyId = invest.companyId,
                            navController = navController,
                            onClose = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        )
    }
}
