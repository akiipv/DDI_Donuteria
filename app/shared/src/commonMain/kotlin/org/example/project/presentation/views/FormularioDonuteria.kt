package org.example.project.presentation.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import org.example.project.generated.resources.Res
import org.example.project.generated.resources.chocolate
import org.example.project.generated.resources.cream
import org.example.project.generated.resources.details
import org.example.project.generated.resources.donut_frente
import org.example.project.generated.resources.donut_rosa
import org.example.project.generated.resources.flavor
import org.example.project.generated.resources.glazed
import org.example.project.generated.resources.oferta
import org.example.project.generated.resources.order
import org.example.project.generated.resources.orderTitle
import org.example.project.generated.resources.promo
import org.example.project.generated.resources.stuffed
import org.example.project.generated.resources.vanilla
import org.example.project.presentation.states.DonutUIState
import org.example.project.presentation.viewModels.DonutViewModel
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FormularioDonuteria(
    viewModel: DonutViewModel = koinViewModel(),
    terminarForm: () -> Unit
) {
    val state = viewModel.uiState.collectAsState().value
    var value by remember { mutableStateOf("Texto..") }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorScheme.surface),
        topBar = {
            topBarra { }
        }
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
                        endY = 187f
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
                .padding(30.dp),
            verticalArrangement = Arrangement.spacedBy(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = stringResource(Res.string.orderTitle),
                style = typography.displayMediumEmphasized,
                color = colorScheme.surface,
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .aspectRatio(1.23f)
                            .align(Alignment.CenterHorizontally),
                        shape = RoundedCornerShape(36.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = colorScheme.secondaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(vertical = 40.dp, horizontal = 60.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            val list = listOf(
                                stringResource(Res.string.chocolate), stringResource(Res.string.vanilla), stringResource(Res.string.cream)
                            )
                            textoSelector(list, stringResource(Res.string.flavor))
                            textoSelector(list, stringResource(Res.string.stuffed))
                            textoSelector(list, stringResource(Res.string.glazed))
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .fillMaxWidth(0.6f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Column {
                        Text(
                            text = stringResource(Res.string.details),
                            style = typography.headlineLarge,
                            color = colorScheme.onSurface,
                            maxLines = 1
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        BasicTextField(
                            value = value,
                            onValueChange = { value = it },
                            enabled = true,
                            readOnly = false,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Text
                            ),
                            decorationBox = {
                                Text(
                                    text = value,
                                    style = typography.bodyMedium
                                )
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .border(1.dp, Color(0xFFF9BAC1), RoundedCornerShape(8.dp))
                                .background(Color(0xFFFFEFF0))
                                .padding(12.dp)
                        )
                    }
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .aspectRatio(6.2f),
                        onClick = terminarForm,
                        colors = ButtonDefaults.buttonColors(
                            colorScheme.surface
                        )
                    ) {
                        Image(
                            modifier = Modifier
                                .fillMaxHeight(0.75f)
                                .aspectRatio(1f),
                            painter = painterResource(Res.drawable.donut_frente),
                            contentDescription = null
                        )
                        Text(
                            text = stringResource(Res.string.order)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun selectMenu(
    list: List<String>,
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf("") }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        TextField(
            value = selectedOption,
            onValueChange = { },
            placeholder = {
                Text(
                    "Elegir tipo",
                    style = typography.bodyMedium
                )
            },
            readOnly = true,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
                .shadow(4.dp, shape = MaterialTheme.shapes.small)
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            list.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        selectedOption = item
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun textoSelector(
    list: List<String>,
    type: String,
) {
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = type,
            style = typography.headlineLarge,
            color = colorScheme.onSurface,
            maxLines = 1
        )
        selectMenu(list)
    }
}