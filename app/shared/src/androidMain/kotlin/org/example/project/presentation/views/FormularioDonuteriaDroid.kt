package org.example.project.presentation.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.example.project.generated.resources.Res
import org.example.project.generated.resources.chocolate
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

@Composable
actual fun FormularioDonuteria(
    viewModel: DonutViewModel,
    terminarForm: () -> Unit
) {
    var value by remember { mutableStateOf("") }
    val textStyle = typography.titleLarge.copy(
        fontWeight = FontWeight.Medium
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorScheme.surface),
        contentWindowInsets = WindowInsets(0.dp)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(MaterialTheme.shapes.extraLarge)
                .background(color = colorScheme.primaryContainer)
                .padding(innerPadding)
                .padding(horizontal = 12.dp, vertical = 24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = stringResource(Res.string.orderTitle),
                style = typography.headlineSmall,
                color = colorScheme.surface,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.extraLargeIncreased,
                        colors = CardDefaults.cardColors(containerColor = colorScheme.secondaryContainer)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 22.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            val list = listOf(
                                stringResource(Res.string.chocolate),
                                stringResource(Res.string.vanilla),
                                stringResource(Res.string.cream)
                            )
                            TextoSelector(
                                list,
                                stringResource(Res.string.flavor),
                                textStyle = textStyle,
                                textStyle2 = typography.titleLargeEmphasized
                            )
                            TextoSelector(
                                list,
                                stringResource(Res.string.stuffed),
                                textStyle = textStyle,
                                textStyle2 = typography.titleLargeEmphasized
                            )
                            TextoSelector(
                                list,
                                stringResource(Res.string.glazed),
                                textStyle = textStyle,
                                textStyle2 = typography.titleLargeEmphasized
                            )
                        }
                    }
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = stringResource(Res.string.details),
                        style = textStyle,
                        color = colorScheme.onSurface,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )
                    BasicTextField(
                        value = value,
                        onValueChange = { value = it },
                        enabled = true,
                        readOnly = false,
                        textStyle = typography.titleLarge.copy(
                            color = colorScheme.onSurface,

                            ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text
                        ),
                        decorationBox = { innerTextField ->
                            Box {
                                if (value.isEmpty()) Text(
                                    stringResource(Res.string.text),
                                    style = typography.titleLargeEmphasized,
                                    color = colorScheme.onSurface.copy(alpha = 0.4f)
                                )
                                innerTextField()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .border(4.dp, Color(0xFFF9BAC1), MaterialTheme.shapes.large)
                            .background(Color(0xFFFFEFF0), MaterialTheme.shapes.large)
                            .padding(16.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(3.4f)
                            .shadow(4.dp, MaterialTheme.shapes.extraLarge),
                        onClick = terminarForm,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorScheme.surface
                        ),
                        shape = MaterialTheme.shapes.extraLarge,
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 24.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                modifier = Modifier
                                    .fillMaxHeight(0.65f)
                                    .aspectRatio(1f),
                                painter = painterResource(Res.drawable.donut_frente),
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = stringResource(Res.string.order),
                                style = typography.titleLarge,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                }
            }
        }
    }
}