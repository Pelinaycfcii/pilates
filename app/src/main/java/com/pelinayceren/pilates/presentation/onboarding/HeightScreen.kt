package com.pelinayceren.pilates.presentation.onboarding
import android.R.attr.contentDescription
import android.R.attr.tint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.core.CoreCalmColors
import com.pelinayceren.pilates.core.CoreCalmRadius
import com.pelinayceren.pilates.core.CoreCalmSize
import com.pelinayceren.pilates.core.CoreCalmSpacing
import com.pelinayceren.pilates.core.CoreCalmTextStyles
import com.pelinayceren.pilates.core.CoreCalmTheme
import com.pelinayceren.pilates.core.components.StepProgressBar
import java.time.Year
import kotlin.math.roundToInt

/**
 * Onboarding 3: Boy ve Doğum Yılı ekranı.
 * Bu ekran SADECE GÖSTERİR. Bilgileri tutmaz; hepsi OnboardingViewModel'de.
 */

@Composable
fun HeightScreen(
    firstName: String,
    heightCm: Int,
    birthdayYearText: String,
    showBirthYearError: Boolean,
    isContinueEnabled: Boolean,
    onHeightChange: (Int) -> Unit,
    onBirthYearChange: (String) -> Unit,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
){
    val uvm = OnboardingViewModel()
    Column(
        modifier= modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = CoreCalmSpacing.lg)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(
                painterResource(R.drawable.round_arrow_back_24),
                contentDescription = stringResource(R.string.back),
                tint = CoreCalmColors.TextPrimary
                )
            }
            StepProgressBar(
                totalSteps = 4,
                currentStep = 2,
                modifier= Modifier.weight(1f)

            )
            Spacer(Modifier.width(CoreCalmSize.MinTouchTarget))
        }
        Spacer(Modifier.height(CoreCalmSpacing.xl))
        Text(
            text = stringResource(R.string.first_name),
            style = MaterialTheme.typography.bodyLarge,
            color = CoreCalmColors.TextPrimary

        )
        Spacer(Modifier.height(CoreCalmSpacing.sm))
        Text(
            text = stringResource(R.string.height_helper),
            style = MaterialTheme.typography.bodyLarge,
            color = CoreCalmColors.TextSecondary
        )
        Spacer(Modifier.height(CoreCalmSpacing.xxl))

    }
}



