package com.pelinayceren.pilates.presentation.profile

import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.core.theme.CoreCalmColors
import com.pelinayceren.pilates.core.theme.CoreCalmRadius
import com.pelinayceren.pilates.core.theme.CoreCalmSize
import com.pelinayceren.pilates.core.theme.CoreCalmSpacing
import com.pelinayceren.pilates.core.theme.CoreCalmTheme

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel(),
    onSettingsClick: () -> Unit = {},
    onEditProfileClick: (() -> Unit)? = null,
    onChangePlanClick: (() -> Unit)? = null,
    onPremiumClick: () -> Unit = {},
    onRemindersClick: (() -> Unit)? = null,
    onHelpClick: (() -> Unit)? = null,
    onRateClick: (() -> Unit)? = null,
    onPrivacyClick: (() -> Unit)? = null,
    onLogoutClick: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    var activeOverlay by remember { mutableStateOf<ProfileOverlay?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(uiState.errorMessage) {
        val msg = uiState.errorMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        ProfileScreenContent(
            uiState = uiState,
            modifier = Modifier.fillMaxSize(),
            onSettingsClick = onSettingsClick,
            onEditProfileClick = onEditProfileClick ?: { activeOverlay = ProfileOverlay.EditProfile },
            onChangePlanClick = onChangePlanClick ?: { activeOverlay = ProfileOverlay.ChangePlan },
            onPremiumClick = onPremiumClick,
            onRemindersClick = onRemindersClick ?: { activeOverlay = ProfileOverlay.Reminders },
            onVoiceGuidanceChange = viewModel::toggleVoiceGuidance,
            onRestDurationClick = viewModel::cycleRestDuration,
            onCountdownClick = viewModel::cycleCountdown,
            onUnitsClick = viewModel::toggleUnits,
            onLanguageClick = viewModel::toggleLanguage,
            onHealthSyncChange = viewModel::toggleHealthSync,
            onHelpClick = onHelpClick ?: { activeOverlay = ProfileOverlay.HelpFaq },
            onRateClick = onRateClick ?: {
                Toast
                    .makeText(
                        context,
                        "Değerlendirme yakında Google Play'de aktif olacak.",
                        Toast.LENGTH_SHORT
                    )
                    .show()
            },
            onPrivacyClick = onPrivacyClick ?: {
                activeOverlay = ProfileOverlay.PrivacyPolicy
            },
            onLogoutClick = { activeOverlay = ProfileOverlay.LogoutConfirm }
        )

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = CoreCalmSpacing.md, vertical = CoreCalmSpacing.sm)
        )
    }

    ProfileOverlayHost(
        overlay = activeOverlay,
        uiState = uiState,
        onDismiss = { activeOverlay = null },
        onSaveProfile = viewModel::updateProfile,
        onSelectPlan = viewModel::selectPlan,
        onSelectReminder = viewModel::updateReminderSchedule,
        onConfirmLogout = onLogoutClick
    )
}

