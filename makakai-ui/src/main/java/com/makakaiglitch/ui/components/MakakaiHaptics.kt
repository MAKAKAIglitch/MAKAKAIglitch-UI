package com.makakaiglitch.ui.components

import android.view.HapticFeedbackConstants
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalView

/**
 * Uses Android's system click haptic, respecting the device's haptic settings.
 * No vibrator permission or direct vibrator service is required.
 */
@Composable
internal fun rememberMakakaiHapticFeedback(): () -> Unit {
    val view = LocalView.current
    return remember(view) {
        {
            view.performHapticFeedback(HapticFeedbackConstants.CONTEXT_CLICK)
            Unit
        }
    }
}
