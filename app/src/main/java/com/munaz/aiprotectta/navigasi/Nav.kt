package com.munaz.aiprotectta.navigasi

sealed class Nav (val route: String) {
    data object Home : Nav("home")
    data object About : Nav("about")
    data object Detections : Nav("Detections")

//    object Detail : Nav("home/{id}") {
//        fun args(id: String) = "home/$id"
//    }
}