@Composable
private fun ProfileScreenContent(
    uiState: ProfileUiState,
    modifier: Modifier = Modifier,
    onSettingsClick: () -> Unit,
    onEditProfileClick: () -> Unit,
    onChangePlanClick: () -> Unit,
    onPremiumClick: () -> Unit,
    onRemindersClick: () -> Unit,
    onVoiceGuidanceChange: (Boolean) -> Unit,
    onRestDurationClick: () -> Unit,
    onCountdownClick: () -> Unit,
    onUnitsClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onHealthSyncChange: (Boolean) -> Unit,
    onHelpClick: () -> Unit,
    onRateClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background),
        contentPadding = PaddingValues(horizontal = CoreCalmSpacing.md, vertical = CoreCalmSpacing.sm),
        verticalArrangement = Arrangement.spacedBy(CoreCalmSpacing.sm)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.profile_title),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = CoreCalmColors.TextPrimary
                )

                Surface(
                    shape = CircleShape,
                    color = CoreCalmColors.SurfaceContainer
                ) {
                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_settings),
                            contentDescription = stringResource(R.string.settings_cd),
                            tint = CoreCalmColors.TextPrimary
                        )
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(CoreCalmRadius.xl),
                colors = CardDefaults.cardColors(containerColor = CoreCalmColors.SurfaceElevated),
                border = BorderStroke(CoreCalmSpacing.xxs / 4, CoreCalmColors.OutlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(CoreCalmSpacing.lg),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(CoreCalmSpacing.xs))

                    Text(
                        text = uiState.fullName.ifBlank { "Profil" },
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CoreCalmColors.TextPrimary
                    )

                    Spacer(modifier = Modifier.height(CoreCalmSpacing.xs))

                    Surface(
                        shape = RoundedCornerShape(CoreCalmRadius.pill),
                        color = CoreCalmColors.PrimarySoft,
                        modifier = Modifier.clickable(onClick = onEditProfileClick)
                    ) {
                        Text(
                            text = stringResource(R.string.edit_profile),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Medium,
                            color = CoreCalmColors.Secondary,
                            modifier = Modifier.padding(
                                horizontal = CoreCalmSpacing.sm,
                                vertical = CoreCalmSpacing.xxs
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(CoreCalmSpacing.md))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        MetricColumn(
                            value = uiState.currentWeightText,
                            label = stringResource(R.string.metric_current)
                        )
                        MetricColumn(
                            value = uiState.goalWeightText,
                            label = stringResource(R.string.metric_goal)
                        )
                        MetricColumn(
                            value = uiState.heightText,
                            label = stringResource(R.string.metric_height)
                        )
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(CoreCalmRadius.lg),
                colors = CardDefaults.cardColors(containerColor = CoreCalmColors.Secondary)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(CoreCalmSpacing.md)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = uiState.activePlanTitle.ifBlank { stringResource(R.string.change_plan) },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = CoreCalmColors.TextOnDark
                            )
                            Text(
                                text = uiState.activePlanSubtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CoreCalmColors.TextOnDark.copy(alpha = 0.8f)
                            )
                        }
                        Text(
                            text = stringResource(R.string.change_plan),
                            style = MaterialTheme.typography.labelSmall,
                            textDecoration = TextDecoration.Underline,
                            color = CoreCalmColors.TextOnDark.copy(alpha = 0.9f),
                            modifier = Modifier.clickable(onClick = onChangePlanClick)
                        )
                    }

                    Spacer(modifier = Modifier.height(CoreCalmSpacing.sm))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(CoreCalmSpacing.xxs + CoreCalmSpacing.xxs / 2)
                            .clip(RoundedCornerShape(CoreCalmRadius.pill))
                            .background(CoreCalmColors.Accent)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(uiState.planProgressFraction.coerceIn(0f, 1f))
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(CoreCalmRadius.pill))
                                .background(CoreCalmColors.Primary)
                        )
                    }

                    Spacer(modifier = Modifier.height(CoreCalmSpacing.xs))

                    Text(
                        text = uiState.planProgressText,
                        style = MaterialTheme.typography.labelSmall,
                        color = CoreCalmColors.TextOnDark.copy(alpha = 0.85f)
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onPremiumClick),
                shape = RoundedCornerShape(CoreCalmRadius.lg),
                colors = CardDefaults.cardColors(containerColor = CoreCalmColors.SurfaceContainer)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = CoreCalmSpacing.sm, vertical = CoreCalmSpacing.sm),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(CoreCalmRadius.sm),
                        color = CoreCalmColors.SurfaceElevated,
                        modifier = Modifier.size(CoreCalmSpacing.xxl)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_star_outline),
                                contentDescription = null,
                                tint = CoreCalmColors.TextPrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(CoreCalmSpacing.sm))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = uiState.premiumBannerTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = CoreCalmColors.TextPrimary
                        )
                        Text(
                            text = uiState.premiumBannerSubtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CoreCalmColors.TextSecondary
                        )
                    }

                    Icon(
                        painter = painterResource(id = R.drawable.ic_sagok),
                        contentDescription = null,
                        tint = CoreCalmColors.TextSecondary
                    )
                }
            }
        }

        item {
            SectionGroup(title = stringResource(R.string.section_workout)) {
                ActionRow(
                    iconRes = R.drawable.ic_bildirim,
                    title = stringResource(R.string.reminders_title),
                    subtitle = uiState.remindersScheduleText,
                    onClick = onRemindersClick
                )
                HorizontalDivider(color = CoreCalmColors.OutlineVariant)
                SwitchRow(
                    iconRes = R.drawable.ic_voice,
                    title = stringResource(R.string.voice_guidance_title),
                    checked = uiState.voiceGuidanceEnabled,
                    onCheckedChange = onVoiceGuidanceChange
                )
                HorizontalDivider(color = CoreCalmColors.OutlineVariant)
                ActionRow(
                    iconRes = R.drawable.ic_zaman,
                    title = stringResource(R.string.rest_duration_title),
                    trailingText = uiState.restDurationText,
                    onClick = onRestDurationClick
                )
                HorizontalDivider(color = CoreCalmColors.OutlineVariant)
                ActionRow(
                    iconRes = R.drawable.ic_countdown,
                    title = stringResource(R.string.countdown_title),
                    trailingText = uiState.countdownBeforeExerciseText,
                    onClick = onCountdownClick
                )
            }
        }

        item {
            SectionGroup(title = stringResource(R.string.section_general)) {
                ActionRow(
                    iconRes = R.drawable.ic_add,
                    title = stringResource(R.string.units_title),
                    trailingText = uiState.unitsText,
                    onClick = onUnitsClick
                )
                HorizontalDivider(color = CoreCalmColors.OutlineVariant)
                ActionRow(
                    iconRes = R.drawable.ic_language,
                    title = stringResource(R.string.language_title),
                    trailingText = uiState.languageText,
                    onClick = onLanguageClick
                )
                HorizontalDivider(color = CoreCalmColors.OutlineVariant)
                SwitchRow(
                    iconRes = R.drawable.ic_icibos_fav,
                    title = stringResource(R.string.health_sync_title),
                    checked = uiState.healthSyncEnabled,
                    onCheckedChange = onHealthSyncChange
                )
            }
        }

        item {
            SectionGroup(title = stringResource(R.string.section_support)) {
                ActionRow(
                    iconRes = R.drawable.ic_help,
                    title = stringResource(R.string.help_faq_title),
                    onClick = onHelpClick
                )
                HorizontalDivider(color = CoreCalmColors.OutlineVariant)
                ActionRow(
                    iconRes = R.drawable.ic_star_outline,
                    title = stringResource(R.string.rate_app_title),
                    onClick = onRateClick
                )
                HorizontalDivider(color = CoreCalmColors.OutlineVariant)
                ActionRow(
                    iconRes = R.drawable.ic_privacy,
                    title = stringResource(R.string.privacy_policy_title),
                    onClick = onPrivacyClick
                )
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = CoreCalmSpacing.xs),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(CoreCalmSpacing.xxs)
            ) {
                Text(
                    text = stringResource(R.string.log_out),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = CoreCalmColors.TextPrimary,
                    modifier = Modifier.clickable(onClick = onLogoutClick)
                )
                Text(
                    text = uiState.versionText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = CoreCalmColors.TextSecondary
                )
            }
        }
    }
}

