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
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = current,
                        onValueChange = { current = it },
                        label = { Text("Mevcut kilo") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = goal,
                        onValueChange = { goal = it },
                        label = { Text("Hedef kilo") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = height,
                        onValueChange = { height = it },
                        label = { Text("Boy") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            onSaveProfile(name.trim(), current.trim(), goal.trim(), height.trim())
                            onDismiss()
                        },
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
                Triple("28 Günde Sıkı Karın", "Başlangıç • Haftada 5 gün", "5/28 gün" to (5f / 28f)),
                Triple("Duvar Pilatesi Temel", "Tüm seviyeler • Haftada 4 gün", "2/21 gün" to (2f / 21f)),
                Triple("Duruş ve Esneklik", "Rahatlatıcı • Haftada 3 gün", "1/14 gün" to (1f / 14f))
            )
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
                    plans.forEach { (title, subtitle, progress) ->
                        val selected = uiState.activePlanTitle == title
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectPlan(title, subtitle, progress.first, progress.second)
                                    onDismiss()
                                }
                                .padding(vertical = CoreCalmSpacing.xs),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = selected, onClick = null)
                            Column(modifier = Modifier.padding(start = CoreCalmSpacing.xs)) {
                                Text(title, fontWeight = FontWeight.SemiBold, color = CoreCalmColors.TextPrimary)
                                Text(subtitle, color = CoreCalmColors.TextSecondary)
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