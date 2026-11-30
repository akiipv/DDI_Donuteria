package org.example.project.presentation.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.example.project.generated.resources.Res
import org.example.project.generated.resources.chocolate
import org.example.project.generated.resources.chooseType
import org.example.project.generated.resources.cream
import org.example.project.generated.resources.details
import org.example.project.generated.resources.donut_frente
import org.example.project.generated.resources.flavor
import org.example.project.generated.resources.glazed
import org.example.project.generated.resources.order
import org.example.project.generated.resources.orderTitle
import org.example.project.generated.resources.stuffed
import org.example.project.generated.resources.text
import org.example.project.generated.resources.vanilla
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
    var value by remember { mutableStateOf("") }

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
                        0.85f to Color.Transparent,
                        0.97f to colorScheme.surface,
                        1.0f to colorScheme.surface,
                        startY = 5f
                    )
                )
                .padding(innerPadding)
                .padding(horizontal = 30.dp, vertical = 16.dp)
                .verticalScroll(state = rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = stringResource(Res.string.orderTitle),
                style = typography.displayLarge,
                color = colorScheme.surface,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min)
                    .padding(horizontal = 30.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(40.dp)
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
                                .align(Alignment.CenterHorizontally)
                                .fillMaxWidth(0.6f)
                                .fillMaxHeight(0.85f),
                            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
                            horizontalAlignment = Alignment.Start
                        ) {
                            val list = listOf(
                                stringResource(Res.string.chocolate),
                                stringResource(Res.string.vanilla),
                                stringResource(Res.string.cream)
                            )
                            TextoSelector(list, stringResource(Res.string.flavor))
                            TextoSelector(list, stringResource(Res.string.stuffed))
                            TextoSelector(list, stringResource(Res.string.glazed))
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically)
                ) {
                    Text(
                        text = stringResource(Res.string.details),
                        style = typography.headlineLarge,
                        color = colorScheme.onSurface,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )
                    BasicTextField(
                        value = value,
                        onValueChange = { value = it },
                        enabled = true,
                        readOnly = false,
                        textStyle = typography.labelLargeEmphasized.copy(
                            color = colorScheme.onSurface,

                            ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text
                        ),
                        decorationBox = { innerTextField ->
                            Box {
                                if (value.isEmpty()) Text(
                                    stringResource(Res.string.text),
                                    style = typography.labelLargeEmphasized,
                                    color = colorScheme.onSurface.copy(alpha = 0.4f)
                                )
                                innerTextField()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .border(4.dp, Color(0xFFF9BAC1), MaterialTheme.shapes.largeIncreased)
                            .background(Color(0xFFFFEFF0), MaterialTheme.shapes.largeIncreased)
                            .padding(36.dp)
                    )
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(5.0f)
                            .shadow(4.dp, MaterialTheme.shapes.extraExtraLarge),
                        onClick = terminarForm,
                        colors = ButtonDefaults.buttonColors(
                            colorScheme.surface
                        ),
                        shape = MaterialTheme.shapes.extraExtraLarge
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Image(
                                modifier = Modifier
                                    .fillMaxHeight(0.85f)
                                    .aspectRatio(1f),
                                painter = painterResource(Res.drawable.donut_frente),
                                contentDescription = null
                            )
                        }
                        Text(
                            text = stringResource(Res.string.order),
                            style = typography.displayLarge,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(4f)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectMenu(list: List<String>, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    val forma = RoundedCornerShape(24.dp)

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }, modifier = modifier) {
        Row(
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
                .aspectRatio(5.6f)
                .shadow(4.dp, forma)
                .background(colorScheme.surface, forma)
                .padding(start = 32.dp, end = 48.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = selectedOption ?: stringResource(Res.string.chooseType),
                style = typography.headlineMedium,
                color = colorScheme.onSurface.copy(alpha = if (selectedOption == null) 0.4f else 1f),
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, modifier = Modifier.size(40.dp))
        }
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            list.forEach { item ->
                DropdownMenuItem(text = { Text(item) }, onClick = { selectedOption = item; expanded = false })
            }
        }
    }
}

@Composable
fun TextoSelector(
    list: List<String>,
    type: String,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = type,
            style = typography.headlineLarge,
            color = colorScheme.onSurface,
            maxLines = 1
        )
        SelectMenu(list)
    }
}