package com.midasapps.midasdesign.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

@Composable
fun Tooltip(modifier: Modifier = Modifier) {
    // Plain Box — no Surface, which avoids the graphics layer that interferes with Haze capture
    Box(modifier = modifier) {
        IconButton(
            onClick = {},
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color.Transparent
            )
        ) {
            Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = "Profile",
            )
        }
    }

  //  Box(modifier = modifier.size(50.dp))
}

@Composable
fun TooltipDemo() {
    val hazeState = rememberHazeState()

    Box(
        modifier = Modifier.size(width = 200.dp, height = 100.dp),
        contentAlignment = Alignment.Center
    ) {
        // Canvas composable is a dedicated drawing node — hazeSource captures it reliably
        Canvas(
            modifier = Modifier
                .matchParentSize()
                .hazeSource(state = hazeState)
        ) {
            // 3-colour horizontal gradient
            drawRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF7B2FF7),
                        Color(0xFF2BBBAD),
                        Color(0xFFFF6D00)
                    )
                )
            )
            // Dark vertical lines, 4dp wide, 16dp gap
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
        }

        // Explicit white tint so the frosted glass reads clearly in light AND dark theme
        Tooltip(
            modifier = Modifier.clip(shape = CircleShape).hazeEffect(state = hazeState) {
                blurRadius = 4.dp
                //backgroundColor = Color.White.copy(alpha = 0.2f)
            }
        )
    }
}

@Preview
@Composable
fun TooltipPreview() {
    TooltipDemo()
}
