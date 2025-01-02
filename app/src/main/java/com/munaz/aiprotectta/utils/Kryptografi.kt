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

fun main() {
  // String hex dari Python
  val hexString = "c95accb109749284606434a04ddb07695c858ca2c205e399f5f942d8eaebd8fe"

  // Metode 1: Konversi hex string ke ByteArray
  val byteArray1 = hexString.chunked(2)
    .map { it.toInt(16).toByte() }
    .toByteArray()

  val HARD_CODED_KEY = byteArrayOf(
    0xc9.toByte(), 0x5a.toByte(), 0xcc.toByte(), 0xb1.toByte(),
    0x09.toByte(), 0x74.toByte(), 0x92.toByte(), 0x84.toByte(),
    0x60.toByte(), 0x64.toByte(), 0x34.toByte(), 0xa0.toByte(),
    0x4d.toByte(), 0xdb.toByte(), 0x07.toByte(), 0x69.toByte(),
    0x5c.toByte(), 0x85.toByte(), 0x8c.toByte(), 0xa2.toByte(),
    0xc2.toByte(), 0x05.toByte(), 0xe3.toByte(), 0x99.toByte(),
    0xf5.toByte(), 0xf9.toByte(), 0x42.toByte(), 0xd8.toByte(),
    0xea.toByte(), 0xeb.toByte(), 0xd8.toByte(), 0xfe.toByte()
  )
  // Contoh konversi balik
  println("Hex to String: ${String(byteArray1)}")
  println("Hex to String: ${String(HARD_CODED_KEY)}")
  println("Hex representation: ${byteArray1.joinToString("") { "%02x".format(it) }}")
}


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


