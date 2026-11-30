package org.example.project.presentation.views.theme

import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import org.example.project.generated.resources.Questrial_Regular
import org.example.project.generated.resources.Quicksand_Bold
import org.example.project.generated.resources.Quicksand_Medium
import org.example.project.generated.resources.Quicksand_Regular
import org.jetbrains.compose.resources.Font
import org.example.project.generated.resources.Res
import org.example.project.generated.resources.YaldeviColombo_Regular
import org.example.project.generated.resources.ZalandoSansSemiExpanded_VariableFont_wght

@Composable
fun AppTypography(): Typography {
    val bodyFontFamily = FontFamily(
        Font(Res.font.Questrial_Regular)
    )

    val displayFontFamily = FontFamily(
        Font(Res.font.Quicksand_Regular),
        Font(Res.font.Quicksand_Medium, FontWeight.Medium),
        Font(Res.font.Quicksand_Bold, FontWeight.Bold)
    )

    val displayLarge = FontFamily(
        Font(Res.font.ZalandoSansSemiExpanded_VariableFont_wght)
    )

    val bodyMedium = FontFamily(
        Font(Res.font.YaldeviColombo_Regular),
    )

    val baseline = Typography()
    return Typography(
        displayLargeEmphasized = baseline.displayLarge.copy(
            fontFamily = displayLarge,
            fontSize = 67.sp,
            color = colorScheme.scrim,
            fontWeight = FontWeight.Black,
            textAlign = TextAlign.Start,
            letterSpacing = 6.sp,
            lineHeight = 1.218.em
        ),
        displayLarge = baseline.displayLarge.copy(fontFamily = displayFontFamily),
        displayMedium = baseline.displayMedium.copy(fontFamily = displayFontFamily),
        displaySmall = baseline.displaySmall.copy(fontFamily = displayFontFamily),

        headlineLarge = baseline.headlineLarge.copy(
            fontFamily = displayFontFamily,
            fontSize = 35.sp,
            fontWeight = FontWeight.Medium
        ),
        headlineMedium = baseline.headlineMedium.copy(fontFamily = displayFontFamily),
        headlineSmall = baseline.headlineSmall.copy(fontFamily = displayFontFamily),

        titleLargeEmphasized = baseline.titleMedium.copy(fontFamily = bodyMedium),
        titleLarge = baseline.titleLarge.copy(fontFamily = displayFontFamily),
        titleMedium = baseline.titleMedium.copy(fontFamily = displayFontFamily),
        titleSmall = baseline.titleSmall.copy(fontFamily = displayFontFamily),

        bodyLarge = baseline.bodyLarge.copy(fontFamily = bodyFontFamily),
        bodyMedium = baseline.bodyMedium.copy(
            fontFamily = bodyMedium,
            color = colorScheme.onSecondaryContainer.copy(alpha = 0.5f)
        )
        ,
        bodySmall = baseline.bodySmall.copy(fontFamily = bodyFontFamily),

        labelLargeEmphasized = baseline.headlineLarge.copy(fontFamily = bodyMedium),
        labelLarge = baseline.labelLarge.copy(fontFamily = bodyFontFamily),
        labelMedium = baseline.labelMedium.copy(fontFamily = bodyFontFamily),
        labelSmall = baseline.labelSmall.copy(fontFamily = bodyFontFamily)
    )
}