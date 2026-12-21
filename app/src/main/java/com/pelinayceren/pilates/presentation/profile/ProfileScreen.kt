package com.pelinayceren.pilates.presentation.profile

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pelinayceren.pilates.R

private object PilatesProfileColors {
    val Background = Color(0xFFF6F2EB)
    val SurfaceCard = Color(0xFFFFFDFA)
    val SandChip = Color(0xFFEBE3D5)
    val LavenderPill = Color(0xFFE7E0FA)
    val LavenderAccent = Color(0xFF6E5DE7)
    val DeepPlumCard = Color(0xFF3F2E73)
    val ProgressTrack = Color(0xFF281B4F)
    val TextPrimary = Color(0xFF1F1B24)
    val TextSecondary = Color(0xFF6E6875)
    val BorderSubtle = Color(0xFFE8E1D6)
}

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel(),
    onSettingsClick: () -> Unit = {},
    onEditProfileClick: () -> Unit = {},
    onChangePlanClick: () -> Unit = {},
    onPremiumClick: () -> Unit = {},
    onRemindersClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onRateClick: () -> Unit = {},
    onPrivacyClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    ProfileScreenContent(
        uiState = uiState,
        modifier = modifier,
        onSettingsClick = onSettingsClick,
        onEditProfileClick = onEditProfileClick,
        onChangePlanClick = onChangePlanClick,
        onPremiumClick = onPremiumClick,
        onRemindersClick = onRemindersClick,
        onVoiceGuidanceChange = viewModel::toggleVoiceGuidance,
        onRestDurationClick = viewModel::cycleRestDuration,
        onCountdownClick = viewModel::cycleCountdown,
        onUnitsClick = viewModel::toggleUnits,
        onLanguageClick = viewModel::toggleLanguage,
        onHealthSyncChange = viewModel::toggleHealthSync,
        onHelpClick = onHelpClick,
        onRateClick = onRateClick,
        onPrivacyClick = onPrivacyClick,
        onLogoutClick = onLogoutClick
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
            .background(PilatesProfileColors.Background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Profile",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = PilatesProfileColors.TextPrimary
                )

                Surface(
                    shape = CircleShape,
                    color = PilatesProfileColors.SandChip
                ) {
                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_settings),
                            contentDescription = "Settings",
                            tint = PilatesProfileColors.TextPrimary
                        )
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = PilatesProfileColors.SurfaceCard),
                border = BorderStroke(1.dp, PilatesProfileColors.BorderSubtle)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.wall_pilates_hero),
                        contentDescription = uiState.fullName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = uiState.fullName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = PilatesProfileColors.TextPrimary
                    )

                    Text(
                        text = uiState.memberSinceText,
                        style = MaterialTheme.typography.bodySmall,
                        color = PilatesProfileColors.TextSecondary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = PilatesProfileColors.LavenderPill,
                        modifier = Modifier.clickable(onClick = onEditProfileClick)
                    ) {
                        Text(
                            text = "Edit profile",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = PilatesProfileColors.LavenderAccent,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        MetricColumn(value = uiState.currentWeightText, label = "Current")
                        MetricColumn(value = uiState.goalWeightText, label = "Goal")
                        MetricColumn(value = uiState.heightText, label = "Height")
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PilatesProfileColors.DeepPlumCard)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = uiState.activePlanTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                            Text(
                                text = uiState.activePlanSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                        Text(
                            text = "Change plan",
                            style = MaterialTheme.typography.labelMedium,
                            textDecoration = TextDecoration.Underline,
                            color = Color.White.copy(alpha = 0.9f),
                            modifier = Modifier.clickable(onClick = onChangePlanClick)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(PilatesProfileColors.ProgressTrack)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(uiState.planProgressFraction.coerceIn(0f, 1f))
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(3.dp))
                                .background(Color.White)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = uiState.planProgressText,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onPremiumClick),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = PilatesProfileColors.SandChip)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = PilatesProfileColors.SurfaceCard,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_star_outline),
                                contentDescription = null,
                                tint = PilatesProfileColors.TextPrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = uiState.premiumBannerTitle,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = PilatesProfileColors.TextPrimary
                        )
                        Text(
                            text = uiState.premiumBannerSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = PilatesProfileColors.TextSecondary
                        )
                    }

                    Icon(
                        painter = painterResource(id = R.drawable.ic_sagok),
                        contentDescription = null,
                        tint = PilatesProfileColors.TextSecondary
                    )
                }
            }
        }

        item {
            SectionGroup(title = "Workout") {
                ActionRow(
                    iconRes = R.drawable.ic_bildirim,
                    title = "Reminders",
                    subtitle = uiState.remindersScheduleText,
                    onClick = onRemindersClick
                )
                HorizontalDivider(color = PilatesProfileColors.BorderSubtle)
                SwitchRow(
                    iconRes = R.drawable.ic_sesli_komut,
                    title = "Voice guidance",
                    checked = uiState.voiceGuidanceEnabled,
                    onCheckedChange = onVoiceGuidanceChange
                )
                HorizontalDivider(color = PilatesProfileColors.BorderSubtle)
                ActionRow(
                    iconRes = R.drawable.ic_zaman,
                    title = "Rest duration",
                    trailingText = uiState.restDurationText,
                    onClick = onRestDurationClick
                )
                HorizontalDivider(color = PilatesProfileColors.BorderSubtle)
                ActionRow(
                    iconRes = R.drawable.ic_geri_sayim,
                    title = "Countdown before exercise",
                    trailingText = uiState.countdownBeforeExerciseText,
                    onClick = onCountdownClick
                )
            }
        }

        item {
            SectionGroup(title = "General") {
                ActionRow(
                    iconRes = R.drawable.ic_units,
                    title = "Units",
                    trailingText = uiState.unitsText,
                    onClick = onUnitsClick
                )
                HorizontalDivider(color = PilatesProfileColors.BorderSubtle)
                ActionRow(
                    iconRes = R.drawable.ic_language,
                    title = "Language",
                    trailingText = uiState.languageText,
                    onClick = onLanguageClick
                )
                HorizontalDivider(color = PilatesProfileColors.BorderSubtle)
                SwitchRow(
                    iconRes = R.drawable.ic_senkronizasyon,
                    title = "Apple Health / Google Fit sync",
                    checked = uiState.healthSyncEnabled,
                    onCheckedChange = onHealthSyncChange
                )
            }
        }

        item {
            SectionGroup(title = "Support") {
                ActionRow(
                    iconRes = R.drawable.ic_help,
                    title = "Help & FAQ",
                    onClick = onHelpClick
                )
                HorizontalDivider(color = PilatesProfileColors.BorderSubtle)
                ActionRow(
                    iconRes = R.drawable.ic_star_outline,
                    title = "Rate the app",
                    onClick = onRateClick
                )
                HorizontalDivider(color = PilatesProfileColors.BorderSubtle)
                ActionRow(
                    iconRes = R.drawable.ic_privacy,
                    title = "Privacy policy",
                    onClick = onPrivacyClick
                )
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Log out",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = PilatesProfileColors.TextPrimary,
                    modifier = Modifier.clickable(onClick = onLogoutClick)
                )
                Text(
                    text = uiState.versionText,
                    style = MaterialTheme.typography.bodySmall,
                    color = PilatesProfileColors.TextSecondary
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
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = PilatesProfileColors.TextPrimary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = PilatesProfileColors.TextSecondary
        )
    }
}

@Composable
private fun SectionGroup(
    title: String,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = PilatesProfileColors.TextSecondary,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = PilatesProfileColors.SurfaceCard),
            border = BorderStroke(1.dp, PilatesProfileColors.BorderSubtle)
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
            .padding(horizontal = 14.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = PilatesProfileColors.TextSecondary,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = PilatesProfileColors.TextPrimary
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = PilatesProfileColors.TextSecondary
                )
            }
        }
        if (trailingText != null) {
            Text(
                text = trailingText,
                style = MaterialTheme.typography.bodySmall,
                color = PilatesProfileColors.TextSecondary,
                modifier = Modifier.padding(end = 4.dp)
            )
        }
        Icon(
            painter = painterResource(id = R.drawable.ic_sagok),
            contentDescription = null,
            tint = PilatesProfileColors.TextSecondary,
            modifier = Modifier.size(18.dp)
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
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = PilatesProfileColors.TextSecondary,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = PilatesProfileColors.TextPrimary,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = PilatesProfileColors.LavenderAccent
            )
        )
    }
}

@Preview(showBackground = true, heightDp = 1150)
@Composable
fun ProfileScreenPreview() {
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