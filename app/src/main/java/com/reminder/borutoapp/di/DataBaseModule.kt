package com.reminder.borutoapp.di


import android.content.Context
import androidx.room.Room
import com.reminder.borutoapp.data.local.BorutoDatabase
import com.reminder.borutoapp.data.paging_source.HeroRemoteMediator
import com.reminder.borutoapp.data.repository.DataStoreOperationsImpl
import com.reminder.borutoapp.domain.repository.DataStoreOperations
import com.reminder.borutoapp.domain.use_cases.GetAllHeroesUseCase
import com.reminder.borutoapp.domain.use_cases.ReadOnBoardingStateUseCase
import com.reminder.borutoapp.domain.use_cases.SaveOnBoardingStateUseCase
import com.reminder.borutoapp.domain.use_cases.UseCases
import com.reminder.borutoapp.presentation.screens.home.HomeViewModel
import com.reminder.borutoapp.presentation.screens.splash.SplashViewModel
import com.reminder.borutoapp.presentation.screens.welcome.WelcomeViewModel
import com.reminder.borutoapp.utils.Constants
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val databaseModule = module {

    // Database
    single {
        Room.databaseBuilder(
            get<Context>(),
            BorutoDatabase::class.java,
            Constants.BORUTO_DATABASE
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    // DataStore
    single<DataStoreOperations> { DataStoreOperationsImpl(androidContext()) }

    // RemoteMediator
    single {
        HeroRemoteMediator(
            borutoApi = get(),
            borutoDatabase = get()
        )
    }
// UseCases
    single { SaveOnBoardingStateUseCase(get()) }
    single { ReadOnBoardingStateUseCase(get()) }
    single { GetAllHeroesUseCase(get()) }
    single { UseCases(get(), get(), get()) }

    // ViewModels
    viewModel { WelcomeViewModel(get()) }
    viewModel { SplashViewModel(get()) }
    viewModel { HomeViewModel(get<GetAllHeroesUseCase>()) }
}

