package com.berend.rssreader.ui

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import com.mudita.mmd.eInkTypography

/** MMD's e-ink type scale in the system font instead of MMD's bundled Lato. */
val systemTypography: Typography = with(eInkTypography) {
    fun TextStyle.system() = copy(fontFamily = FontFamily.Default)
    Typography(
        displayLarge = displayLarge.system(),
        displayMedium = displayMedium.system(),
        displaySmall = displaySmall.system(),
        headlineLarge = headlineLarge.system(),
        headlineMedium = headlineMedium.system(),
        headlineSmall = headlineSmall.system(),
        titleLarge = titleLarge.system(),
        titleMedium = titleMedium.system(),
        titleSmall = titleSmall.system(),
        bodyLarge = bodyLarge.system(),
        bodyMedium = bodyMedium.system(),
        bodySmall = bodySmall.system(),
        labelLarge = labelLarge.system(),
        labelMedium = labelMedium.system(),
        labelSmall = labelSmall.system(),
    )
}
