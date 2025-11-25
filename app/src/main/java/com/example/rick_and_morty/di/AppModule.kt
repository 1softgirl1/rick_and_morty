package com.example.rick_and_morty.di


import CharactersViewModel
import com.example.rick_and_morty.data.api.RetrofitClient
import com.example.rick_and_morty.data.repository.RickRepository
import com.example.rick_and_morty.data.repository.RickRepositoryImpl
import com.example.rick_and_morty.ui.viewmodel.CharacterViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single { RetrofitClient.api }

    single<RickRepository> { RickRepositoryImpl(get()) }

    viewModel { CharactersViewModel(get()) }
    viewModel { CharacterViewModel(get()) }
}
