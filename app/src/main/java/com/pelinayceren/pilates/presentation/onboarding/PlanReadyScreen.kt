package com.pelinayceren.pilates.presentation.onboarding



import androidx.compose.foundation.Canvas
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.core.theme.CoreCalmColors
import com.pelinayceren.pilates.core.theme.CoreCalmRadius
import com.pelinayceren.pilates.core.theme.CoreCalmSize
import com.pelinayceren.pilates.core.theme.CoreCalmSpacing
import com.pelinayceren.pilates.core.theme.CoreCalmTheme
import com.pelinayceren.pilates.core.components.StepProgressBar
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Onboarding 5: Planın Hazır ekranı.
 * Kullanıcıya hedef kilosuna tahminen ne zaman ulaşacağını gösterir.
 * Bu ekran SADECE GÖSTERİR. Bilgileri tutmaz; hepsi OnboardingViewModel'de.
 */
@Composable
fun PlanReadyScreen(
    firstName: String,
    weightKg: Float,
    goalWeightKg: Float,
    goalDate: LocalDate,              // tahmini hedef tarihi (UiState hesaplıyor)
    onBack: () -> Unit,
    onStart: () -> Unit,              // "Start My Journey": onboarding biter
    modifier: Modifier = Modifier
) {
    // Tarihi okunur yazıya çevir: 2027-03-15 → "15 March" (Türkçe telefonda "15 Mart")
    // remember: tarih değişmedikçe her çizimde yeniden biçimlendirme
    val goalDateText = remember(goalDate) {
        goalDate.format(DateTimeFormatter.ofPattern("d MMMM", Locale.getDefault()))
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = CoreCalmSpacing.lg)
    ) {
        // ---- Üst çubuk: geri oku + ilerleme (4. adım, hepsi dolu) ----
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
                currentStep = 4,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(CoreCalmSize.MinTouchTarget))
        }

        Spacer(Modifier.height(CoreCalmSpacing.xl))

        // ---- Başlık: "Elif, your plan is ready!" ----
        Text(
            text = stringResource(R.string.plan_ready_title, firstName),
            style = MaterialTheme.typography.displaySmall,
            color = CoreCalmColors.TextPrimary
        )
        Spacer(Modifier.height(CoreCalmSpacing.sm))

        // ---- Alt başlık: "You can reach 55.0 kg by 15 March." ----
        Text(
            text = stringResource(
                R.string.plan_ready_subtitle,
                "%.1f".format(goalWeightKg),    // 1. yer tutucu: hedef kilo
                goalDateText                    // 2. yer tutucu: tarih
            ),
            style = MaterialTheme.typography.bodyLarge,
            color = CoreCalmColors.TextSecondary
        )

        Spacer(Modifier.height(CoreCalmSpacing.xl))

        // ---- Grafik kartı ----
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(CoreCalmColors.SurfaceElevated, RoundedCornerShape(CoreCalmRadius.lg))
                .padding(CoreCalmSpacing.md)
        ) {
            WeightProgressChart(
                startKg = weightKg,
                goalKg = goalWeightKg,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(CoreCalmSize.ChartHeight)
            )

            Spacer(Modifier.height(CoreCalmSpacing.sm))

            // Grafiğin altındaki etiketler: solda bugün, sağda hedef
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ChartLabel(
                    title = stringResource(R.string.plan_today),
                    value = "%.1f kg".format(weightKg),
                    alignment = Alignment.Start
                )
                ChartLabel(
                    title = goalDateText,
                    value = "%.1f kg".format(goalWeightKg),
                    alignment = Alignment.End
                )
            }
        }

        Spacer(Modifier.height(CoreCalmSpacing.sm))

        // Tahminin neye dayandığını açıkça söyleyen küçük not
        Text(
            text = stringResource(R.string.plan_estimate_note),
            style = MaterialTheme.typography.labelSmall,
            color = CoreCalmColors.TextSecondary
        )

        Spacer(Modifier.height(CoreCalmSpacing.xl))

        // ---- Plan özeti etiketleri ----
        Row(horizontalArrangement = Arrangement.spacedBy(CoreCalmSpacing.xs)) {
            PlanChip(text = stringResource(R.string.plan_chip_days))
            PlanChip(text = stringResource(R.string.plan_chip_level))
            PlanChip(text = stringResource(R.string.plan_chip_duration))
        }

        // Butonu en alta iten esnek boşluk
        Spacer(Modifier.weight(1f))

        // ---- Başla butonu (bu ekranda hep aktif) ----
        Button(
            onClick = onStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(CoreCalmSize.ButtonHeight)
        ) {
            Text(text = stringResource(R.string.start_journey))
        }
        Spacer(Modifier.height(CoreCalmSpacing.lg))
    }
}

/**
 * Mevcut kilodan hedef kiloya giden yumuşak bir çizgi.
 * Canvas ile kendimiz çiziyoruz: hazır bir grafik bileşeni kullanmıyoruz.
 */
@Composable
private fun WeightProgressChart(
    startKg: Float,
    goalKg: Float,
    modifier: Modifier = Modifier
) {
    // Renkleri Canvas'ın dışında alıyoruz (Canvas içinde @Composable şeyler çağrılamaz)
    val lineColor = CoreCalmColors.Primary
    val startDotColor = CoreCalmColors.Secondary
    val goalDotColor = CoreCalmColors.Accent

    Canvas(modifier = modifier) {
        // Canvas içinde "size" = çizim alanının genişliği ve yüksekliği (piksel)
        val edge = CoreCalmSpacing.sm.toPx()   // kenarlardan boşluk: noktalar kesilmesin

        // Kilo veriyorsak çizgi yukarıdan aşağı, alıyorsak aşağıdan yukarı gider
        val losing = goalKg < startKg
        val startY = if (losing) edge else size.height - edge
        val endY = if (losing) size.height - edge else edge

        val start = Offset(x = edge, y = startY)
        val end = Offset(x = size.width - edge, y = endY)

        // Yumuşak bir eğri: başlangıçta yatay, ortada iner, sonda tekrar yatay
        val curve = Path().apply {
            moveTo(start.x, start.y)
            cubicTo(
                size.width * 0.45f, start.y,   // 1. kontrol noktası
                size.width * 0.55f, end.y,     // 2. kontrol noktası
                end.x, end.y                   // bitiş
            )
        }

        drawPath(
            path = curve,
            color = lineColor,
            style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
        )
        drawCircle(color = startDotColor, radius = 6.dp.toPx(), center = start)
        drawCircle(color = goalDotColor, radius = 8.dp.toPx(), center = end)
    }
}

/** Grafiğin altındaki küçük etiket: üstte başlık, altta kilo. */
@Composable
private fun ChartLabel(
    title: String,
    value: String,
    alignment: Alignment.Horizontal
) {
    Column(horizontalAlignment = alignment) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            color = CoreCalmColors.TextSecondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = CoreCalmColors.TextPrimary
        )
    }
}

/** Plan özeti etiketi: kum beji zeminde küçük yazı. */
@Composable
private fun PlanChip(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = CoreCalmColors.TextPrimary,
        modifier = Modifier
            .background(CoreCalmColors.SurfaceContainer, RoundedCornerShape(CoreCalmRadius.pill))
            .padding(horizontal = CoreCalmSpacing.sm, vertical = CoreCalmSpacing.xs)
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PlanReadyScreenPreview() {
    CoreCalmTheme {
        PlanReadyScreen(
            firstName = "Elif",
            weightKg = 58.4f,
            goalWeightKg = 55f,
            goalDate = LocalDate.now().plusWeeks(7),
            onBack = {},
            onStart = {}
        )
    }
}