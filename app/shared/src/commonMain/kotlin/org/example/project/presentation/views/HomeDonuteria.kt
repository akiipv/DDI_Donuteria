package org.example.project.presentation.views

import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.InputChipDefaults.horizontalArrangement
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.key.Key.Companion.R
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import org.example.project.generated.resources.Res
import org.example.project.generated.resources.donut_normal
import org.example.project.generated.resources.donut_rosa
import org.example.project.generated.resources.logo
import org.example.project.generated.resources.oferta
import org.example.project.generated.resources.placeholder
import org.example.project.generated.resources.promo
import org.example.project.presentation.states.DonutUIState
import org.example.project.presentation.viewModels.*
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeDonuteria(
    viewModel: DonutViewModel = koinViewModel(),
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
                                TextBorde(Res.string.promo)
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

@Composable
fun DonutCard(
    item: DonutUIState,
    modifier: Modifier = Modifier,
    pulsarBoton: () -> Unit
) {
    val colorScheme = colorScheme
    val typography = typography

    Card(
        modifier = modifier
            .fillMaxWidth(0.9f)
            .aspectRatio(1.55f),
        shape = RoundedCornerShape(36.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(40.dp)
            ) {
                Image(
                    painter = painterResource(item.image),
                    contentDescription = item.name,
                    modifier = Modifier
                        .weight(1f)
                )
                Column(
                    modifier = Modifier.weight(1.6f)
                ) {
                    Text(
                        text = item.name,
                        style = typography.headlineLarge,
                        color = colorScheme.onSurface,
                        maxLines = 1
                    )
                    Text(
                        text = item.description,
                        style = typography.bodyMedium,
                        color = colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                    )
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(80.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(colorScheme.primaryContainer)
                    .border(1.dp, colorScheme.secondary.copy(alpha = 0.4f), RoundedCornerShape(999.dp))
                    .clickable(onClick = pulsarBoton),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${item.price.toString().replace(".", "’")}$",
                    style = typography.headlineMedium,
                    color = colorScheme.secondary,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun DonutWshadow(
    modifier: Modifier = Modifier,
    resource: DrawableResource
) {
    Image(
        painter = painterResource(resource),
        contentDescription = null,
        colorFilter = ColorFilter.tint(colorScheme.secondary.copy(alpha = 0.6f)),
        contentScale = ContentScale.FillWidth,
        modifier = modifier
            .offset(y = 24.dp)
            .blur(16.dp, BlurredEdgeTreatment.Unbounded)
    )
    Image(
        painter = painterResource(resource),
        contentDescription = null,
        colorFilter = ColorFilter.tint(Color.White),
        contentScale = ContentScale.FillWidth,
        modifier = modifier
            .offset(x = 0.dp, y = 4.dp)
    )
    Image(
        painter = painterResource(resource),
        contentDescription = null,
        contentScale = ContentScale.FillWidth,
        modifier = modifier

    )
}

@Composable
fun TextBorde(
    resource: StringResource
) {
    Text(
        text = stringResource(resource),
        style = typography.displayLargeEmphasized.copy(
            drawStyle = Stroke(width = 5f, join = StrokeJoin.Round)
        )
    )
    Text(
        text = stringResource(resource),
        style = typography.displayLargeEmphasized
    )
}

@Composable
fun TopBarra(
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 142.dp, max = 142.dp)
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
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.3f)
                .height(70.dp),
            shape = CircleShape,
            color = colorScheme.surface,
            shadowElevation = 10.dp,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(Res.string.placeholder),
                    style = typography.bodyLarge,
                    color = colorScheme.inverseSurface.copy(alpha = 0.7f),
                )
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = Color(0xFF1C1B1F),
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(28.dp)
                )
            }
        }
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(Res.drawable.logo),
            contentDescription = null,
            modifier = Modifier
                .size(60.dp)
                .scale(2.9f)
                .padding(top = 5.dp)
        )
    }
}