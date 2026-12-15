package com.pelinayceren.pilates.ui.navigation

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pelinayceren.pilates.R
import java.time.LocalTime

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

private fun turkishTimeGreeting(hour: Int): String = when (hour) {
    in 5..11 -> "Günaydın"
    in 12..16 -> "İyi günler"
    in 17..21 -> "İyi akşamlar"
    else -> "İyi geceler"
}

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier.Companion,
    userName: String = "Ceren",
    todayAffirmation: String = "Aldığım her nefeste bedenim daha da güçleniyor.",
    onAffirmationClick: () -> Unit = {}
) {
    val greeting = remember { turkishTimeGreeting(LocalTime.now().hour) }
    val days = remember {
        listOf(
            "Pzt" to "1",
            "Sal" to "2",
            "Çar" to "3",
            "Per" to "4",
            "Cum" to "5",
            "Cmt" to "6",
            "Paz" to "7"
        )
    }
    val completedDays = remember { setOf("Pzt", "Sal", "Çar", "Per") }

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
                    Text(
                        text = "$greeting, $userName",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = PilatesHomeColors.TextPrimary
                    )
                    Text(
                        text = "28 günlük planın 5. günü",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PilatesHomeColors.TextSecondary
                    )
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = PilatesHomeColors.SandChip
                ) {
                    Text(
                        text = "5 gün",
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
                days.forEach { (dayName, dayNumber) ->
                    val isCompleted = dayName in completedDays
                    val isToday = dayName == "Cum"

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = dayName,
                            style = MaterialTheme.typography.labelMedium,
                            color = PilatesHomeColors.TextSecondary
                        )
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isCompleted -> PilatesHomeColors.LavenderAccent
                                        isToday -> PilatesHomeColors.SurfaceCard
                                        else -> PilatesHomeColors.SandChip
                                    }
                                )
                                .then(
                                    if (isToday) {
                                        Modifier.border(
                                            width = 1.5.dp,
                                            color = PilatesHomeColors.DeepPlum,
                                            shape = CircleShape
                                        )
                                    } else {
                                        Modifier.Companion
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (isCompleted) "✓" else dayNumber,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = when {
                                    isCompleted -> Color.White
                                    else -> PilatesHomeColors.TextPrimary
                                }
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
                shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp),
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
                shape = androidx.compose.foundation.shape.RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = PilatesHomeColors.SurfaceCard)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp)
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.wall_pilates_hero),
                        contentDescription = "Duvar Pilatesi - Merkez Şekillendirme",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(170.dp)
                            .clip(androidx.compose.foundation.shape.RoundedCornerShape(16.dp))
                    )

                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Günün antrenmanı",
                    style = MaterialTheme.typography.labelLarge,
                    color = PilatesHomeColors.TextSecondary
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Duvar Pilatesi – Merkez Şekillendirme",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = PilatesHomeColors.TextPrimary
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    listOf("12 dk", "Başlangıç", "Karın & Kalça").forEach { tag ->
                        Surface(
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(50),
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
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PilatesHomeColors.DeepPlum,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Antrenmana Başla",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp),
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
                            text = "%18",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = PilatesHomeColors.DeepPlum
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // İlerleme Çubuğu (Progress Bar)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(androidx.compose.foundation.shape.RoundedCornerShape(4.dp))
                            .background(PilatesHomeColors.SandChip)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.18f) // %18 doluluk oranı
                                .fillMaxHeight()
                                .clip(androidx.compose.foundation.shape.RoundedCornerShape(4.dp))
                                .background(PilatesHomeColors.LavenderAccent)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "5/28 gün tamamlandı",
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

                val targetAreas = remember {
                    listOf(
                        Triple("Karın", "12 antrenman", "Merkez"),
                        Triple("Kalça", "9 antrenman", "Form"),
                        Triple("Bacak", "8 antrenman", "Güç")
                    )
                }

                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(targetAreas) { (title, countText, badgeText) ->
                        Card(
                            modifier = Modifier
                                .width(118.dp)
                                .clickable {},
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = PilatesHomeColors.SandChip)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = badgeText,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PilatesHomeColors.DeepPlum
                                )
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = PilatesHomeColors.TextPrimary
                                )
                                Text(
                                    text = countText,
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
    HomeScreen()
}