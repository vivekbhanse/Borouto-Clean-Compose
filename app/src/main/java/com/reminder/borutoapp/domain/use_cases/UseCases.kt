package com.reminder.borutoapp.domain.use_cases

data class UseCases(
    val saveOnBoardingStateUseCase: SaveOnBoardingStateUseCase,
    val readOnBoardingStateUseCase: ReadOnBoardingStateUseCase,
    val getAllHeroesUseCase: GetAllHeroesUseCase,
//    val searchHeroesUseCase: SearchHeroesUseCase
)
