package com.yet.home.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import homepasss.composeapp.generated.resources.Res
import homepasss.composeapp.generated.resources.nav_home
import homepasss.composeapp.generated.resources.nav_investments
import homepasss.composeapp.generated.resources.nav_profile
import homepasss.composeapp.generated.resources.nav_search
import org.jetbrains.compose.resources.stringResource
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.yet.home.viewmodel.BottomNavTab

fun NavigationSuiteScope.bottomNavigationBarItem(
    selectedTab: BottomNavTab,
    onTabSelected: (BottomNavTab) -> Unit
){
    BottomNavTab.entries.forEach { tab ->
        item(
            icon = {
                Icon(
                    imageVector = tab.icon,
                    contentDescription = tab.title
                )
            },
            label = { Text(tab.title) },
            selected = selectedTab == tab,
            onClick = { onTabSelected(tab) }
        )
    }
}
private val BottomNavTab.icon: ImageVector
    get() = when (this) {
        BottomNavTab.HOME -> Icons.Default.Home
        BottomNavTab.SEARCH -> Icons.Default.Search
        BottomNavTab.INVESTMENTS -> Icons.Default.TrendingUp
        BottomNavTab.PROFILE -> Icons.Default.Person
    }

private val BottomNavTab.title: String
    @Composable
    get() = when (this) {
        BottomNavTab.HOME -> stringResource(Res.string.nav_home)
        BottomNavTab.SEARCH -> stringResource(Res.string.nav_search)
        BottomNavTab.INVESTMENTS -> stringResource(Res.string.nav_investments)
        BottomNavTab.PROFILE -> stringResource(Res.string.nav_profile)
    }
