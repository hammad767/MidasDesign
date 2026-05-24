package com.midasapps.midasdesign.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Tooltip(modifier: Modifier = Modifier) {
    Surface(modifier = modifier, color = Color.Transparent) {
        IconButton(onClick = {}) {
            Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = "Profile"
            )
        }
    }
}

@Preview
@Composable
fun TooltipPreview() {
    Box(
        modifier = Modifier
            .size(width = 200.dp, height = 100.dp)
            .drawBehind {
                // 3-color horizontal gradient
                drawRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF7B2FF7),
                            Color(0xFF2BBBAD),
                            Color(0xFFFF6D00)
                        )
                    )
                )
                // Dark vertical lines, 4dp wide, spaced 16dp apart
                val lineWidth = 4.dp.toPx()
                val gap = 16.dp.toPx()
                var x = 0f
                while (x < size.width) {
                    drawRect(
                        color = Color(0x99000000),
                        topLeft = Offset(x, 0f),
                        size = Size(lineWidth, size.height)
                    )
                    x += lineWidth + gap
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Tooltip()
    }
}
