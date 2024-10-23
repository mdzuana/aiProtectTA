package com.munaz.aiprotectta.domain

import org.tensorflow.lite.task.vision.classifier.Classifications

data class Classification(
  val label: String,
  val confidence: Float,
  )