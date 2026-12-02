package com.example.mywaypointsdui.shared.network
import com.example.mywaypointsdui.shared.*

import kotlinx.serialization.json.Json

class FakeSDUIApiService : SDUIApiService {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val homeScreenJson = """
    {
      "schemaVersion": 1,
      "screen": "home",
      "components": [
        {
          "id": "home-search",
          "type": "searchBar",
          "enabled": true,
          "data": {
            "placeholder": "What are you looking for?"
          }
        },
        {
          "id": "welcome-banner",
          "type": "banner",
          "enabled": true,
          "data": {
            "title": "Welcome back! This is KMP",
            "subtitle": "Find everything for your next project.",
            "imageUrl": "https://example.com/banner.jpg"
          }
        },
        {
          "id": "featured-products",
          "type": "productCarousel",
          "enabled": true,
          "data": {
            "title": "Popular products",
            "products": [
              {
                "id": "p1",
                "name": "Cordless Drill",
                "price": 100.00
              },
              {
                "id": "p2",
                "name": "Tool Set",
                "price": 60.00
              }
            ]
          }
        },
        {
          "id": "featured-products_",
          "type": "productCarousel3",
          "enabled": true,
          "data": {}
        }
      ]
    }
    """.trimIndent()

    override suspend fun getScreen(
        screenName: String
    ): ScreenResponse {

        require(screenName == "home") {
            "Unsupported screen: $screenName"
        }

        return json.decodeFromString<ScreenResponse>(
            homeScreenJson
        )
    }
}
