package com.munaz.aiprotectta.utils

import android.content.Context
import com.munaz.aiprotectta.domain.TestResult
import java.nio.ByteBuffer
import java.nio.ByteOrder
import org.tensorflow.lite.Interpreter
import java.io.File
import java.io.FileInputStream
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel

//
fun isDecryptedSuccessfully(decryptedModel: ByteArray, expectedSize: Int): Boolean {
  return decryptedModel.size == expectedSize
}

fun testModel( context: Context, modelPath: String): TestResult {
  return try {
    val model = loadModelFromAssets(context,modelPath)
    val interpreter = Interpreter(model)

    // Verify the model by checking tensor details
    val inputTensor = interpreter.getInputTensor(0)
    val outputTensor = interpreter.getOutputTensor(0)

    // Verify tensor shapes are valid
    if (inputTensor.shape().isEmpty() || outputTensor.shape().isEmpty()) {
      return TestResult(
        isSuccess = false,
        errorMessage = "Invalid tensor shapes detected"
      )
    }

    // Clean up
    interpreter.close()

    TestResult(isSuccess = true)
  } catch (e: Exception) {
    TestResult(
      isSuccess = false,
      errorMessage = "Model validation failed: ${e.message}"
    )
  }
}

//fun verifyModelIntegrity( modelPath: String): Boolean {
//  return testModel( modelPath).isSuccess
//}

private fun loadModelFromAssets(context: Context, assetName: String): MappedByteBuffer {
  context.assets.openFd(assetName).use { fileDescriptor ->
    FileInputStream(fileDescriptor.fileDescriptor).use { inputStream ->
      val startOffset = fileDescriptor.startOffset
      val declaredLength = fileDescriptor.declaredLength
      return inputStream.channel.map(
        FileChannel.MapMode.READ_ONLY,
        startOffset,
        declaredLength
      )
    }
  }
}


