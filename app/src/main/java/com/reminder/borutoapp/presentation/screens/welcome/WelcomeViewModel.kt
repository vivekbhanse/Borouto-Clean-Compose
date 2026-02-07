package com.reminder.borutoapp.presentation.screens.welcome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reminder.borutoapp.domain.use_cases.ReadOnBoardingStateUseCase
import com.reminder.borutoapp.domain.use_cases.SaveOnBoardingStateUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class WelcomeViewModel(
    private val saveOnBoardingStateUseCase: SaveOnBoardingStateUseCase
) : ViewModel() {

    fun saveOnBoardingState(completed: Boolean) {
        viewModelScope.launch {
            saveOnBoardingStateUseCase(completed)
        }
    }



}