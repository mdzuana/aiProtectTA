package com.munaz.aiprotectta

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.munaz.aiprotectta.utils.hasCameraPermission
import com.munaz.aiprotectta.data.TfliteImgClassification
import com.munaz.aiprotectta.domain.Classification
import com.munaz.aiprotectta.navigasi.Nav
import com.munaz.aiprotectta.preview.ImgAnalyzer
import com.munaz.aiprotectta.ui.halaman.About
import com.munaz.aiprotectta.ui.halaman.Detections
import com.munaz.aiprotectta.ui.halaman.Home
import com.munaz.aiprotectta.ui.theme.AiProtectTATheme

class MainActivity : ComponentActivity() {
    val TAG: String = "MyActivity"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        installSplashScreen()
        if(!hasCameraPermission()) {
            ActivityCompat.requestPermissions(
                this, arrayOf(android.Manifest.permission.CAMERA), 0
            )
        }
        setContent {
            AiProtectTATheme {
                var classifications by remember {
                    mutableStateOf(emptyList<Classification>())
                }
                val analyzer = remember {
                    ImgAnalyzer(
                        classifier = TfliteImgClassification(
                            context = applicationContext,
                            modelPath =  "1.tflite",
                        ),
                        onResults = {
                            Log.d(TAG, it.toString())
                            classifications = it
                        }
                    )
                }
                val controller = remember {
                    LifecycleCameraController(applicationContext).apply {
                        setEnabledUseCases(CameraController.IMAGE_ANALYSIS)
                        setImageAnalysisAnalyzer(
                            ContextCompat.getMainExecutor(applicationContext),
                            analyzer
                        )
                    }
                }
                Surface(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
                    Navigate(controller = controller, classifications= classifications)
                }
            }
        }
    }

    @Composable
    fun Navigate (
        navCont: NavHostController= rememberNavController(),
        controller : LifecycleCameraController,
        classifications: List<Classification>
    ){
        NavHost(
            navController = navCont,
            startDestination = Nav.Home.route
        ) {
            composable(route =Nav.Home.route) {
                Home(navController = navCont)
            }
            composable(route = Nav.About.route) {
                About(navController = navCont)
            }
            composable(route = Nav.Detections.route) {
                Detections(navController = navCont, classifications=classifications ,controller = controller)
            }
//            composable(
//                route = Screen.Detail.route,
//                arguments = listOf(navArgument("id") {
//                    type= NavType.StringType
//                })
//            ) {
//                val id = it.arguments?.getString("id") ?: ""
//                Detail(navController = navController,id=id)
//            }
        }
    }
}