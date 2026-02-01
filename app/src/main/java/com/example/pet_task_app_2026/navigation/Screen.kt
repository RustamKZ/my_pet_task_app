package com.example.pettaskapp.navigation

sealed interface Screen {
    val route: String

    data object Start: Screen {
        override val route: String = "start"
    }

    data object Home: Screen {
        override val route: String = "home"
    }
}