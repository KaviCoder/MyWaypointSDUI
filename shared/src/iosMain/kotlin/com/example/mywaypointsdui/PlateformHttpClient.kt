
package com.example.mywaypointsdui.shared.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.darwin.Darwin

fun createPlatformHttpClient(): HttpClient {
    return HttpClientFactory.create(Darwin.create())
}
