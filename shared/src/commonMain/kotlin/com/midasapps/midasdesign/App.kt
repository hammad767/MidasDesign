package com.midasapps.midasdesign

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.midasapps.midasdesign.catalog.ComponentsTab
import com.midasapps.midasdesign.catalog.TokensTab
import com.midasapps.midasdesign.catalog.screens.TooltipScreen
import com.midasapps.midasdesign.theme.MidasTheme

sealed class AppScreen {
    object Catalog : AppScreen()
    object TooltipDetail : AppScreen()
}

private enum class CatalogTab(val label: String) {
    Components("Components"),
    Tokens("Tokens")
}

@Composable
@Preview
fun App() {
    MidasTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            var currentScreen by remember { mutableStateOf<AppScreen>(AppScreen.Catalog) }

            when (currentScreen) {
                AppScreen.Catalog -> CatalogShell(
                    onNavigateTo = { currentScreen = it }
                )
                AppScreen.TooltipDetail -> TooltipScreen(
                    onBack = { currentScreen = AppScreen.Catalog }
                )
            }
        }
    }
}

@Composable
private fun CatalogShell(onNavigateTo: (AppScreen) -> Unit) {
    var selectedTab by remember { mutableStateOf(CatalogTab.Components) }

    Scaffold(
        topBar = {
            // statusBarsPadding() pushes the TabRow below the status bar / camera cutout
            // on both Android (edge-to-edge) and iOS (safe area)
            Column(modifier = Modifier.statusBarsPadding()) {
                TabRow(selectedTabIndex = selectedTab.ordinal) {
                    CatalogTab.entries.forEach { tab ->
                        Tab(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            text = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        when (selectedTab) {
            CatalogTab.Components -> ComponentsTab(
                modifier = Modifier.padding(innerPadding),
                onNavigateTo = onNavigateTo
            )
            CatalogTab.Tokens -> TokensTab(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
