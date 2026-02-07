package com.reminder.borutoapp.domain.use_cases

import com.reminder.borutoapp.domain.repository.DataStoreOperations
import kotlinx.coroutines.flow.Flow

class ReadOnBoardingStateUseCase(private val dataStoreOperations: DataStoreOperations) {
    operator fun invoke(): Flow<Boolean> {
        return dataStoreOperations.readOnBoardingState()
    }
}