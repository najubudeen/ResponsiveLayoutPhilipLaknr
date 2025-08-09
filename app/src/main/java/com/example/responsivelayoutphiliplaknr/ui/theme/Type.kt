package com.example.responsivelayoutphiliplaknr.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)
val CompactSmallTypography = Typography(
    displaySmall = TextStyle(
        fontSize = 18.sp
    )
)
val CompactMediumTypography = Typography(
    displaySmall = TextStyle(
        fontSize = 22.sp
    )
)
val Compacttypography = Typography(
    displaySmall = TextStyle(
        fontSize = 26.sp
    )
)
val MediumTypography = Typography(
    displayMedium = TextStyle(
        fontSize = 30.sp
    )
)
val ExpandedTypography = Typography(
    displayMedium = TextStyle(
        fontSize = 34.sp
    )
)
