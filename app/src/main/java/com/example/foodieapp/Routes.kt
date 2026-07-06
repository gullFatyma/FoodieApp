package com.example.foodieapp

import kotlinx.serialization.Serializable

sealed class Navigation {
    @Serializable
    object Main : Navigation()
}

sealed class Routes{
    @Serializable
    object Home: Routes()
    @Serializable
    object FoodDetail: Routes()
    @Serializable
    object Login: Routes()
    @Serializable
    object Profile: Routes()
    @Serializable
    object SignUp: Routes()
    @Serializable
    object Launching: Routes()
}
