package com.munaz.aiprotectta.domain

import java.nio.ByteBuffer

data class DataBufferModel(
  val buffer: ByteBuffer,
  val decryptiontime: Double,
  val bufferTrue : Boolean,
)