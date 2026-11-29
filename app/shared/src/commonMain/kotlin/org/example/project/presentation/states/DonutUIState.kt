package org.example.project.presentation.states

import org.example.project.generated.resources.Res
import org.example.project.generated.resources.donut_normal
import org.jetbrains.compose.resources.DrawableResource

data class DonutUIState(
    val image: DrawableResource = Res.drawable.donut_normal,
    val name: String = "Donut ñam ñam",
    val description: String = "",
    val price: Double = 0.0
)