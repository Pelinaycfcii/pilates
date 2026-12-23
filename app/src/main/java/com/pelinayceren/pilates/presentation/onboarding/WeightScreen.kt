package com.pelinayceren.pilates.presentation.onboarding



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.core.components.StepProgressBar
import com.pelinayceren.pilates.core.theme.CoreCalmColors
import com.pelinayceren.pilates.core.theme.CoreCalmRadius
import com.pelinayceren.pilates.core.theme.CoreCalmSize
import com.pelinayceren.pilates.core.theme.CoreCalmSpacing
import com.pelinayceren.pilates.core.theme.CoreCalmTextStyles
import com.pelinayceren.pilates.core.theme.CoreCalmTheme

/**
 * Onboarding 4: Kilo ve Hedef Kilo ekranı.
 * Bu ekran SADECE GÖSTERİR. Bilgileri tutmaz; hepsi OnboardingViewModel'de.
 */
@Composable
fun WeightScreen(
    weightKg: Float,                        // gösterilecek mevcut kilo
    goalWeightKg: Float,                    // gösterilecek hedef kilo
    isContinueEnabled: Boolean,             // buton aktif mi?
    onWeightChange: (Float) -> Unit,        // "mevcut kilo değişti" haberi
    onGoalWeightChange: (Float) -> Unit,    // "hedef kilo değişti" haberi
    onBack: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = CoreCalmSpacing.lg)
        // Bu ekranda klavye açılmadığı için imePadding() gerekmiyor
    ) {
        // ---- Üst çubuk: geri oku + ilerleme (3. adım) ----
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
                currentStep = 3,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(CoreCalmSize.MinTouchTarget))
        }

        Spacer(Modifier.height(CoreCalmSpacing.xl))

        // ---- Başlık ve açıklama ----
        Text(
            text = stringResource(R.string.weight_title),
            style = MaterialTheme.typography.displaySmall,
            color = CoreCalmColors.TextPrimary
        )
        Spacer(Modifier.height(CoreCalmSpacing.sm))
        Text(
            text = stringResource(R.string.weight_helper),
            style = MaterialTheme.typography.bodyLarge,
            color = CoreCalmColors.TextSecondary
        )

        Spacer(Modifier.height(CoreCalmSpacing.xxl))

        // ---- Mevcut kilo: büyük gösterge ----
        WeightPicker(
            label = stringResource(R.string.current_weight),
            value = weightKg,
            onValueChange = onWeightChange,
            numberStyle = CoreCalmTextStyles.Timer          // büyük rakamlar (48)
        )

        Spacer(Modifier.height(CoreCalmSpacing.xl))

        // ---- Hedef kilo: daha küçük gösterge ----
        WeightPicker(
            label = stringResource(R.string.goal_weight),
            value = goalWeightKg,
            onValueChange = onGoalWeightChange,
            numberStyle = CoreCalmTextStyles.Stat           // orta boy rakamlar (22)
        )

        Spacer(Modifier.height(CoreCalmSpacing.lg))

        // ---- Bilgi notu: sağlıklı hız ----
        Text(
            text = stringResource(R.string.weight_tip),
            style = MaterialTheme.typography.bodyMedium,
            color = CoreCalmColors.Secondary,
            modifier = Modifier
                .fillMaxWidth()
                .background(CoreCalmColors.PrimarySoft, RoundedCornerShape(CoreCalmRadius.md))
                .padding(CoreCalmSpacing.md)
        )

        // Butonu en alta iten esnek boşluk
        Spacer(Modifier.weight(1f))

        // ---- Continue butonu ----
        Button(
            onClick = onContinue,
            enabled = isContinueEnabled,
            colors = ButtonDefaults.buttonColors(
                disabledContainerColor = CoreCalmColors.Disabled,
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

/**
 * Bir kilo seçici: küçük başlık + "58.4 kg" göstergesi + kaydırıcı.
 * Mevcut kilo ve hedef kilo aynı göründüğü için bir kere tanımlıyoruz.
 */
@Composable
private fun WeightPicker(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    numberStyle: TextStyle
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Küçük başlık: "Current weight" / "Goal weight"
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = CoreCalmColors.TextSecondary
        )

        Spacer(Modifier.height(CoreCalmSpacing.xs))

        // Sayı + birim: "58.4 kg"
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                // Her zaman tek ondalık göster: 60 → "60.0", 58.43 → "58.4"
                text = "%.1f".format(value),
                style = numberStyle,
                color = CoreCalmColors.TextPrimary
            )
            Spacer(Modifier.width(CoreCalmSpacing.xs))
            Text(
                text = stringResource(R.string.unit_kg),
                style = MaterialTheme.typography.titleMedium,
                color = CoreCalmColors.TextSecondary,
                modifier = Modifier.padding(bottom = CoreCalmSpacing.xs)
            )
        }

        // Kaydırıcı: 35–200 kg
        Slider(
            value = value,
            onValueChange = onValueChange,   // ViewModel 0.1'e yuvarlıyor
            valueRange = 35f..200f,
            colors = SliderDefaults.colors(
                thumbColor = CoreCalmColors.Secondary,
                activeTrackColor = CoreCalmColors.Primary,
                inactiveTrackColor = CoreCalmColors.SurfaceContainer
            )
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun WeightScreenPreview() {
    CoreCalmTheme {
        WeightScreen(
            weightKg = 58.4f,
            goalWeightKg = 55f,
            isContinueEnabled = true,
            onWeightChange = {},
            onGoalWeightChange = {},
            onBack = {},
            onContinue = {}
        )
    }
}