package com.munaz.aiprotectta.preview

import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.munaz.aiprotectta.data.TfliteImgClassification
import com.munaz.aiprotectta.domain.Classification
import com.munaz.aiprotectta.domain.ImgClassifier

class ImgAnalyzer(
  private val classifier: ImgClassifier,
  private val onResults: (List<Classification>) -> Unit
): ImageAnalysis.Analyzer {
    private var frameSkipCounter = 0

    override fun analyze(image: ImageProxy) {
      if (frameSkipCounter >= 30) {
        frameSkipCounter = 0

        val rotationDegrees = image.imageInfo.rotationDegrees
        val bitmap = image
          .toBitmap()
          .centerCrop(224 , 224 )

        val results = classifier.classify(bitmap, rotationDegrees)
        onResults(results)
      }

      frameSkipCounter++

      image.close()
    }
}