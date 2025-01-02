package com.munaz.aiprotectta.data

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import android.view.Surface
import com.munaz.aiprotectta.domain.Classification
import com.munaz.aiprotectta.domain.ImgClassifier
import org.tensorflow.lite.support.image.ImageProcessor
import org.tensorflow.lite.support.image.TensorImage
import org.tensorflow.lite.task.core.BaseOptions
import org.tensorflow.lite.task.core.vision.ImageProcessingOptions
import org.tensorflow.lite.task.vision.classifier.ImageClassifier
import java.nio.ByteBuffer


class TfliteImgClassification(
  private val context: Context,
//  private val modelPath: String,
  private val buffermodel: ByteBuffer,
  private val threshold: Float = 0.5f,
  ):ImgClassifier {
  private var classifier: ImageClassifier? = null

  private fun setupClassifier() {
    val baseOptions= BaseOptions.builder()
      .setNumThreads(2)
      .build()

    val options = ImageClassifier.ImageClassifierOptions.builder()
      .setBaseOptions(baseOptions)
      .setMaxResults(3)
      .setScoreThreshold(threshold)
      .build()

    try {
//      classifier = ImageClassifier.createFromFileAndOptions(context, modelPath, options)
      classifier = ImageClassifier.createFromBufferAndOptions( buffermodel, options)
    } catch (e: IllegalStateException){
      e.printStackTrace()
    }
  }

 override fun classify(bitmap: Bitmap, rotation: Int): List<Classification> {
    if (classifier== null){
      setupClassifier()
    }

    val imageProcessor = ImageProcessor.Builder().build()
    val tensorImage = imageProcessor.process(TensorImage.fromBitmap(bitmap))

    val imageProcessingOptions = ImageProcessingOptions.builder()
      .setOrientation(getOrientationFromRotation(rotation))
      .build()
   Log.d("bytetobuff", "decrypt: ${rotation}")
//   val labels = loadLabelsFromFile(context, "labels.txt")

    val results = classifier?.classify(tensorImage, imageProcessingOptions)

    return results?.flatMap { classications ->
      classications.categories.map { category ->
        Log.d("classs", "classify: ${category.label}")
        Classification(
          label = category.label,
          confidence = category.score
        )
      }
    }?.distinctBy { it.label } ?: emptyList()


//   return results.categories.map { category ->
//     Classification(label = category.displayName, confidence = category.score)
//   }.distinctBy { it.label }

//   return results?.flatMap { classifications -> // Iterate throughthe results list
//     classifications.categories.mapIndexed { index, category -> // Access categories for each Classifications object
//       val label = labels.getOrNull(index) ?: category.displayName
//       Log.d("Classification", "Label: $index, Confidence: ${category.score}")
//       Classification(label = label, confidence = category.score)
//     }
//   }?.distinctBy { it.label } ?: emptyList()

  }

  private fun getOrientationFromRotation(rotation: Int): ImageProcessingOptions.Orientation? {
    return when(rotation) {
      Surface.ROTATION_270 -> ImageProcessingOptions.Orientation.BOTTOM_RIGHT
      Surface.ROTATION_90 -> ImageProcessingOptions.Orientation.TOP_LEFT
      Surface.ROTATION_180 -> ImageProcessingOptions.Orientation.RIGHT_BOTTOM
      else -> ImageProcessingOptions.Orientation.RIGHT_TOP
    }
  }
}