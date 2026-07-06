package com.example.foodieapp


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController

@Composable
fun AppExample() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Launching
    ) {

        composable<Routes.Home> {
            HomeScreen(navController)
        }

        composable<Routes.Login> {
            LoginScreen(navController)
        }
        composable<Routes.SignUp> {
            SignUpScreen(navController)
        }
        composable<Routes.Launching> {
            LaunchingScreen(navController)
        }
        composable<Routes.FoodDetail> {
            FoodDetailScreen(navController)
        }
        composable<Routes.Profile> {
            MyProfileScreen(navController)
        }
    }
    }
