package com.pelinayceren.pilates.presentation.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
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
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.core.theme.CoreCalmColors
import com.pelinayceren.pilates.core.theme.CoreCalmRadius
import com.pelinayceren.pilates.core.theme.CoreCalmSize
import com.pelinayceren.pilates.core.theme.CoreCalmSpacing
import com.pelinayceren.pilates.core.theme.CoreCalmTextStyles
import com.pelinayceren.pilates.core.theme.CoreCalmTheme
import com.pelinayceren.pilates.core.components.StepProgressBar
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import kotlin.math.roundToInt


@Composable
fun HeightScreen(
    firstName: String,
    heightCm: Int,
    birthDateMillis: Long?,                     // seçilen doğum tarihi (null: seçilmedi)
    isContinueEnabled: Boolean,
    onHeightChange: (Int) -> Unit,
    onBirthDateSelected: (Long?) -> Unit,       // "kullanıcı takvimden tarih seçti" haberi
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
        // Klavye artık açılmadığı için imePadding() gerekmiyor
    ) {
        // ---- Üst çubuk ----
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
            Spacer(Modifier.width(CoreCalmSize.MinTouchTarget))
        }

        Spacer(Modifier.height(CoreCalmSpacing.xl))

        // ---- Başlık ve açıklama ----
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

        // ---- Büyük boy göstergesi ----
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

        // ---- Kaydırıcı: 140–210 cm ----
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

        // ---- Doğum tarihi: dokununca takvim açılır ----
        BirthDateField(
            birthDateMillis = birthDateMillis,
            onBirthDateSelected = onBirthDateSelected
        )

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
 * Doğum tarihi alanı. Klavyeyle yazılmaz; dokununca takvim penceresi açılır.
 */
@Composable
private fun BirthDateField(
    birthDateMillis: Long?,
    onBirthDateSelected: (Long?) -> Unit
) {
    // Takvim penceresi açık mı? Bu sadece GÖRÜNÜMLE ilgili geçici bir bilgi,
    // kullanıcının verisi değil. Bu yüzden ViewModel'de değil, burada tutuyoruz.
    var showPicker by remember { mutableStateOf(false) }

    // Seçilen tarihi "15.03.1998" şeklinde yazıya çevir
    val dateText = remember(birthDateMillis) {
        birthDateMillis?.let { formatBirthDate(it) } ?: ""
    }

    OutlinedTextField(
        value = dateText,
        onValueChange = { },               // klavyeyle değiştirilemez
        readOnly = true,                   // klavye açılmasın
        label = { Text(stringResource(R.string.birth_date)) },
        placeholder = { Text(stringResource(R.string.birth_date_placeholder)) },
        trailingIcon = {
            Icon(
                painter = painterResource(R.drawable.calendar_today),
                contentDescription = stringResource(R.string.select_date),
                tint = CoreCalmColors.Secondary
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(CoreCalmRadius.md),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = CoreCalmColors.Primary,
            unfocusedBorderColor = CoreCalmColors.OutlineVariant,
            focusedContainerColor = CoreCalmColors.SurfaceElevated,
            unfocusedContainerColor = CoreCalmColors.SurfaceElevated,
            focusedLabelColor = CoreCalmColors.Secondary
        ),
        modifier = Modifier
            .fillMaxWidth()
            // Yazı alanları normal tıklamayı kendileri yakalıyor, Modifier.clickable çalışmıyor.
            // Dokunmayı yazı alanından ÖNCE yakalayıp takvimi açıyoruz.
            .pointerInput(Unit) {
                awaitEachGesture {
                    awaitFirstDown(pass = PointerEventPass.Initial)
                    val up = waitForUpOrCancellation(pass = PointerEventPass.Initial)
                    if (up != null) showPicker = true
                }
            }
    )

    if (showPicker) {
        BirthDatePickerDialog(
            initialSelectedDateMillis = birthDateMillis,
            onDateSelected = onBirthDateSelected,
            onDismiss = { showPicker = false }
        )
    }
}

/**
 * Ekranın ortasında açılan takvim penceresi.
 * Sadece 13–100 yaş aralığındaki tarihler seçilebilir.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BirthDatePickerDialog(
    initialSelectedDateMillis: Long?,
    onDateSelected: (Long?) -> Unit,
    onDismiss: () -> Unit
) {
    val today = remember { LocalDate.now() }
    val oldestAllowed = today.minusYears(100)      // en fazla 100 yaş
    val youngestAllowed = today.minusYears(13)     // en az 13 yaş

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialSelectedDateMillis,
        // Takvim bugünden değil, 25 yıl önceden açılsın: kullanıcı yıllarca geri kaydırmasın
        initialDisplayedMonthMillis = initialSelectedDateMillis
            ?: today.minusYears(25).toEpochMillisUtc(),
        yearRange = oldestAllowed.year..youngestAllowed.year,
        selectableDates = object : SelectableDates {
            // Aralık dışındaki günler soluk görünür ve seçilemez
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                val date = utcTimeMillis.toLocalDateUtc()
                return !date.isBefore(oldestAllowed) && !date.isAfter(youngestAllowed)
            }

            override fun isSelectableYear(year: Int): Boolean =
                year in oldestAllowed.year..youngestAllowed.year
        }
    )

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    onDateSelected(datePickerState.selectedDateMillis)   // ViewModel'e haber ver
                    onDismiss()                                          // pencereyi kapat
                },
                enabled = datePickerState.selectedDateMillis != null     // gün seçilmeden OK basılmasın
            ) {
                Text(stringResource(R.string.ok))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        },
        colors = DatePickerDefaults.colors(containerColor = CoreCalmColors.SurfaceElevated)
    ) {
        DatePicker(
            state = datePickerState,
            colors = DatePickerDefaults.colors(containerColor = CoreCalmColors.SurfaceElevated)
        )
    }
}

// ---- Tarih yardımcıları ----
// Takvim tarihleri UTC'ye göre gece yarısı olarak verir. Hep UTC'de çeviriyoruz ki gün kaymasın.

private fun Long.toLocalDateUtc(): LocalDate =
    Instant.ofEpochMilli(this).atZone(ZoneOffset.UTC).toLocalDate()

private fun LocalDate.toEpochMillisUtc(): Long =
    atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()

private fun formatBirthDate(millis: Long): String =
    millis.toLocalDateUtc().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HeightScreenPreview() {
    CoreCalmTheme {
        HeightScreen(
            firstName = "Elif",
            heightCm = 165,
            birthDateMillis = null,
            isContinueEnabled = false,
            onHeightChange = {},
            onBirthDateSelected = {},
            onBack = {},
            onContinue = {}
        )
    }
}