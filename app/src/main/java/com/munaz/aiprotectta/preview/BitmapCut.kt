package com.munaz.aiprotectta.preview

import android.graphics.Bitmap

fun Bitmap.centerCrop(
  sourceWidth:Int,
  sourceHeight:Int,
): Bitmap {
  val  xStart = (width - sourceWidth) / 2
  val yStart = (height - sourceHeight) / 2

  if(xStart < 0 || yStart < 0 || sourceWidth > width || sourceHeight > height) {
    throw IllegalArgumentException("Invalid arguments for center cropping")
  }

  return Bitmap.createBitmap(this, xStart, yStart, sourceWidth, sourceHeight)
}