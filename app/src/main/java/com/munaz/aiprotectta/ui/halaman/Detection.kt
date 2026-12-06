package com.munaz.aiprotectta.ui.halaman

import android.content.ContentValues.TAG
import android.content.Context
import android.util.Log
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.findViewTreeLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.munaz.aiprotectta.data.TfliteImgClassification
import com.munaz.aiprotectta.domain.Classification
import com.munaz.aiprotectta.domain.DataBufferModel
import com.munaz.aiprotectta.domain.ModelState
import com.munaz.aiprotectta.navigasi.Nav
import com.munaz.aiprotectta.preview.CameraPrev
import com.munaz.aiprotectta.preview.ImgAnalyzer
import com.munaz.aiprotectta.preview.ViewModelDec
import com.munaz.aiprotectta.preview.drawOverlayWithHole
import com.munaz.aiprotectta.utils.CryptoManager
import com.munaz.aiprotectta.utils.DialogAlert
import com.munaz.aiprotectta.utils.ViewModelFact
import java.io.IOException
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.security.GeneralSecurityException
import kotlin.math.log

@Composable
fun Detections(
  navController: NavController,
  viewModell: ViewModelDec = viewModel(
    factory = ViewModelFact(LocalContext.current)
)) {
  val viewModel by viewModell.modelState.collectAsState()
  var decrPross by remember {
    mutableStateOf(true)
  }
  val contextt = LocalContext.current
  var textPross = remember {mutableStateOf("text")}
  val openAlertDialog = remember { mutableStateOf(false)}
  val textDesc =remember {
    mutableStateOf("Sedang dekripsi")
  }

  LaunchedEffect(decrPross) {
    if (decrPross) {
      viewModell.processModel(
        assetFileName = "3.tflite",
        key = ""
      )
      decrPross = false
    }
  }
  val stroke = Stroke(width = 3f,
    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
  )

  var controller =remember {
    LifecycleCameraController(contextt).apply {
      setEnabledUseCases(CameraController.IMAGE_ANALYSIS)
    }
  }
  var classifications by remember {
    mutableStateOf(emptyList<Classification>())
  }

//  val modd=decrypt(contextt)
//  if (modd != null) {
//    val analyzer = remember {
//      ImgAnalyzer(
//        classifier = TfliteImgClassification(
//          context = contextt,
//          buffermodel = modd,
//        ),
//        onResults = {
//          Log.d(TAG, it.toString())
//          classifications = it
//        }
//      )
//    }
//    controller = remember {
//      LifecycleCameraController(contextt).apply {
//        setEnabledUseCases(CameraController.IMAGE_ANALYSIS)
//        setImageAnalysisAnalyzer(
//          ContextCompat.getMainExecutor(contextt),
//          analyzer
//        )
//      }
//    }
//  }
  when{
    openAlertDialog.value -> {
      DialogAlert(
        onDismissRequest = {openAlertDialog.value=false},
        onConfirmation = { openAlertDialog.value=false},
        dialogTitle = "Dekripsi",
        dialogText = textDesc.value,
        icon = Icons.Default.Info)
    }
  }

  Box(modifier = Modifier.fillMaxSize()){
    CameraPrev(Modifier.fillMaxSize(),controller)
    Canvas(modifier = Modifier.fillMaxSize()) {
      drawOverlayWithHole(size.width, size.height, 224.dp.toPx(), 224.dp.toPx())
    }
    Canvas(
      Modifier
        .width(224.dp)
        .height(224.dp)
        .align(Alignment.Center)){
      drawRoundRect(color = Color(0xFFB0D18B), style = stroke)
    }
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.primaryContainer)
        .padding(16.dp)
    ) {
      Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
        contentDescription = "Back Icon",
        modifier = Modifier
          .height(24.dp)
          .clickable { navController.popBackStack() }
      )
      Spacer(modifier = Modifier.width(16.dp))

      when (viewModel) {
        is ModelState.Success -> {
          val analyzer = remember {
            ImgAnalyzer(
              classifier = TfliteImgClassification(
                context = contextt,
                buffermodel = (viewModel as ModelState.Success).decryptionResult.buffer,
              ),
              onResults = {
                Log.d("ttaa", it.toString())
                classifications = it
              }
            )
          }
          controller.setImageAnalysisAnalyzer(
                ContextCompat.getMainExecutor(contextt),
                analyzer
              )
          classifications.forEach {
            Text(
              text = it.label,
              textAlign = TextAlign.Center,
              fontSize = 24.sp,
              color = MaterialTheme.colorScheme.onSecondaryContainer
            )
          }
          textPross.value = "Sukses ..."
          textDesc.value = "Dekripsi Berhasil dalam waktu ${(viewModel as ModelState.Success).decryptionResult.decryptiontime} Detik"
        }
        ModelState.Decrypting -> {
          Text(
            text = "Decrypting ...",
            textAlign = TextAlign.Center,
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.onSecondaryContainer
          )
        }
        is ModelState.Error -> {
          Text(
            text = "Error",
            textAlign = TextAlign.Center,
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.onSecondaryContainer
          )
        }
        ModelState.Idle -> {
          Text(
            text = "On IDle",
            textAlign = TextAlign.Center,
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.onSecondaryContainer
          )
        }
      }
      Spacer(modifier = Modifier.weight(1f))
      Icon(
        imageVector = Icons.Filled.Info,
        contentDescription = "Back Icon",
        modifier = Modifier
          .height(24.dp)
          .clickable {openAlertDialog.value= true}
      )
    }
  }

}

//fun decrypt (byteArray: ByteArray):ByteBuffer{
//  val cryptoManager = CryptoManager.getInstance()
//  return try {
//    val decryptedModelBuffer = cryptoManager.decryptTfliteModel(
//      context = context,
//      assetFileName = "3.tflite",
//      passphrase = "664b2be78cb99a7b3e285f98de4bb0741706335f4ef3d6585a92477dd11d2bfc25889fa17792bfa990aa5109e7ca5f4bc938088e95c7d822d48d33c26c0ca5",
//      salt = "adf0111f".toByteArray()
//    )
//    val decryptedModelBuffer = ByteBuffer.wrap(byteArray)
//
//    // Create a direct ByteBuffer
////
//
//    val directBuffer = byteArray.let {
//      ByteBuffer.allocateDirect(it.size)
//        .order(ByteOrder.nativeOrder())
//    }
//
//      directBuffer.put(decryptedModelBuffer)
//
//      directBuffer.rewind()
//
//    directBuffer
//
//  } catch (e: GeneralSecurityException) {
//    throw GeneralSecurityException("Decryption failed", e)
//  } catch (e: IOException) {
//    throw IOException("Decryption failed", e)
//  }
//}
