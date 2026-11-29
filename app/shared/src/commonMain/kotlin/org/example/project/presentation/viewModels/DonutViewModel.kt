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
                DonutUIState(
                    name = "Donut clásico",
                    description = "Donut tradicional",
                    price = 1.50
                ),
                DonutUIState(
                    name = "Donut de chocolate",
                    description = "Donut con chocolate",
                    price = 2.00
                ),
                DonutUIState(
                    name = "Donut de vainilla",
                    description = "Donut con vanilla",
                    price = 1.00
                ),
                DonutUIState(
                    name = "Donut",
                    description = "Donut",
                    price = 3.50
                )
            )
        )
    }
}