package com.munaz.aiprotectta.preview

import android.content.Context
import android.os.SystemClock
import android.util.Log
import androidx.lifecycle.ViewModel
import com.munaz.aiprotectta.domain.DataBufferModel
import com.munaz.aiprotectta.domain.ModelState
import com.munaz.aiprotectta.utils.CryptoManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withContext
import java.nio.ByteBuffer
import java.nio.ByteOrder

class ViewModelDec(val context: Context) : ViewModel() {
  private val cryptoManager = CryptoManager.getInstance()
  private val _modelState = MutableStateFlow<ModelState>(ModelState.Idle)
  val modelState: StateFlow<ModelState> = _modelState

  suspend fun processModel(
    assetFileName: String,
    key: String,
//    salt: ByteArray
  ) {
    val decryptionStartTime = SystemClock.elapsedRealtimeNanos()
    val key1 = ""
    try {
      // Update state to decrypting
      _modelState.value =ModelState.Decrypting

      // Perform decryption on IO dispatcher
      val decryptionResult = withContext(Dispatchers.IO) {
        cryptoManager.decryptTfliteModel(context, assetFileName, key1)
      }

      val decryptionEndTime = SystemClock.elapsedRealtimeNanos()

      val directBuffer = decryptionResult?.let {
        ByteBuffer.allocateDirect(it.size)
          .order(ByteOrder.nativeOrder())
      }

      if (directBuffer != null) {
        directBuffer.put(decryptionResult)
      }

      if (directBuffer != null) {
        directBuffer.rewind()
      }
      val compModel = DataBufferModel(
        buffer = directBuffer!!,
        decryptiontime = (decryptionEndTime - decryptionStartTime)/1_000_000_000.0,
        bufferTrue = true
      )

      // Update state with success
      _modelState.value = ModelState.Success(compModel)
    } catch (e: Exception) {
      _modelState.value = ModelState.Error(e)
    }
  }
}

