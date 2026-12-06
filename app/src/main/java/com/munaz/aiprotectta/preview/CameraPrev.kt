package com.munaz.aiprotectta.preview

import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner

@Composable
fun CameraPrev(modifier: Modifier = Modifier,
               controller: LifecycleCameraController,
               ) {
  val lifecycleOwner = LocalLifecycleOwner.current
  AndroidView(factory = {
    PreviewView(it).apply {
      this.controller = controller
      controller.bindToLifecycle(lifecycleOwner)
    }
  },
    modifier = modifier
  )
}