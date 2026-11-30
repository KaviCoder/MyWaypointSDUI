
package com.example.mywaypointsdui.shared.sdui.domain

import com.example.mywaypointsdui.Repository.SDUIRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SDUIScreenViewModel(
    private val repository: SDUIRepository,
    dispatcher: CoroutineDispatcher = Dispatchers.Main
) {

    private val viewModelJob = SupervisorJob()

    private val viewModelScope = CoroutineScope(
        viewModelJob + dispatcher
    )

    private val _state =
        MutableStateFlow<SDUIScreenState>(
            SDUIScreenState.Idle
        )

    val state: StateFlow<SDUIScreenState> =
        _state.asStateFlow()

    private var screenLoadJob: Job? = null

    fun loadScreen(screenId: String) {

        // Cancel any previous screen request.
        screenLoadJob?.cancel()

        _state.value = SDUIScreenState.Loading

        screenLoadJob = viewModelScope.launch {
            try {
                val response = repository.fetchScreen(screenId)

                _state.value = SDUIScreenState.Success(response)

            } catch (exception: CancellationException) {
                throw exception

            } catch (exception: Exception) {
                _state.value = SDUIScreenState.Error(
                    exception.message ?: "Unable to load screen"
                )
            }
        }
    }

    fun clear() {
        viewModelScope.cancel()
    }
}
