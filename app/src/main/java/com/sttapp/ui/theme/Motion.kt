package com.sttapp.ui.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween

/**
 * Calm, "alive" motion. Nothing snaps; everything eases. Springs give the
 * tactile press/lift feel; short tweens keep progress smooth without lag.
 */
object WarmMotion {
    val standardEasing: Easing = CubicBezierEasing(0.2f, 0.0f, 0.0f, 1.0f)
    val emphasizedEasing: Easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1.0f)
    val gentleEasing: Easing = CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f)

    const val QUICK_MS = 120
    const val SHORT_MS = 200
    const val MEDIUM_MS = 320
    const val LONG_MS = 450

    /** Scale target when a tactile element is pressed. */
    const val PRESS_SCALE = 0.96f

    /** Press spring — snappy but soft. */
    val pressSpring: SpringSpec<Float> = spring(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessMedium,
    )

    /** Lift/elevation spring. */
    val liftSpring: SpringSpec<Float> = spring(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessMediumLow,
    )

    fun <T> quick(): TweenSpec<T> = tween(QUICK_MS, easing = standardEasing)
    fun <T> short(): TweenSpec<T> = tween(SHORT_MS, easing = standardEasing)
    fun <T> medium(): TweenSpec<T> = tween(MEDIUM_MS, easing = emphasizedEasing)
    fun <T> long(): TweenSpec<T> = tween(LONG_MS, easing = emphasizedEasing)
}
