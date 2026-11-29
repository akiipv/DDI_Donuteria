package org.example.project.presentation.states

import org.example.project.generated.resources.Res
import org.example.project.generated.resources.donut_normal
import org.jetbrains.compose.resources.DrawableResource

data class DonutUIState(
    val image: DrawableResource = Res.drawable.donut_normal,
    val name: String = "Donut",
    val description: String = "Donut",
    val price: Double = 3.45,
    val sabor: String = "Sabor",
    val relleno: String = "Relleno",
    val glaseado: String = "Glaseado"
)