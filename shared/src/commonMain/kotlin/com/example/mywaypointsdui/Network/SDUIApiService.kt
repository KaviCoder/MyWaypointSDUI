
package com.example.mywaypointsdui.shared.network

import com.example.mywaypointsdui.shared.ScreenResponse

interface SDUIApiService {
    suspend fun getScreen(screenName: String): ScreenResponse
}
