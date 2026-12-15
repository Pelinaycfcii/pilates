package com.pelinayceren.pilates.presentation.onboarding.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.pelinayceren.pilates.ui.theme.CoreCalmColors
import com.pelinayceren.pilates.ui.theme.CoreCalmSpacing

/** Onboarding üst çubuğu: ilk currentStep parça dolu, kalanlar boş. */
@Composable
fun StepProgressBar(
    totalSteps: Int,
    currentStep: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(CoreCalmSpacing.xxs)
    ) {
        repeat(totalSteps) { index ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(CoreCalmSpacing.xxs)
                    .clip(CircleShape)
                    .background(
                        if (index < currentStep) CoreCalmColors.Primary
                        else CoreCalmColors.SurfaceContainer
                    )
            )
        }
    }
}