package com.reminder.borutoapp.domain.use_cases

import androidx.paging.PagingData
import com.reminder.borutoapp.domain.model.Hero
import com.reminder.borutoapp.domain.repository.RemoteDataSource
import kotlinx.coroutines.flow.Flow

class GetAllHeroesUseCase(
    private val remoteDataSource: RemoteDataSource

) {
    operator fun invoke(): Flow<PagingData<Hero>>{
        return remoteDataSource.getAllHeroes()
    }
}