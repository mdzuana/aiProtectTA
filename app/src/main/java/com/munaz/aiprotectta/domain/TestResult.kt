package com.munaz.aiprotectta.domain

data class TestResult(
  val isSuccess: Boolean,
  val errorMessage: String? = null
)