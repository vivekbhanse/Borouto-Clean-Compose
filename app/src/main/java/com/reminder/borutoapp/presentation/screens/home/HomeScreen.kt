package com.reminder.borutoapp.presentation.screens.home

import android.util.Log
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.paging.compose.collectAsLazyPagingItems
import com.reminder.borutoapp.presentation.screens.welcome.WelcomeViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    navController: NavHostController,
    homeViewModel: HomeViewModel = koinViewModel()
) {
    val allHeroes = homeViewModel.getAllHeroes.collectAsLazyPagingItems()
    val counter by homeViewModel.searchQuery.collectAsState()

    LaunchedEffect(counter) {
        Log.d("HomeScreen", "HomeTopBar: $counter")
    }


    Scaffold(
        topBar = {
            HomeTopBar(onSearchClicked = {
                Log.d("HomeScreen", "HomeTopBar: ")
            })
        }
    ) {
        Text(text = "Home Screen $counter")

    }

//    Text(
//        "This is Home Screen",
//        fontSize = MaterialTheme.typography.h4.fontSize,
//        color = MaterialTheme.colors.titleColor
//    )
}