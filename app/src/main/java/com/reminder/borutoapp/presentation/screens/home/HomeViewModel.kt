package com.reminder.borutoapp.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reminder.borutoapp.domain.use_cases.GetAllHeroesUseCase
import com.reminder.borutoapp.domain.use_cases.UseCases
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getAllHeroesUseCase: GetAllHeroesUseCase,
//    private val useCases: UseCases
) : ViewModel() {
    val getAllHeroes = getAllHeroesUseCase.invoke()

    init {
//        getCounter()
    }
    private var _searchQuery = MutableStateFlow(0)
    val searchQuery = _searchQuery.asStateFlow()


    fun getCounter() {
        viewModelScope.launch {
            (0..10000000).forEach {
                delay(0)
                _searchQuery.value = it
            }
        }
    }
    fun getResult() = "result"
}

