package com.reminder.borutoapp.presentation.screens.splash

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.reminder.borutoapp.R
import com.reminder.borutoapp.ui.theme.Purple500
import com.reminder.borutoapp.ui.theme.Purple700
import org.koin.androidx.compose.koinViewModel

@Composable
fun SplashScreen(navController: NavHostController,

                 ) {
    StatusBarSetup()
    Splash(navController)
}


@Composable
@Preview(uiMode = UI_MODE_NIGHT_YES)
fun Splash(navController: NavHostController, splashViewModel: SplashViewModel = koinViewModel()) {
    val degrees = remember { Animatable(0f) }
    val onBoardingCompleted by splashViewModel.onBoardingCompleted.collectAsState()

    LaunchedEffect(key1 = true) {
        degrees.animateTo(
        targetValue = 360f,
            animationSpec = tween(
                durationMillis = 3000,
                delayMillis = 200
            )
        )
        navController.popBackStack()
        if (onBoardingCompleted){
            navController.navigate("home_screen")
        }else{
            navController.navigate("welcome_screen")
        }
    }


    Box(
        Modifier
            .background(

                Brush.verticalGradient(
                    if (!isSystemInDarkTheme()) {
                        listOf(
                            Purple700,
                            Purple500,
                        )
                    } else {
                        listOf(
                            Color.Black, Color.Black
                        )
                    }

                )

            )
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier.rotate(degrees.value),
            painter = painterResource(id = R.drawable.logo),
            contentDescription = stringResource(R.string.app_logo), colorFilter = ColorFilter.tint(
                Color.White
            )
        )
    }
}

@Composable
fun StatusBarSetup() {
    val systemUiController = rememberSystemUiController()
    val isDarkTheme = isSystemInDarkTheme()

    SideEffect {
        systemUiController.setStatusBarColor(
            color = if (isDarkTheme) Color.Black else Purple700,
            darkIcons = !isDarkTheme
        )
    }
}




