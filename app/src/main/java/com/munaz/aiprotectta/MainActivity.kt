package com.munaz.aiprotectta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.munaz.aiprotectta.navigasi.Nav
import com.munaz.aiprotectta.ui.halaman.About
import com.munaz.aiprotectta.ui.halaman.Home
import com.munaz.aiprotectta.ui.theme.AiProtectTATheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AiProtectTATheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Navigate()
                }
            }
        }
    }

    @Composable
    fun Navigate (
        navCont: NavHostController= rememberNavController()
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