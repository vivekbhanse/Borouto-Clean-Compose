package com.reminder.borutoapp.presentation.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reminder.borutoapp.domain.use_cases.ReadOnBoardingStateUseCase
import kotlinx.coroutines.flow.Flow
import android.os.Build
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class SplashViewModel(
    private val readOnBoardingStateUseCase: ReadOnBoardingStateUseCase
) : ViewModel() {


    val onBoardingCompleted: StateFlow<Boolean> = readOnBoardingState().stateIn(
        viewModelScope,
        initialValue = false,
        started = SharingStarted.WhileSubscribed(5000)
    )

    fun readOnBoardingState(): Flow<Boolean> {
        return readOnBoardingStateUseCase()
    }




}