package com.munaz.aiprotectta.domain

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import java.io.IOException

interface ImgClassifier {

  fun classify(bitmap: Bitmap, rotation: Int): List<Classification>

//  fun loadLabelsFromFile(context: Context, filename: String): List<String> {
//    return try {
//      context.assets.open(filename).bufferedReader().useLines { lines ->
//        lines.toList()
//      }
//    } catch (e: IOException) {
//      Log.e("ImgClassifier", "Failed to load labels from file: $filename", e)
//      emptyList() // Return empty list if file not found or error occurs
//    }
//  }
}