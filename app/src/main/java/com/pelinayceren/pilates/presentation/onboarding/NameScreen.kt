package com.pelinayceren.pilates.presentation.onboarding

import androidx.compose.foundation.background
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.core.components.StepProgressBar
import com.pelinayceren.pilates.core.theme.CoreCalmColors
import com.pelinayceren.pilates.core.theme.CoreCalmRadius
import com.pelinayceren.pilates.core.theme.CoreCalmSize
import com.pelinayceren.pilates.core.theme.CoreCalmSpacing
import com.pelinayceren.pilates.core.theme.CoreCalmTheme

/**
 * Onboarding 2: Ad Soyad ekranı.
 * Bu ekran SADECE GÖSTERİR. Bilgileri tutmaz; hepsi OnboardingViewModel'de.
 */
@Composable
fun NameScreen(
    firstName: String,                        // gösterilecek ad (ViewModel'den gelir)
    lastName: String,                         // gösterilecek soyad (ViewModel'den gelir)
    onFirstNameChange: (String) -> Unit,      // "kullanıcı ad yazdı" haberi
    onLastNameChange: (String) -> Unit,       // "kullanıcı soyad yazdı" haberi
    isContinueEnabled: Boolean,               // buton aktif mi? (ViewModel karar verir)
    onBack: () -> Unit,                       // geri okuna basıldı
    onContinue: () -> Unit,                   // Continue'ya basıldı
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background)
            .statusBarsPadding()      // saat/pil çubuğunun altında kalmasın
            .navigationBarsPadding()  // alt gezinme çubuğunun altında kalmasın
            .imePadding()             // klavye açılınca içerik yukarı kalksın
            .padding(horizontal = CoreCalmSpacing.lg)
    ) {
        // ---- Üst çubuk: geri oku + ilerleme ----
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
                currentStep = 1,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(CoreCalmSize.MinTouchTarget))
        }

        Spacer(Modifier.height(CoreCalmSpacing.xl))

        // ---- Başlık ve açıklama ----
        Text(
            text = stringResource(R.string.name_title),
            style = MaterialTheme.typography.displaySmall,
            color = CoreCalmColors.TextPrimary
        )
        Spacer(Modifier.height(CoreCalmSpacing.sm))
        Text(
            text = stringResource(R.string.name_helper),
            style = MaterialTheme.typography.bodyLarge,
            color = CoreCalmColors.TextSecondary
        )

        Spacer(Modifier.height(CoreCalmSpacing.xxl))

        // ---- Yazı alanları ----
        NameField(
            value = firstName,
            onValueChange = onFirstNameChange,
            label = stringResource(R.string.first_name),
            imeAction = ImeAction.Next
        )
        Spacer(Modifier.height(CoreCalmSpacing.md))
        NameField(
            value = lastName,
            onValueChange = onLastNameChange,
            label = stringResource(R.string.last_name),
            imeAction = ImeAction.Done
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

/** Tek bir yazı alanı. İki alan aynı göründüğü için bir kere tanımlıyoruz. */
@Composable
private fun NameField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    imeAction: ImeAction
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        shape = RoundedCornerShape(CoreCalmRadius.md),
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Words,
            imeAction = imeAction
        ),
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
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun NameScreenPreview() {
    CoreCalmTheme {
        NameScreen(
            firstName = "Elif",
            lastName = "",
            onFirstNameChange = {},
            onLastNameChange = {},
            isContinueEnabled = true,
            onBack = {},
            onContinue = {}
        )
    }
}