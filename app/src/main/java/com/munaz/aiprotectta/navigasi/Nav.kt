package com.munaz.aiprotectta.navigasi

sealed class Nav (val route: String) {
    object Home : Nav("home")
    object About : Nav("about")
//    object Detail : Nav("home/{id}") {
//        fun args(id: String) = "home/$id"
//    }
}