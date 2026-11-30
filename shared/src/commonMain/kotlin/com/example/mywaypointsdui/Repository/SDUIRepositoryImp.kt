package com.example.mywaypointsdui.Repository
import com.example.mywaypointsdui.shared.ScreenResponse
import com.example.mywaypointsdui.shared.network.SDUIApiService

class SDUIRepositoryImpl(
    private val apiService: SDUIApiService
) : SDUIRepository {

    override suspend fun fetchScreen(
        screenId: String
    ): ScreenResponse {
        return apiService.getScreen(screenId)
    }
}
