package org.example.project.presentation.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import org.example.project.generated.resources.Res
import org.example.project.generated.resources.donut_rosa
import org.example.project.generated.resources.oferta
import org.example.project.generated.resources.promo
import org.example.project.presentation.viewModels.*
import org.jetbrains.compose.resources.painterResource

@Composable
actual fun HomeDonuteria(
    viewModel: DonutViewModel,
    pulsarBoton: () -> Unit
) {
    val state = viewModel.uiState.collectAsState().value

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorScheme.surface),
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = colorScheme.primaryContainer)
                .background(
                    brush = Brush.verticalGradient(
                        0.0f to colorScheme.secondary,
                        1.0f to colorScheme.secondary,
                        1.0f to Color.Transparent,
                        startY = 0f,
                        endY = 10f
                    )
                )
                .background(
                    brush = Brush.verticalGradient(
                        0.00f to Color.Transparent,
                        0.55f to Color.Transparent,
                        0.70f to colorScheme.surface,
                        1.0f to colorScheme.surface,
                        startY = 5f
                    )
                )
                .padding(innerPadding)
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .heightIn(min = max(maxHeight, maxWidth * 0.4f)),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(start = 200.dp, end = 120.dp, bottom = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .weight(1.6f)
                                    .offset(y = (-35).dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                TextBorde(Res.string.promo, MaterialTheme.typography.displayLargeEmphasized.fontSize.value.toInt())
                            }
                            Box(
                                modifier = Modifier.weight(2f),
                                contentAlignment = Alignment.Center
                            ) {
                                DonutWshadow(
                                    modifier = Modifier
                                        .align(Alignment.Center)
                                        .fillMaxWidth(0.6f),
                                    Res.drawable.donut_rosa
                                )
                            }
                        }
                        Image(
                            painter = painterResource(Res.drawable.oferta),
                            contentDescription = null,
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .offset(y = (-30).dp)
                                .fillMaxWidth(0.18f)
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 130.dp, end = 130.dp, bottom = 40.dp),
                        horizontalArrangement = Arrangement.spacedBy(50.dp)
                    ) {
                        state.donuts.forEach { donut ->
                            DonutCard(donut, modifier = Modifier.weight(1f), pulsarBoton)
                        }
                    }
                }
            }
        }
    }
}