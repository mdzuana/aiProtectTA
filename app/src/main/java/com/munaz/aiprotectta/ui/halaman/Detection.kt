package com.munaz.aiprotectta.ui.halaman

import androidx.camera.view.LifecycleCameraController
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.findViewTreeLifecycleOwner
import androidx.navigation.NavController
import com.munaz.aiprotectta.domain.Classification
import com.munaz.aiprotectta.navigasi.Nav
import com.munaz.aiprotectta.preview.CameraPrev

@Composable
fun Detections(navController: NavController,classifications: List<Classification>,controller: LifecycleCameraController) {
  val stroke = Stroke(width = 3f,
    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
  )
  Box(modifier = Modifier.fillMaxSize()){
    CameraPrev(Modifier.fillMaxSize(),controller)
    Canvas(modifier = Modifier.fillMaxSize()) {
      drawOverlayWithHole(size.width, size.height, 224.dp.toPx(), 224.dp.toPx())
    }
    Canvas(
      Modifier
        .width(224.dp)
        .height(224.dp)
        .align(Alignment.Center)){
      drawRoundRect(color = Color(0xFFB0D18B), style = stroke)
    }
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.primaryContainer)
        .padding(16.dp)
    ) {
      Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
        contentDescription = "Back Icon",
        modifier = Modifier
          .height(24.dp)
          .clickable { navController.popBackStack() }
      )
      Spacer(modifier = Modifier.width(16.dp))
      classifications.forEach {
        Text(
          text = it.label,
          textAlign = TextAlign.Center,
          fontSize = 24.sp,
          color = MaterialTheme.colorScheme.onSecondaryContainer
        )
      }
    }
  }
}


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

