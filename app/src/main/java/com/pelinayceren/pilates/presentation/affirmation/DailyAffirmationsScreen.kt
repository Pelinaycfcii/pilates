package com.pelinayceren.pilates.presentation.affirmation

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.pelinayceren.pilates.R
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

data class AffirmationItem(
    val id: Int,
    val dateLabel: String,
    val quote: String
)

@Composable
fun DailyAffirmationsScreen(
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val todayLabel = remember {
        LocalDate.now().format(
            DateTimeFormatter.ofPattern("d MMMM EEEE", Locale.forLanguageTag("tr"))
        )
    }

    val affirmations = remember(todayLabel) {
        listOf(
            AffirmationItem(
                1,
                todayLabel,
                "Sabırla hareket ediyorum. Gücüm her gün adım adım inşa oluyor."
            ),
            AffirmationItem(
                2,
                todayLabel,
                "Aldığım her nefeste bedenim daha da güçleniyor."
            ),
            AffirmationItem(
                3,
                todayLabel,
                "Kontrol, nefes ve denge bugün pratiğime rehberlik ediyor."
            ),
            AffirmationItem(
                4,
                todayLabel,
                "Kendi tempoma saygı duyuyor ve kendim için istikrarla buradayım."
            )
        )
    }

    val pagerState = rememberPagerState(pageCount = { affirmations.size })
    var autoPlay by remember { mutableStateOf(false) }
    var favoriteIds by remember { mutableStateOf(setOf<Int>()) }

    LaunchedEffect(autoPlay) {
        while (autoPlay && affirmations.isNotEmpty()) {
            delay(4000L)
            val nextPage = (pagerState.currentPage + 1) % affirmations.size
            pagerState.animateScrollToPage(nextPage)
        }
    }

    val currentItem = affirmations[pagerState.currentPage]
    val isFavorite = currentItem.id in favoriteIds

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF7B6CF6),
                        Color(0xFF6B5CE7),
                        Color(0xFF5A4BD6)
                    )
                )
            )
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        // Üst bar: Kapat butonu ve başlık
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .zIndex(10f),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.22f))
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_close),
                    contentDescription = "Kapat",
                    tint = Color.White
                )
            }

            Surface(
                shape = RoundedCornerShape(50),
                color = Color(0xFF4C3FB5).copy(alpha = 0.75f)
            ) {
                Text(
                    text = "Günlük Olumlamalar",
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.size(44.dp))
        }

        // Ortadaki dikey kaydırılabilir olumlama alanı
        VerticalPager(
            state = pagerState,
            contentPadding = PaddingValues(0.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 84.dp, bottom = 148.dp)
                .align(Alignment.Center)
        ) { page ->
            val item = affirmations[page]
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color(0xFF4C3FB5).copy(alpha = 0.65f)
                ) {
                    Text(
                        text = item.dateLabel,
                        color = Color.White.copy(alpha = 0.92f),
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = item.quote,
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Sağ kenardaki sayfa göstergesi
        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 2.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            affirmations.indices.forEach { index ->
                val active = index == pagerState.currentPage
                Box(
                    modifier = Modifier
                        .width(5.dp)
                        .height(if (active) 22.dp else 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (active) Color.White else Color.White.copy(alpha = 0.35f)
                        )
                )
            }
        }

        // Alt durum rozeti ve aksiyon butonları
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .zIndex(10f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = Color(0xFF4C3FB5).copy(alpha = 0.65f)
            ) {
                Text(
                    text = if (autoPlay) "Otomatik oynatılıyor" else "Sonraki söz için yukarı kaydır",
                    color = Color.White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        favoriteIds = if (isFavorite) {
                            favoriteIds - currentItem.id
                        } else {
                            favoriteIds + currentItem.id
                        }
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.16f))
                ) {
                    Icon(
                        painter = painterResource(
                            if (isFavorite) R.drawable.ic_fav else R.drawable.ic_icibos_fav
                        ),
                        contentDescription = "Favori",
                        tint = Color.White
                    )
                }

                IconButton(
                    onClick = {
                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                            putExtra(Intent.EXTRA_TEXT, "${currentItem.dateLabel} - ${currentItem.quote}")
                            type = "text/plain"
                        }
                        context.startActivity(Intent.createChooser(sendIntent, null))
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.16f))
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_paylas),
                        contentDescription = "Paylaş",
                        tint = Color.White
                    )
                }

                IconButton(
                    onClick = { autoPlay = !autoPlay },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            if (autoPlay) Color.White.copy(alpha = 0.32f)
                            else Color.White.copy(alpha = 0.16f)
                        )
                ) {
                    Icon(
                        painter = painterResource(
                            if (autoPlay) R.drawable.ic_duraklat else R.drawable.ic_oynat
                        ),
                        contentDescription = if (autoPlay) "Duraklat" else "Otomatik Oynat",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DailyAffirmationsPreview() {
    DailyAffirmationsScreen(onClose = {})
}