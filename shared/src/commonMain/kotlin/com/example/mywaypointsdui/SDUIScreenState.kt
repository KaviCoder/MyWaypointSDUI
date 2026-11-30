
package com.example.mywaypointsdui.shared.sdui.domain

import com.example.mywaypointsdui.shared.ScreenResponse

sealed interface SDUIScreenState {

    data object Idle : SDUIScreenState

    data object Loading : SDUIScreenState

    data class Success(
        val screen: ScreenResponse
    ) : SDUIScreenState

    data class Error(
        val message: String
    ) : SDUIScreenState
}
