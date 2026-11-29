package org.example.project.presentation.viewModels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.example.project.presentation.states.DonutState
import org.example.project.presentation.states.DonutUIState

class DonutViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DonutState())
    val uiState: StateFlow<DonutState> = _uiState.asStateFlow()

    init {
        _uiState.value = _uiState.value.copy(
            donuts = listOf(
                DonutUIState(),
                DonutUIState(),
                DonutUIState(),
                DonutUIState()
            )
        )
    }
}