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
import androidx.compose.ui.text.TextStyle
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
expect fun FormularioDonuteria(
    viewModel: DonutViewModel = koinViewModel(),
    terminarForm: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectMenu(
    list: List<String>,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = typography.headlineMedium
) {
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
                style = textStyle,
                color = colorScheme.onSurface.copy(alpha = if (selectedOption == null) 0.4f else 1f),
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, modifier = Modifier.size(40.dp))
        }
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            list.forEach { item ->
                DropdownMenuItem(text = { Text(
                    text = item,
                    style = textStyle
                ) }, onClick = { selectedOption = item; expanded = false })
            }
        }
    }
}

@Composable
fun TextoSelector(
    list: List<String>,
    type: String,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = typography.headlineLarge,
    textStyle2: TextStyle = typography.headlineMedium,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = type,
            style = textStyle,
            color = colorScheme.onSurface,
            maxLines = 1
        )
        SelectMenu(list, textStyle = textStyle2)
    }
}