package com.example.mywaypointsdui.shared.di

import com.example.mywaypointsdui.shared.network.FakeSDUIApiService
import com.example.mywaypointsdui.shared.network.SDUIApiService
import com.example.mywaypointsdui.Repository.SDUIRepositoryImpl
import com.example.mywaypointsdui.shared.sdui.domain.SDUIScreenViewModel

class AppContainer {

    private val apiService: SDUIApiService =
        FakeSDUIApiService()

    private val repository =
        SDUIRepositoryImpl(apiService)

    fun createSDUIScreenViewModel(): SDUIScreenViewModel {
        return SDUIScreenViewModel(repository)
    }
}
