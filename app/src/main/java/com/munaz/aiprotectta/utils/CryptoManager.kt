package com.munaz.aiprotectta.utils

import android.content.ContentValues.TAG
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec
import java.io.IOException
import java.security.GeneralSecurityException
import android.content.Context
import android.util.Log
import android.widget.Toast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.nio.ByteBuffer

class CryptoManager private constructor() {
  companion object {
    // Encryption constants
    private const val KEY_ALGORITHM = "PBKDF2WithHmacSHA256"
    private const val CIPHER_ALGORITHM = "AES/GCM/NoPadding"
    private const val KEY_LENGTH = 256
    private const val ITERATION_COUNT = 1_000_000
    private const val AUTH_TAG_LENGTH = 128
    private const val NONCE_LENGTH = 16
    private const val TAG_LENGTH = 16

    @Volatile
    private var instance: CryptoManager? = null

    fun getInstance(): CryptoManager =
      instance ?: synchronized(this) {
        instance ?: CryptoManager().also { instance = it }
      }
  }

  // Store derived key to avoid repeated expensive derivation
  private var cachedKey: ByteArray? = null
//
//  @Throws(GeneralSecurityException::class)
//  private fun deriveKey(passphrase: String, salt: ByteArray): ByteArray {
//    return cachedKey ?: run {
//      require(passphrase.isNotBlank()) { "Passphrase cannot be blank" }
//      require(salt.isNotEmpty()) { "Salt cannot be empty" }
//
//      val factory = SecretKeyFactory.getInstance(KEY_ALGORITHM)
//      val spec = PBEKeySpec(
//        passphrase.toCharArray(),
//        salt,
//        ITERATION_COUNT,
//        KEY_LENGTH
//      )
//      try {
//        val secretKey = factory.generateSecret(spec)
//        secretKey.encoded.also { cachedKey = it }
//      } finally {
//        spec.clearPassword()
//      }
//    }
//  }

  @Throws(GeneralSecurityException::class, IOException::class)
  suspend fun decryptTfliteModel(
    context: Context,
    assetFileName: String,
    key1: String,
//    salt: ByteArra
  ): ByteArray? = withContext(Dispatchers.IO) {
    require(assetFileName.isNotBlank()) { "Asset file name cannot be blank" }
    val key2 = ""
    val hexKey = key1 + key2
//    val encryptionKey = deriveKey(passphrase, salt)
    val byteArray1 = hexKey.chunked(2)
      .map { it.toInt(16).toByte() }
      .toByteArray()
    try {
      val decryptedData = context.assets.open(assetFileName).use { inputStream ->
        decryptStream(inputStream, byteArray1)
      }

      return@withContext decryptedData
    } catch (e: IOException) {
      handleError(context, "Failed to read asset file: $assetFileName", e, true)
      null
    } catch (e: GeneralSecurityException) {
      handleError(context, "Decryption failed", e, true)
      null
    }catch (e: Exception) {
      handleError(context, "Unexpected error during decryption", e, true)
      null
    }
  }

  @Throws(GeneralSecurityException::class, IOException::class)
  private fun decryptStream(inputStream: InputStream, key: ByteArray): ByteArray {
    // Read nonce and tag
    val nonce = ByteArray(NONCE_LENGTH).also {
      require(inputStream.read(it) == NONCE_LENGTH) { "Invalid nonce length" }
    }

    val tag = ByteArray(TAG_LENGTH).also {
      require(inputStream.read(it) == TAG_LENGTH) { "Invalid tag length" }
    }

    val encryptedData = inputStream.readBytes()

    // Combine encrypted data and tag as required by GCM
    val ciphertext = encryptedData + tag

    val cipher = Cipher.getInstance(CIPHER_ALGORITHM)
    val keySpec = SecretKeySpec(key, "AES")
    val gcmSpec = GCMParameterSpec(AUTH_TAG_LENGTH, nonce)

    return try {
      cipher.init(Cipher.DECRYPT_MODE, keySpec, gcmSpec)
      cipher.doFinal(ciphertext)
    } catch (e: GeneralSecurityException) {
      throw GeneralSecurityException("Decryption failed: possibly tampered data", e)
    }
  }

  private fun handleError(context: Context, message: String, error: Exception, showErrors: Boolean) {
    // Log the error (this will appear in Logcat)
    Log.e(TAG, message, error)

    // Show error to user if enabled
    if (showErrors) {
      showErrorToUser(context, message)
    }
  }

  private fun showErrorToUser(context: Context, message: String) {
    Toast.makeText(context, message, Toast.LENGTH_LONG).show()
  }
}