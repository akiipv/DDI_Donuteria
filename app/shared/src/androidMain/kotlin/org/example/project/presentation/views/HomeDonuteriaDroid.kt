package org.example.project.presentation.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import org.example.project.generated.resources.Res
import org.example.project.generated.resources.donut_rosa
import org.example.project.generated.resources.logo
import org.example.project.generated.resources.mostPopulars
import org.example.project.generated.resources.oferta
import org.example.project.generated.resources.placeholder
import org.example.project.generated.resources.promo
import org.example.project.presentation.states.DonutUIState
import org.example.project.presentation.viewModels.DonutViewModel
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import kotlin.collections.copy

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
        contentWindowInsets = WindowInsets(0.dp)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = colorScheme.surface)
                .padding(innerPadding),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val anchoPantalla = this.maxWidth

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(anchoPantalla * 0.8f)
                            .clip(MaterialTheme.shapes.extraLarge)
                            .background(color = colorScheme.primary),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.spacedBy(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .weight(1.6f)
                                    .offset(y = (-10).dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                TextBorde(
                                    Res.string.promo,
                                    28,
                                    0
                                )
                            }
                            Box(
                                modifier = Modifier.weight(2f),
                                contentAlignment = Alignment.Center
                            ) {
                                DonutWshadow(
                                    modifier = Modifier
                                        .align(Alignment.Center)
                                        .fillMaxWidth(),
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
                                .fillMaxWidth(0.30f)
                        )
                    }
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.SpaceAround,
                        horizontalAlignment = Alignment.Start
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 6.dp)
                                .clip(MaterialTheme.shapes.large)
                                .background(
                                    Brush.horizontalGradient(
                                    0f to colorScheme.onPrimary.copy(alpha = 0.1f),
                                    0.55f to colorScheme.onPrimary.copy(alpha = 0.1f),
                                    1f to colorScheme.onPrimary.copy(alpha = 0f)
                                )),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Text(
                                text = stringResource(Res.string.mostPopulars),
                                style = typography.headlineSmall,
                                modifier = Modifier.padding(vertical = 5.dp, horizontal = 8.dp)
                            )
                        }
                        HorizontalDivider(
                            modifier = Modifier.fillMaxWidth(),
                            thickness = 2.dp,
                            color = colorScheme.onPrimary.copy(alpha = 0.2f)
                        )
                    }
                    Spacer(Modifier.height(20.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(15.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        state.donuts.take(3).forEach { donut ->
                            DonutCardAndroid(donut, pulsarBoton = pulsarBoton)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DonutCardAndroid(
    item: DonutUIState,
    modifier: Modifier = Modifier,
    pulsarBoton: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth(0.9f)
            .aspectRatio(4.2f),
        shape = MaterialTheme.shapes.extraLargeIncreased,
        colors = CardDefaults.cardColors(
            containerColor = colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DonutWNombre(item, modifier = Modifier.weight(1f).scale(0.8f))
            CardPrecio(item, pulsarBoton, modifier = Modifier.width(100.dp).height(56.dp))
        }
    }
}

@Composable
fun TopBarraAndroid(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(color = colorScheme.surface)
            .padding(start = 45.dp, end = 45.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onClick) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)
            )
        }
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(Res.drawable.logo),
            contentDescription = null,
            modifier = Modifier
                .size(40.dp)
                .scale(2.9f)
                .padding(top = 5.dp)
        )
        Spacer(Modifier.weight(1f))
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = null,
            tint = Color(0xFF1C1B1F),
            modifier = Modifier
                .align(Alignment.CenterVertically)
                .size(40.dp)
        )
    }
}