@Composable
private fun MetricColumn(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = CoreCalmColors.TextPrimary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = CoreCalmColors.TextSecondary
        )
    }
}

@Composable
private fun SectionGroup(
    title: String,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(CoreCalmSpacing.xxs)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            color = CoreCalmColors.TextSecondary,
            modifier = Modifier.padding(horizontal = CoreCalmSpacing.xxs)
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(CoreCalmRadius.lg),
            colors = CardDefaults.cardColors(containerColor = CoreCalmColors.SurfaceElevated),
            border = BorderStroke(CoreCalmSpacing.xxs / 4, CoreCalmColors.OutlineVariant)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                content()
            }
        }
    }
}

@Composable
private fun ActionRow(
    @DrawableRes iconRes: Int,
    title: String,
    subtitle: String? = null,
    trailingText: String? = null,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = CoreCalmSpacing.sm, vertical = CoreCalmSpacing.sm),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = CoreCalmColors.TextSecondary,
            modifier = Modifier.size(CoreCalmSize.IconSmall)
        )
        Spacer(modifier = Modifier.width(CoreCalmSpacing.sm))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = CoreCalmColors.TextPrimary
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = CoreCalmColors.TextSecondary
                )
            }
        }
        if (trailingText != null) {
            Text(
                text = trailingText,
                style = MaterialTheme.typography.bodyMedium,
                color = CoreCalmColors.TextSecondary,
                modifier = Modifier.padding(end = CoreCalmSpacing.xxs)
            )
        }
        Icon(
            painter = painterResource(id = R.drawable.ic_sagok),
            contentDescription = null,
            tint = CoreCalmColors.TextSecondary,
            modifier = Modifier.size(CoreCalmSize.IconSmall)
        )
    }
}

@Composable
private fun SwitchRow(
    @DrawableRes iconRes: Int,
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = CoreCalmSpacing.sm, vertical = CoreCalmSpacing.xxs),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = CoreCalmColors.TextSecondary,
            modifier = Modifier.size(CoreCalmSize.IconSmall)
        )
        Spacer(modifier = Modifier.width(CoreCalmSpacing.sm))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = CoreCalmColors.TextPrimary,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = CoreCalmColors.TextOnDark,
                checkedTrackColor = CoreCalmColors.Primary
            )
        )
    }
}

@Preview(showBackground = true, heightDp = 1150)
@Composable
fun ProfileScreenPreview() {
    CoreCalmTheme {
        ProfileScreenContent(
            uiState = ProfileUiState(),
            onSettingsClick = {},
            onEditProfileClick = {},
            onChangePlanClick = {},
            onPremiumClick = {},
            onRemindersClick = {},
            onVoiceGuidanceChange = {},
            onRestDurationClick = {},
            onCountdownClick = {},
            onUnitsClick = {},
            onLanguageClick = {},
            onHealthSyncChange = {},
            onHelpClick = {},
            onRateClick = {},
            onPrivacyClick = {},
            onLogoutClick = {}
        )
    }
}