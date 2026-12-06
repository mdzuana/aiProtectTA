package com.munaz.aiprotectta.domain

sealed class ModelState {
  object Idle : ModelState()
  object Decrypting : ModelState()
  data class Success(val decryptionResult: DataBufferModel) : ModelState()
  data class Error(val exception: Exception) : ModelState()
}