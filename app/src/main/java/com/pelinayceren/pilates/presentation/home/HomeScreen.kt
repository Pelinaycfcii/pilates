package com.pelinayceren.pilates.presentation.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pelinayceren.pilates.R

private object PilatesHomeColors {
    val Background = Color(0xFFF7F3EC)
    val SurfaceCard = Color(0xFFFFFDFA)
    val SandChip = Color(0xFFEAE2D3)
    val LavenderCard = Color(0xFFE5DFF9)
    val LavenderAccent = Color(0xFF6E5DE7)
    val DeepPlum = Color(0xFF23144B)
    val TextPrimary = Color(0xFF1F1B24)
    val TextSecondary = Color(0xFF6E6875)
}

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
    todayAffirmation: String = "Aldığım her nefeste bedenim daha da güçleniyor.",
    onAffirmationClick: () -> Unit = {},
    onStartWorkoutClick: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    HomeScreenContent(
        uiState = uiState,
        todayAffirmation = todayAffirmation,
        onAffirmationClick = onAffirmationClick,
        onStartWorkoutClick = onStartWorkoutClick,
        onTargetAreaClick = { title -> viewModel.selectTargetArea(title) },
        modifier = modifier
    )
}

@Composable
private fun HomeScreenContent(
    uiState: HomeUiState,
    todayAffirmation: String,
    onAffirmationClick: () -> Unit,
    onStartWorkoutClick: () -> Unit,
    onTargetAreaClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(PilatesHomeColors.Background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    if (uiState.isLoading) {
                        CircularProgressIndicator()
                    } else {
                        Text(
                            text = "${uiState.greeting}, ${uiState.userName}",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = PilatesHomeColors.TextPrimary
                        )
                    }

                    Text(
                        text = uiState.currentDayText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = PilatesHomeColors.TextSecondary
                    )
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = PilatesHomeColors.SandChip
                ) {
                    Text(
                        text = uiState.streakBadgeText,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Medium,
                        color = PilatesHomeColors.TextPrimary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                uiState.weekDays.forEach { day ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = day.dayName,
                            style = MaterialTheme.typography.labelMedium,
                            color = PilatesHomeColors.TextSecondary
                        )
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        day.isCompleted -> PilatesHomeColors.LavenderAccent
                                        day.isToday -> PilatesHomeColors.SurfaceCard
                                        else -> PilatesHomeColors.SandChip
                                    }
                                )
                                .then(
                                    if (day.isToday) {
                                        Modifier.border(
                                            width = 1.5.dp,
                                            color = PilatesHomeColors.DeepPlum,
                                            shape = CircleShape
                                        )
                                    } else {
                                        Modifier
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (day.isCompleted) "✓" else day.dayNumber,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = if (day.isCompleted) Color.White else PilatesHomeColors.TextPrimary
                            )
                        }
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onAffirmationClick),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PilatesHomeColors.LavenderCard)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "✦ Günün olumlaması",
                            style = MaterialTheme.typography.labelLarge,
                            color = PilatesHomeColors.DeepPlum
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = todayAffirmation,
                            style = MaterialTheme.typography.titleMedium,
                            fontStyle = FontStyle.Italic,
                            color = PilatesHomeColors.TextPrimary
                        )
                    }

                    Spacer(modifier = Modifier.size(12.dp))

                    Text(
                        text = "→",
                        style = MaterialTheme.typography.titleLarge,
                        color = PilatesHomeColors.DeepPlum
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = PilatesHomeColors.SurfaceCard)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.wall_pilates_hero),
                        contentDescription = uiState.featuredWorkoutTitle,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(170.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Günün antrenmanı",
                        style = MaterialTheme.typography.labelLarge,
                        color = PilatesHomeColors.TextSecondary
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = uiState.featuredWorkoutTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = PilatesHomeColors.TextPrimary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        uiState.featuredWorkoutTags.forEach { tag ->
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = PilatesHomeColors.SandChip
                            ) {
                                Text(
                                    text = tag,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = PilatesHomeColors.TextPrimary,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = onStartWorkoutClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PilatesHomeColors.DeepPlum,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = stringResource(R.string.get_started_btn),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PilatesHomeColors.SurfaceCard)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "28 Günlük Plan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = PilatesHomeColors.TextPrimary
                        )
                        Text(
                            text = uiState.planProgressPercentText,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = PilatesHomeColors.DeepPlum
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(PilatesHomeColors.SandChip)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(uiState.planProgressFraction)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(4.dp))
                                .background(PilatesHomeColors.LavenderAccent)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = uiState.planProgressSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = PilatesHomeColors.TextSecondary
                    )
                }
            }
        }

        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Hedef Bölgeler",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PilatesHomeColors.TextPrimary
                )

                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(uiState.targetAreas) { area ->
                        val isSelected = area.title == uiState.selectedTargetAreaTitle
                        Card(
                            modifier = Modifier
                                .width(118.dp)
                                .clickable { onTargetAreaClick(area.title) },
                            shape = RoundedCornerShape(18.dp),
                            border = if (isSelected) {
                                BorderStroke(1.5.dp, PilatesHomeColors.DeepPlum)
                            } else {
                                null
                            },
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) {
                                    PilatesHomeColors.LavenderCard
                                } else {
                                    PilatesHomeColors.SandChip
                                }
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = area.badgeText,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PilatesHomeColors.DeepPlum
                                )
                                Text(
                                    text = area.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = PilatesHomeColors.TextPrimary
                                )
                                Text(
                                    text = area.countText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PilatesHomeColors.TextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreenContent(
        uiState = HomeUiState(
            weekDays = listOf(
                WeekDayItem("Pzt", "1", isCompleted = true, isToday = false),
                WeekDayItem("Sal", "2", isCompleted = true, isToday = false),
                WeekDayItem("Çar", "3", isCompleted = true, isToday = false),
                WeekDayItem("Per", "4", isCompleted = true, isToday = false),
                WeekDayItem("Cum", "5", isCompleted = false, isToday = true),
                WeekDayItem("Cmt", "6", isCompleted = false, isToday = false),
                WeekDayItem("Paz", "7", isCompleted = false, isToday = false)
            ),
            targetAreas = listOf(
                TargetAreaItem("Karın", "12 antrenman", "Merkez"),
                TargetAreaItem("Kalça", "9 antrenman", "Form"),
                TargetAreaItem("Bacak", "8 antrenman", "Güç")
            )
        ),
        todayAffirmation = "Aldığım her nefeste bedenim daha da güçleniyor.",
        onAffirmationClick = {},
        onStartWorkoutClick = {},
        onTargetAreaClick = {}
    )
}