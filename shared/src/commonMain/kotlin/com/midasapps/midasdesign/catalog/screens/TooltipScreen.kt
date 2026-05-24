package com.midasapps.midasdesign.catalog.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.midasapps.midasdesign.components.Tooltip
import com.midasapps.midasdesign.tokens.MidasPink40
import com.midasapps.midasdesign.tokens.MidasPurple40
import com.midasapps.midasdesign.tokens.MidasPurpleGrey40
import com.midasapps.midasdesign.tokens.MidasSpacing
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TooltipScreen(onBack: () -> Unit) {
    val hazeState = rememberHazeState()

    Scaffold(
        // Transparent top bar so the gradient shows through behind it
        topBar = {
            TopAppBar(
                title = { Text("Tooltip", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {

            // Full-screen gradient + lines — this is the haze source the calling app owns
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .hazeSource(state = hazeState)
            ) {
                // 3-colour diagonal gradient across the full screen
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(MidasPurple40, MidasPurpleGrey40, MidasPink40),
                        start = Offset(0f, 0f),
                        end = Offset(size.width, size.height)
                    )
                )
                // Dark vertical lines
                val lineWidth = 4.dp.toPx()
                val gap = 24.dp.toPx()
                var x = 0f
                while (x < size.width) {
                    drawRect(
                        color = Color(0x55000000),
                        topLeft = Offset(x, 0f),
                        size = Size(lineWidth, size.height)
                    )
                    x += lineWidth + gap
                }
            }

            // Content on top of the gradient
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(MidasSpacing.xl),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // ── Variant 1: with blur ──────────────────────────────────────
                Text(
                    text = "With blur",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White
                )
                Spacer(Modifier.height(MidasSpacing.sm))
                Tooltip(hazeState = hazeState)

                Spacer(Modifier.height(MidasSpacing.xxl))

                // ── Variant 2: without blur ───────────────────────────────────
                Text(
                    text = "Without blur",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White
                )
                Spacer(Modifier.height(MidasSpacing.sm))
                Tooltip(hazeState = null)
            }
        }
    }
}
