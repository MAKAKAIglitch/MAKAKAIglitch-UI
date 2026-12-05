package com.makakaiglitch.ui.motion

import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring

/**
 * Shared motion defaults for the Makakai UI system.
 *
 * The defaults favor a responsive, slightly bouncy feel without making
 * routine settings navigation sluggish.
 */
object MakakaiMotion {
    const val FastDurationMillis = 160
    const val StandardDurationMillis = 280
    const val EmphasizedDurationMillis = 420

    fun <T> spatial() = spring<T>(
        dampingRatio = 0.82f,
        stiffness = Spring.StiffnessMediumLow
    )

    fun <T> responsive() = spring<T>(
        dampingRatio = 0.9f,
        stiffness = Spring.StiffnessMedium
    )

    fun <T> expressive() = spring<T>(
        dampingRatio = 0.72f,
        stiffness = Spring.StiffnessLow
    )

    /** Returns an immediate snap when the host app disables motion. */
    fun <T> spec(
        animationsEnabled: Boolean,
        animated: FiniteAnimationSpec<T>
    ): FiniteAnimationSpec<T> = if (animationsEnabled) animated else snap()
}
