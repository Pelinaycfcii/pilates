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
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background)
            .statusBarsPadding()      // saat/pil çubuğunun altında kalmasın
            .navigationBarsPadding()  // alt gezinme çubuğunun altında kalmasın
            .imePadding()             // klavye açılınca içerik yukarı kalksın
            .padding(horizontal = CoreCalmSpacing.lg)
    ) {
        // ---- Üst çubuk: geri oku + ilerleme (2. adım) ----
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(
                    painter = painterResource(R.drawable.round_arrow_back_24),
                    contentDescription = stringResource(R.string.back),
                    tint = CoreCalmColors.TextPrimary
                )
            }
            StepProgressBar(
                totalSteps = 4,
                currentStep = 2,
                modifier = Modifier.weight(1f)
            )
            // Sağda geri oku kadar boşluk: çubuk ortada dursun
            Spacer(Modifier.width(CoreCalmSize.MinTouchTarget))
        }

        Spacer(Modifier.height(CoreCalmSpacing.xl))


        Text(

            text = stringResource(R.string.height_title, firstName),
            style = MaterialTheme.typography.displaySmall,
            color = CoreCalmColors.TextPrimary
        )
        Spacer(Modifier.height(CoreCalmSpacing.sm))
        Text(
            text = stringResource(R.string.height_helper),
            style = MaterialTheme.typography.bodyLarge,
            color = CoreCalmColors.TextSecondary
        )

        Spacer(Modifier.height(CoreCalmSpacing.xxl))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = heightCm.toString(),
                style = CoreCalmTextStyles.Timer,
                color = CoreCalmColors.TextPrimary
            )
            Spacer(Modifier.width(CoreCalmSpacing.xs))
            Text(
                text = stringResource(R.string.unit_cm),
                style = MaterialTheme.typography.titleMedium,
                color = CoreCalmColors.TextSecondary,
                modifier = Modifier.padding(bottom = CoreCalmSpacing.sm)
            )
        }


        Slider(
            value = heightCm.toFloat(),
            onValueChange = { onHeightChange(it.roundToInt()) },
            valueRange = 140f..210f,
            colors = SliderDefaults.colors(
                thumbColor = CoreCalmColors.Secondary,
                activeTrackColor = CoreCalmColors.Primary,
                inactiveTrackColor = CoreCalmColors.SurfaceContainer
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("140", style = MaterialTheme.typography.bodyMedium, color = CoreCalmColors.TextSecondary)
            Text("210", style = MaterialTheme.typography.bodyMedium, color = CoreCalmColors.TextSecondary)
        }

        Spacer(Modifier.height(CoreCalmSpacing.xxl))


        OutlinedTextField(
            value = birthdayYearText,
            onValueChange = onBirthYearChange,
            label = { Text(stringResource(R.string.birth_year)) },
            singleLine = true,
            isError = showBirthYearError,
            supportingText = {

                if (showBirthYearError) Text(stringResource(R.string.birth_year_error))
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            shape = RoundedCornerShape(CoreCalmRadius.md),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = CoreCalmColors.Primary,
                unfocusedBorderColor = CoreCalmColors.OutlineVariant,
                focusedContainerColor = CoreCalmColors.SurfaceElevated,
                unfocusedContainerColor = CoreCalmColors.SurfaceElevated,
                focusedLabelColor = CoreCalmColors.Secondary,
                cursorColor = CoreCalmColors.Secondary
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Butonu en alta iten esnek boşluk
        Spacer(Modifier.weight(1f))

        // ---- Continue butonu ----
        Button(
            onClick = onContinue,
            enabled = isContinueEnabled,
            colors = ButtonDefaults.buttonColors(
                disabledContainerColor = CoreCalmColors.Disabled,   // pasifken zemin: soluk lacivert
                disabledContentColor = CoreCalmColors.TextOnDark
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(CoreCalmSize.ButtonHeight)
        ) {
            Text(text = stringResource(R.string.continue_label))
        }
        Spacer(Modifier.height(CoreCalmSpacing.lg))
    }
}



// ---- İki önizleme: boş hali ve hatalı yıl girilmiş hali ----

@Preview(name = "Boş", showBackground = true, showSystemUi = true)
@Composable
private fun HeightScreenPreview() {
    CoreCalmTheme {
        HeightScreen(
            firstName = "Elif",
            heightCm = 165,
            birthdayYearText = "",
            showBirthYearError = false,
            isContinueEnabled = false,
            onHeightChange = {},
            onBirthYearChange = {},
            onBack = {},
            onContinue = {}
        )
    }
}

@Preview(name = "Hatalı yıl", showBackground = true, showSystemUi = true)
@Composable
private fun HeightScreenErrorPreview() {
    CoreCalmTheme {
        HeightScreen(
            firstName = "Elif",
            heightCm = 172,
            birthdayYearText = "1850",
            showBirthYearError = true,
            isContinueEnabled = false,
            onHeightChange = {},
            onBirthYearChange = {},
            onBack = {},
            onContinue = {}
        )
    }
}