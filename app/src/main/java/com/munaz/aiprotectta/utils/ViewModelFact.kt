package com.munaz.aiprotectta.utils

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.munaz.aiprotectta.preview.ViewModelDec

class ViewModelFact (private val contex:Context): ViewModelProvider.Factory {
  override fun <T : ViewModel> create(modelClass: Class<T>): T {
    if (modelClass.isAssignableFrom(ViewModelDec::class.java)) {
      return ViewModelDec(contex.applicationContext) as T
    }
    throw IllegalArgumentException("Unknown ViewModel class")
  }
}