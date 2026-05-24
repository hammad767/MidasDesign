package com.midasapps.midasdesign.catalog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.midasapps.midasdesign.AppScreen

@Composable
fun ComponentsTab(
    modifier: Modifier = Modifier,
    onNavigateTo: (AppScreen) -> Unit
) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        item {
            ComponentListItem(
                name = "Tooltip",
                description = "iOS-style frosted glass icon button",
                onClick = { onNavigateTo(AppScreen.TooltipDetail) }
            )
            HorizontalDivider()
        }
        // Future components added as new items here
    }
}

@Composable
private fun ComponentListItem(
    name: String,
    description: String,
    onClick: () -> Unit
) {
    ListItem(
        headlineContent = { Text(name) },
        supportingContent = { Text(description) },
        trailingContent = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null
            )
        },
        modifier = Modifier.clickable(onClick = onClick)
    )
}
