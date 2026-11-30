package com.example.mywaypointsdui.Repository
import com.example.mywaypointsdui.shared.ScreenResponse

interface SDUIRepository {
    suspend fun fetchScreen(screenId: String): ScreenResponse
}
