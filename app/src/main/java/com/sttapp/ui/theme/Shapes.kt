package com.sttapp.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * Rounded, tactile shapes. Curves are ~25% more favorably perceived than
 * angular rectangles; nothing is a hard right-angle. Cards get the largest
 * radius so they read as physical objects floating above the paper.
 */
val WarmShapes: Shapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

object WarmShape {
    val card: Shape = RoundedCornerShape(24.dp)
    val cardSmall: Shape = RoundedCornerShape(18.dp)
    val button: Shape = RoundedCornerShape(18.dp)
    val chip: Shape = RoundedCornerShape(14.dp)
    val paperSheet: Shape = RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp, bottomStart = 14.dp, bottomEnd = 14.dp)
    val pill: Shape = RoundedCornerShape(percent = 50)
    val recordButton: Shape = RoundedCornerShape(percent = 50)
}
