package com.midasapps.midasdesign

import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.midasapps.midasdesign.theme.MidasTheme
import com.midasapps.midasdesign.tokens.MidasShape
import com.midasapps.midasdesign.tokens.MidasSpacing

@Composable
@Preview
fun App() {
    MidasTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            ComponentCatalog()
        }
    }
}

@Composable
private fun ComponentCatalog() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(MidasSpacing.md),
        verticalArrangement = Arrangement.spacedBy(MidasSpacing.lg)
    ) {
        Text("MidasDesign System", style = MaterialTheme.typography.titleLarge)

        CatalogSection("Typography") {
            Text("titleLarge", style = MaterialTheme.typography.titleLarge)
            Text("titleMedium", style = MaterialTheme.typography.titleMedium)
            Text("titleSmall", style = MaterialTheme.typography.titleSmall)
            Text("bodyLarge", style = MaterialTheme.typography.bodyLarge)
            Text("bodyMedium", style = MaterialTheme.typography.bodyMedium)
            Text("bodySmall", style = MaterialTheme.typography.bodySmall)
            Text("labelLarge", style = MaterialTheme.typography.labelLarge)
            Text("labelSmall", style = MaterialTheme.typography.labelSmall)
        }

        CatalogSection("Color Tokens") {
            Row(horizontalArrangement = Arrangement.spacedBy(MidasSpacing.xs)) {
                ColorSwatch("primary", MaterialTheme.colorScheme.primary)
                ColorSwatch("secondary", MaterialTheme.colorScheme.secondary)
                ColorSwatch("tertiary", MaterialTheme.colorScheme.tertiary)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(MidasSpacing.xs)) {
                ColorSwatch("surface", MaterialTheme.colorScheme.surface)
                ColorSwatch("background", MaterialTheme.colorScheme.background)
                ColorSwatch("error", MaterialTheme.colorScheme.error)
            }
        }

        CatalogSection("Shape Tokens") {
            Row(horizontalArrangement = Arrangement.spacedBy(MidasSpacing.xs)) {
                Box(
                    modifier = Modifier
                        .size(MidasSpacing.xxxl)
                        .background(MaterialTheme.colorScheme.primaryContainer, MidasShape.xs)
                )
                Box(
                    modifier = Modifier
                        .size(MidasSpacing.xxxl)
                        .background(MaterialTheme.colorScheme.primaryContainer, MidasShape.md)
                )
                Box(
                    modifier = Modifier
                        .size(MidasSpacing.xxxl)
                        .background(MaterialTheme.colorScheme.primaryContainer, MidasShape.full)
                )
            }
        }

        CatalogSection("Buttons") {
            Button(onClick = {}) { Text("Filled") }
            FilledTonalButton(onClick = {}) { Text("Tonal") }
            OutlinedButton(onClick = {}) { Text("Outlined") }
            TextButton(onClick = {}) { Text("Text") }
        }

        CatalogSection("Card") {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(MidasSpacing.md)) {
                    Text("Card Title", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(MidasSpacing.xs))
                    Text(
                        "Card body text demonstrating the MidasDesign card component.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(Modifier.height(MidasSpacing.xl))
    }
}

@Composable
private fun CatalogSection(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(MidasSpacing.xs)) {
        Text(
            title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )
        content()
    }
}

@Composable
private fun ColorSwatch(name: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(MidasSpacing.xxxl)
                .background(color, MidasShape.sm)
        )
        Text(name, style = MaterialTheme.typography.labelSmall)
    }
}
