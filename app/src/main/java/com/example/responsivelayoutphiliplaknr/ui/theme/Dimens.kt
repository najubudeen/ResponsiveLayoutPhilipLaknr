package com.example.responsivelayoutphiliplaknr.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Dimens(
    val small: TextUnit = 0.sp,
    val medium: TextUnit = 0.sp,
    val large: TextUnit = 0.sp,
)
val CompactSmallDimens = Dimens(
    small = 6.sp,
    medium = 15.sp,
    large = 100.sp
)
val CompactMediumDimens = Dimens(
    small = 8.sp,
    medium = 25.sp,
    large = 120.sp
)

val CompactDimens = Dimens(
    small = 10.sp,
    medium = 38.sp,
    large = 140.sp

    )
val MediumDimens = Dimens(
    small = 10.sp,
    medium = 30.sp,
    large = 145.sp
)
val ExpandedDimens = Dimens(
    small = 15.sp,
    medium = 35.sp,
    large = 150.sp
)
