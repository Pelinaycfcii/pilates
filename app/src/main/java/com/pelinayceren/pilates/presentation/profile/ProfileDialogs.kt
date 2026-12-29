package com.pelinayceren.pilates.presentation.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import com.pelinayceren.pilates.core.theme.CoreCalmColors
import com.pelinayceren.pilates.core.theme.CoreCalmSpacing

sealed interface ProfileOverlay {
    data object EditProfile : ProfileOverlay
    data object ChangePlan : ProfileOverlay
    data object Reminders : ProfileOverlay
    data object HelpFaq : ProfileOverlay
    data object PrivacyPolicy : ProfileOverlay
    data object LogoutConfirm : ProfileOverlay
}

private data class PlanOption(
    val title: String,
    val subtitle: String,
    val progressText: String,
    val fraction: Float,
    val legacyProgressTokens: Set<String> = emptySet()
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileOverlayHost(
    overlay: ProfileOverlay?,
    uiState: ProfileUiState,
    onDismiss: () -> Unit,
    onSaveProfile: (name: String, currentWeight: String, goalWeight: String, height: String) -> Unit,
    onSelectPlan: (title: String, subtitle: String, progressText: String, fraction: Float) -> Unit,
    onSelectReminder: (String) -> Unit,
    onConfirmLogout: () -> Unit
) {
    if (overlay == null) return

    when (overlay) {
        ProfileOverlay.EditProfile -> {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            var name by remember(uiState.fullName) { mutableStateOf(uiState.fullName) }
            var current by remember(uiState.currentWeightText) { mutableStateOf(uiState.currentWeightText) }
            var goal by remember(uiState.goalWeightText) { mutableStateOf(uiState.goalWeightText) }
            var height by remember(uiState.heightText) { mutableStateOf(uiState.heightText) }

            val trimmedName = name.trim()
            val trimmedCurrent = current.trim()
            val trimmedGoal = goal.trim()
            val trimmedHeight = height.trim()

            val currentValid = trimmedCurrent.replace(',', '.').toFloatOrNull()?.let { it > 0f } == true
            val goalValid = trimmedGoal.replace(',', '.').toFloatOrNull()?.let { it > 0f } == true
            val heightValid = trimmedHeight.replace(',', '.').toFloatOrNull()?.let { it > 0f } == true
            val isFormValid = trimmedName.isNotBlank() && currentValid && goalValid && heightValid

            val validationError = when {
                trimmedName.isBlank() -> "Ad soyad boş bırakılamaz."
                !currentValid || !goalValid || !heightValid -> "Kilo ve boy için geçerli pozitif sayı gir."
                else -> null
            }

            ModalBottomSheet(
                onDismissRequest = onDismiss,
                sheetState = sheetState,
                containerColor = CoreCalmColors.SurfaceElevated
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = CoreCalmSpacing.md, vertical = CoreCalmSpacing.sm),
                    verticalArrangement = Arrangement.spacedBy(CoreCalmSpacing.sm)
                ) {
                    Text(
                        text = "Profili düzenle",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CoreCalmColors.TextPrimary
                    )
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Ad Soyad") },
                        singleLine = true,
                        isError = trimmedName.isBlank(),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = current,
                        onValueChange = { current = it },
                        label = { Text("Mevcut kilo") },
                        singleLine = true,
                        isError = !currentValid,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = goal,
                        onValueChange = { goal = it },
                        label = { Text("Hedef kilo") },
                        singleLine = true,
                        isError = !goalValid,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = height,
                        onValueChange = { height = it },
                        label = { Text("Boy") },
                        singleLine = true,
                        isError = !heightValid,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (validationError != null) {
                        Text(
                            text = validationError,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CoreCalmColors.Error
                        )
                    }

                    Button(
                        onClick = {
                            onSaveProfile(trimmedName, trimmedCurrent, trimmedGoal, trimmedHeight)
                            onDismiss()
                        },
                        enabled = isFormValid,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = CoreCalmColors.Accent)
                    ) {
                        Text("Kaydet", color = CoreCalmColors.TextOnDark)
                    }
                    Spacer(modifier = Modifier.height(CoreCalmSpacing.md))
                }
            }
        }

        ProfileOverlay.ChangePlan -> {
            val plans = listOf(
                PlanOption(
                    title = "28 Günde Sıkı Karın",
                    subtitle = "Başlangıç • Haftada 5 gün",
                    progressText = "5/28 gün",
                    fraction = 5f / 28f,
                    legacyProgressTokens = setOf("5/28 days", "5/28 gün")
                ),
                PlanOption(
                    title = "Duvar Pilatesi Temel",
                    subtitle = "Tüm seviyeler • Haftada 4 gün",
                    progressText = "2/21 gün",
                    fraction = 2f / 21f,
                    legacyProgressTokens = setOf("2/21 days", "2/21 gün")
                ),
                PlanOption(
                    title = "Duruş ve Esneklik",
                    subtitle = "Rahatlatıcı • Haftada 3 gün",
                    progressText = "1/14 gün",
                    fraction = 1f / 14f,
                    legacyProgressTokens = setOf("1/14 days", "1/14 gün")
                )
            )

            val matchedByTitle = plans.firstOrNull { it.title == uiState.activePlanTitle }
            val effectiveSelectedTitle = matchedByTitle?.title
                ?: plans.firstOrNull { uiState.planProgressText in it.legacyProgressTokens }?.title
                ?: plans.first().title

            ModalBottomSheet(
                onDismissRequest = onDismiss,
                containerColor = CoreCalmColors.SurfaceElevated
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = CoreCalmSpacing.md, vertical = CoreCalmSpacing.sm),
                    verticalArrangement = Arrangement.spacedBy(CoreCalmSpacing.xs)
                ) {
                    Text(
                        text = "Plan seç",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CoreCalmColors.TextPrimary
                    )
                    plans.forEach { plan ->
                        val selected = effectiveSelectedTitle == plan.title
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectPlan(plan.title, plan.subtitle, plan.progressText, plan.fraction)
                                    onDismiss()
                                }
                                .padding(vertical = CoreCalmSpacing.xs),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = selected, onClick = null)
                            Column(modifier = Modifier.padding(start = CoreCalmSpacing.xs)) {
                                Text(plan.title, fontWeight = FontWeight.SemiBold, color = CoreCalmColors.TextPrimary)
                                Text(plan.subtitle, color = CoreCalmColors.TextSecondary)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(CoreCalmSpacing.md))
                }
            }
        }

        ProfileOverlay.Reminders -> {
            val schedules = listOf("Pzt-Cum, 08:00", "Pzt-Cum, 19:30", "Her gün, 08:30", "Kapalı")
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                containerColor = CoreCalmColors.SurfaceElevated
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = CoreCalmSpacing.md, vertical = CoreCalmSpacing.sm),
                    verticalArrangement = Arrangement.spacedBy(CoreCalmSpacing.xs)
                ) {
                    Text(
                        text = "Hatırlatıcı zamanı",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CoreCalmColors.TextPrimary
                    )
                    schedules.forEach { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectReminder(item)
                                    onDismiss()
                                }
                                .padding(vertical = CoreCalmSpacing.xs),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = uiState.remindersScheduleText == item, onClick = null)
                            Text(item, color = CoreCalmColors.TextPrimary, modifier = Modifier.padding(start = CoreCalmSpacing.xs))
                        }
                    }
                    Spacer(modifier = Modifier.height(CoreCalmSpacing.md))
                }
            }
        }

        ProfileOverlay.HelpFaq -> {
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                containerColor = CoreCalmColors.SurfaceElevated
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = CoreCalmSpacing.md, vertical = CoreCalmSpacing.sm),
                    verticalArrangement = Arrangement.spacedBy(CoreCalmSpacing.sm)
                ) {
                    Text(
                        text = "Yardım ve SSS",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CoreCalmColors.TextPrimary
                    )
                    Text("• Dinlenme ve geri sayım süreleri: Satıra dokunarak sıradaki süreye geçebilirsin.", color = CoreCalmColors.TextSecondary)
                    Text("• Birimler: Genel bölümünden kg/cm ve lb/ft arasında geçiş yapabilirsin.", color = CoreCalmColors.TextSecondary)
                    Text("• Sesli yönlendirme: Antrenman sırasında anahtarla açıp kapatabilirsin.", color = CoreCalmColors.TextSecondary)
                    Spacer(modifier = Modifier.height(CoreCalmSpacing.md))
                }
            }
        }

        ProfileOverlay.PrivacyPolicy -> {
            AlertDialog(
                onDismissRequest = onDismiss,
                containerColor = CoreCalmColors.SurfaceElevated,
                title = { Text("Gizlilik politikası", color = CoreCalmColors.TextPrimary) },
                text = {
                    Text(
                        "Profil, kilo, boy ve antrenman tercihlerin yalnızca cihazında tutulur; üçüncü taraflarla paylaşılmaz.",
                        color = CoreCalmColors.TextSecondary
                    )
                },
                confirmButton = {
                    TextButton(onClick = onDismiss) {
                        Text("Tamam", color = CoreCalmColors.TextPrimary)
                    }
                }
            )
        }

        ProfileOverlay.LogoutConfirm -> {
            AlertDialog(
                onDismissRequest = onDismiss,
                containerColor = CoreCalmColors.SurfaceElevated,
                title = { Text("Çıkış yap", color = CoreCalmColors.TextPrimary) },
                text = { Text("Hesabından çıkış yapmak istediğine emin misin?", color = CoreCalmColors.TextSecondary) },
                confirmButton = {
                    TextButton(
                        onClick = {
                            onDismiss()
                            onConfirmLogout()
                        }
                    ) {
                        Text("Çıkış yap", color = CoreCalmColors.Error)
                    }
                },
                dismissButton = {
                    TextButton(onClick = onDismiss) {
                        Text("İptal", color = CoreCalmColors.TextPrimary)
                    }
                }
            )
        }
    }
}