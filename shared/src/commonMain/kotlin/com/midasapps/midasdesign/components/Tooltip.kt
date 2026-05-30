package com.midasapps.midasdesign.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.midasapps.midasdesign.tokens.MidasPink40
import com.midasapps.midasdesign.tokens.MidasPurple40
import com.midasapps.midasdesign.tokens.MidasPurpleGrey40
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import org.jetbrains.compose.ui.tooling.preview.Preview

/**
 * @param hazeState When provided, the button background is blurred using the caller's
 *                  haze source. When null, the button renders without any blur.
 *                  Callers must apply [Modifier.hazeSource] to their own background
 *                  and pass the same [HazeState] here.
 */
@Composable
fun Tooltip(
    modifier: Modifier = Modifier,
    hazeState: HazeState? = null
) {
    val resolvedModifier = if (hazeState != null) {
        modifier
            .border(width = 1.dp, color = Color.White.copy(alpha = 0.6f), shape = CircleShape)
            .clip(CircleShape)
            .hazeEffect(state = hazeState) {
                blurRadius = 6.dp
            }
    } else {
        modifier
            .border(width = 1.dp, color = Color.White.copy(alpha = 0.6f), shape = CircleShape)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.5f))
    }

    Box(modifier = resolvedModifier) {
        IconButton(
            onClick = {},
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color.Transparent
            )
        ) {
            Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = "Profile"
            )
        }
    }
}

// ── Preview helper ────────────────────────────────────────────────────────────

@Composable
fun TooltipDemo() {
    val hazeState = rememberHazeState()

    Box(
        modifier = Modifier.size(width = 200.dp, height = 100.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .matchParentSize()
                .hazeSource(state = hazeState)
        ) {
            drawRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(MidasPurple40, MidasPurpleGrey40, MidasPink40)
                )
            )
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
        Tooltip(hazeState = hazeState)
    }
}

@Preview
@Composable
fun TooltipPreview() {
    TooltipDemo()
}
