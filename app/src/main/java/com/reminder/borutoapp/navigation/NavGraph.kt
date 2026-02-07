package com.reminder.borutoapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.reminder.borutoapp.presentation.screens.home.HomeScreen
import com.reminder.borutoapp.presentation.screens.splash.SplashScreen
import com.reminder.borutoapp.presentation.screens.welcome.WelcomeScreen
import com.reminder.borutoapp.utils.Constants

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(route = Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(route = Screen.Home.route) {
            HomeScreen(navController)
        }
//        composable(route = Screen.Home.route, arguments = listOf(navArgument(Constants.DETAILS_ARGUMENT_KEY){
//             type = NavType.IntType
//        })) {
//
//        }
        composable(route = Screen.Welcome.route) {
            WelcomeScreen(navController = navController)
        }
        composable(route = Screen.Details.route) {}
        composable(route = Screen.Search.route) {}
    }

}