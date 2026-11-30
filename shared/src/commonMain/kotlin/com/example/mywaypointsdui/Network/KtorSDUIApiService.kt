
package com.example.mywaypointsdui.Repository

import com.example.mywaypointsdui.shared.ScreenResponse
import com.example.mywaypointsdui.shared.network.SDUIApiService
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.url

class KtorSDUIApiService(
    private val client: HttpClient,
    private val baseUrl: String
) : SDUIApiService {

    override suspend fun getScreen(screenName: String): ScreenResponse {
        return client.get {
            url("$baseUrl/screens/$screenName")
        }.body<ScreenResponse>()
    }
}
