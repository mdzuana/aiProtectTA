package com.munaz.aiprotectta.preview

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope

fun DrawScope.drawOverlayWithHole(screenWidth: Float, screenHeight: Float, boxWidth: Float, boxHeight: Float) {
  val overlayColor = Color(0f, 0f, 0f, 0.7f) // Transparent black with alpha 70%

  // Draw top part of the overlay
  drawRect(
    color = overlayColor,
    size = androidx.compose.ui.geometry.Size(screenWidth, (screenHeight - boxHeight) / 2)
  )

  // Draw bottom part of the overlay
  drawRect(
    color = overlayColor,
    topLeft = androidx.compose.ui.geometry.Offset(0f, (screenHeight + boxHeight) / 2),
    size = androidx.compose.ui.geometry.Size(screenWidth, (screenHeight - boxHeight) / 2)
  )

  // Draw left part of the overlay
  drawRect(
    color = overlayColor,
    size = androidx.compose.ui.geometry.Size((screenWidth - boxWidth) / 2, boxHeight),
    topLeft = androidx.compose.ui.geometry.Offset(0f, (screenHeight - boxHeight) / 2)
  )

  // Draw right part of the overlay
  drawRect(
    color = overlayColor,
    size = androidx.compose.ui.geometry.Size((screenWidth - boxWidth) / 2, boxHeight),
    topLeft = androidx.compose.ui.geometry.Offset((screenWidth + boxWidth) / 2, (screenHeight - boxHeight) / 2)
  )
}