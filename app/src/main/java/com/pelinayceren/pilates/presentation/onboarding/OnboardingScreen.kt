package com.pelinayceren.pilates.presentation.onboarding

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.core.CoreCalmColors
import com.pelinayceren.pilates.core.CoreCalmRadius
import com.pelinayceren.pilates.core.CoreCalmSize
import com.pelinayceren.pilates.core.CoreCalmSpacing
import com.pelinayceren.pilates.core.CoreCalmTheme

@Composable
fun OnboardingScreen(
    onGetStarted: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = hiltViewModel<OnboardingViewModel>()
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background)
    ) {
        /*Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.03f)
                .clip(
                    RoundedCornerShape(
                        bottomStart = CoreCalmRadius.xl,
                        bottomEnd = CoreCalmRadius.xl,
                    )

                )
                .background(CoreCalmColors.SurfaceContainer)

        )*/
        Image(
            painter = painterResource(R.drawable.onboarding_welcome),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
                .clip(
                    RoundedCornerShape(
                        bottomStart = CoreCalmRadius.xl,
                        bottomEnd = CoreCalmRadius.xl
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .navigationBarsPadding()
                .padding(horizontal = CoreCalmSpacing.lg)
                .padding(top = CoreCalmSpacing.xl, bottom = CoreCalmSpacing.lg)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                /* Box(
                     modifier = Modifier
                         .size(CoreCalmSpacing.xl)
                         .clip(CircleShape)
                         .background(CoreCalmColors.Secondary)
                 )*/
                /*Text(
                    text = stringResource(R.string.brand_name),
                    style = MaterialTheme.typography.titleMedium,
                    color = CoreCalmColors.TextPrimary
                )*/
            }
            Spacer(Modifier.height(CoreCalmSpacing.sm))
            Text(
                text = stringResource(R.string.brand_name),
                style = MaterialTheme.typography.bodyLarge,
                color = CoreCalmColors.TextPrimary
            )
            Spacer(Modifier.height(CoreCalmSpacing.md))
            Text(
                text = stringResource(R.string.welcome_subtitletwo),
                style = MaterialTheme.typography.headlineMedium,
                color = CoreCalmColors.TextSecondary
            )
            Spacer(Modifier.height(CoreCalmSpacing.sm))
            Text(
                text = stringResource(R.string.welcome_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = CoreCalmColors.TextSecondary
            )

            Spacer(Modifier.height(CoreCalmSpacing.sm))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(CoreCalmSpacing.md),
                verticalArrangement = Arrangement.spacedBy(CoreCalmSpacing.md)
            ) {
                FeatureItem(
                    icon = R.drawable.auto_awesome,
                    text = stringResource(R.string.feature_no_equipment)
                )
                FeatureItem(
                    icon = R.drawable.favorite_border,
                    text = stringResource(R.string.feature_beginner)
                )
                FeatureItem(
                    icon = R.drawable.self_improvement,
                    text = stringResource(R.string.feature_personal_plan)
                )
            }
            // Kalan boşluğun tamamını kaplar ve butonu en alta iter
            Spacer(Modifier.weight(1f))

            Button(
                onClick = onGetStarted,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(CoreCalmSize.ButtonHeight)
            ) {
                Text(text = stringResource(R.string.get_started))
            }
        }

    }

}

@Composable
private fun FeatureItem(
    @DrawableRes icon: Int,
    text: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null, // yanındaki yazı zaten anlatıyor
            tint = CoreCalmColors.Secondary,
            modifier = Modifier.size(CoreCalmSize.IconSmall)
        )
        Spacer(Modifier.width(CoreCalmSpacing.xs))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = CoreCalmColors.TextPrimary
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun OnboardingScreenPrewiew() {
    CoreCalmTheme {
        OnboardingScreen(onGetStarted = {})
    }
}