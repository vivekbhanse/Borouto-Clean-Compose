package com.reminder.borutoapp.domain.use_cases

import com.reminder.borutoapp.domain.repository.DataStoreOperations

class SaveOnBoardingStateUseCase(private val dataStoreOperations: DataStoreOperations) {
    suspend operator fun invoke(completed: Boolean) {
        dataStoreOperations.saveOnBoardingState(completed)
    }
}