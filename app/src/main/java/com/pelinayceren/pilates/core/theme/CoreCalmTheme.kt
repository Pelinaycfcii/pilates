// CoreCalmTheme.kt
// Core & Calm — ortak tema dosyası (Android / Jetpack Compose)
//
// Kaynak: Stitch'teki "Core & Calm" tasarım sistemi.
// iOS tarafındaki CoreCalmTheme.swift ile birebir aynı değerleri içerir.
// Bir değeri değiştirirseniz İKİ dosyada da değiştirin (bkz. TEMA.md).
//
// Kullanım:
//     setContent { CoreCalmTheme { AppNavHost() } }
//
//     Text(
//         "Günaydın, Elif",
//         style = MaterialTheme.typography.headlineMedium,
//         color = CoreCalmColors.TextPrimary
//     )
//     Modifier.padding(CoreCalmSpacing.md)
//
// Kural: Ekranların içine hiçbir zaman doğrudan renk kodu, font veya
// sayı (padding, köşe yarıçapı) yazmayın; hep buradan alın.
//
// Paket adını kendi projenize göre değiştirin.

<<<<<<<< HEAD:app/src/main/java/com/pelinayceren/pilates/core/theme/CoreCalmTheme.kt
package com.pelinayceren.pilates.core.theme
========
package com.pelinayceren.pilates.core
>>>>>>>> pelinay/onboarding:app/src/main/java/com/pelinayceren/pilates/core/CoreCalmTheme.kt

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------------------------------------------------------------------------
// Renkler
// ---------------------------------------------------------------------------

object CoreCalmColors {
    // Ana palet (Stitch'teki adlarıyla)
    /** Açık mor. İlerleme çubukları, tamamlanan günler, aktif sekme, ikonlar.
     *  Krem zeminde kontrastı 3.3:1 → küçük yazılarda KULLANMAYIN, büyük yazı ve ikonlar için uygun. */
    val Primary          = Color(0xFF8470FF)
    /** Koyu mor. Koyu kartlar, ikonlar, küçük vurgulu yazılar ve bağlantılar (8.2:1). */
    val Secondary        = Color(0xFF483D8B)
    /** Lacivert. Ana butonlar (Start Workout, Done), başlıklar ve metinler (15.8:1). */
    val Accent           = Color(0xFF1C0F45)

    // Yüzeyler
    /** Uygulamanın arka planı (sıcak krem). */
    val Background       = Color(0xFFF7F3EE)
    /** Beyaz kartlar (28 günlük plan, önerilen kartlar, ayar grupları). */
    val SurfaceElevated  = Color(0xFFFFFFFF)
    /** Kum beji. Etiketler (chip), hedef bölge kartları, ilerleme çubuğu zemini. */
    val SurfaceContainer = Color(0xFFE8DCCB)
    /** Açık mor zemin. Günün Sözü kartı, seçili sekme arka planı. */
    val PrimarySoft      = Color(0xFFECE8FF)

    // Metin
    val TextPrimary      = Accent
    val TextSecondary    = Accent.copy(alpha = 0.65f)
    /** Koyu ve mor yüzeylerin üzerindeki yazılar. */
    val TextOnDark       = Background

    // Çizgiler
    val Outline          = Secondary
    val OutlineVariant   = Color(0xFFD9CFC0)

    // Durum renkleri
    val Error            = Color(0xFFB3261E)
    /** Pasif buton (ör. onboarding'de bilgi girilmeden önce "Continue"). */
    val Disabled         = Accent.copy(alpha = 0.25f)
}

// Material 3 eşleştirmesi:
// Material'da "primary" varsayılan buton rengidir. Tasarımda ana butonlar
// lacivert (Accent) olduğu için primary = Accent yapıldı. Stitch'teki açık mor
// "Primary" rengi Material'da "secondary" olarak geçer. Kod yazarken karışıklık
// olmaması için mümkün olduğunca CoreCalmColors.X adlarını kullanın.
private val CoreCalmColorScheme = lightColorScheme(
    primary              = CoreCalmColors.Accent,
    onPrimary            = CoreCalmColors.TextOnDark,
    primaryContainer     = CoreCalmColors.PrimarySoft,
    onPrimaryContainer   = CoreCalmColors.Accent,
    secondary            = CoreCalmColors.Primary,
    onSecondary          = Color.White,
    secondaryContainer   = CoreCalmColors.PrimarySoft,
    onSecondaryContainer = CoreCalmColors.Accent,
    tertiary             = CoreCalmColors.Secondary,
    onTertiary           = CoreCalmColors.TextOnDark,
    background           = CoreCalmColors.Background,
    onBackground         = CoreCalmColors.TextPrimary,
    surface              = CoreCalmColors.SurfaceElevated,
    onSurface            = CoreCalmColors.TextPrimary,
    surfaceVariant       = CoreCalmColors.SurfaceContainer,
    onSurfaceVariant     = CoreCalmColors.TextSecondary,
    surfaceContainer     = CoreCalmColors.SurfaceContainer,
    outline              = CoreCalmColors.Outline,
    outlineVariant       = CoreCalmColors.OutlineVariant,
    error                = CoreCalmColors.Error,
    onError              = Color.White,
)

// ---------------------------------------------------------------------------
// Yazı tipleri
// Font dosyalarını res/font/ klasörüne şu adlarla ekleyin:
// fraunces_medium.ttf, fraunces_italic.ttf,
// inter_regular.ttf, inter_medium.ttf, inter_semibold.ttf, inter_bold.ttf
// ---------------------------------------------------------------------------

// ---------------------------------------------------------------------------
// Yazı tipleri
// ŞİMDİLİK SİSTEM FONTLARI KULLANILIYOR.
// Fraunces ve Inter eklenince bu iki satır, res/font/ içindeki dosyalarla
// tanımlanan FontFamily(...) bloklarıyla değiştirilecek.
// ---------------------------------------------------------------------------

val Fraunces = FontFamily.Serif      // başlıklar: sistemin serif fontu
val Inter = FontFamily.Default       // metinler: sistemin varsayılan fontu (Roboto)

// iOS'taki adlarla eşleşme yorumlarda belirtildi.
private val CoreCalmTypography = Typography(
    // display — "Well done, Elif!", onboarding başlıkları
    // hero — karşılama ve onboarding ekranlarının büyük başlığı
    displayMedium  = TextStyle(fontFamily = Fraunces, fontWeight = FontWeight.Medium, fontSize = 38.sp, lineHeight = 48.sp),
    displaySmall   = TextStyle(fontFamily = Fraunces, fontWeight = FontWeight.Medium, fontSize = 32.sp, lineHeight = 38.sp),
    // headline — ekran başlıkları: "Discover", "Good morning, Elif"
    headlineMedium = TextStyle(fontFamily = Fraunces, fontWeight = FontWeight.Medium, fontSize = 26.sp, lineHeight = 32.sp),
    // title — kart ve bölüm başlıkları: "Wall Bridge", "Target Areas"
    titleLarge     = TextStyle(fontFamily = Fraunces, fontWeight = FontWeight.Medium, fontSize = 20.sp, lineHeight = 26.sp),
    // subtitle — liste satırı ve kart başlıkları
    titleMedium    = TextStyle(fontFamily = Inter, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp),
    // body — gövde metni
    bodyLarge      = TextStyle(fontFamily = Inter, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 24.sp),
    // bodySmall — "12 min • Beginner"
    bodyMedium     = TextStyle(fontFamily = Inter, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
    // button — buton yazıları
    labelLarge     = TextStyle(fontFamily = Inter, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 20.sp),
    // label — etiketler (chip), alt menü yazıları
    labelSmall     = TextStyle(fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
)

/** Material'ın Typography'sinde karşılığı olmayan özel stiller. */
object CoreCalmTextStyles {
    /** Olumlama sözleri — 26 italik */
    val Quote = TextStyle(fontFamily = Fraunces, fontStyle = FontStyle.Italic, fontSize = 26.sp, lineHeight = 34.sp)
    /** Egzersiz sayacı "00:24" — 48, eşit genişlikli rakamlar */
    val Timer = TextStyle(fontFamily = Inter, fontWeight = FontWeight.Bold, fontSize = 48.sp, fontFeatureSettings = "tnum")
    /** İstatistik sayıları: "86 kcal", "58.4 kg" — 22 */
    val Stat  = TextStyle(fontFamily = Inter, fontWeight = FontWeight.Bold, fontSize = 22.sp, fontFeatureSettings = "tnum")
}

// ---------------------------------------------------------------------------
// Boşluklar, köşe yarıçapları, boyutlar (dp)
// ---------------------------------------------------------------------------

object CoreCalmSpacing {
    val xxs = 4.dp
    val xs  = 8.dp
    val sm  = 12.dp
    val md  = 16.dp
    val lg  = 20.dp   // ekran kenar boşluğu
    val xl  = 24.dp   // bölümler arası
    val xxl = 32.dp
}

object CoreCalmRadius {
    val sm   = 12.dp  // küçük kartlar, küçük resimler
    val md   = 16.dp  // istatistik kartları, giriş alanları
    val lg   = 20.dp  // ana kartlar
    val xl   = 24.dp  // büyük kartlar, video alanı, alttan açılan panel
    val pill = 999.dp // butonlar, etiketler
}

object CoreCalmSize {
    //val lg: Any

    /** Ana butonların yüksekliği (Start Workout, Continue, Done) */
    val ButtonHeight     = 56.dp
    /** En küçük dokunma alanı */
    val MinTouchTarget   = 48.dp
    /** Oynatıcıdaki duraklat butonu */
    val PlayerMainButton = 72.dp
    /** Oynatıcıdaki önceki/sonraki butonları */
    val PlayerSideButton = 48.dp
    /** Küçük ikonlar (özellik maddeleri, etiketler) */
    val IconSmall        = 18.dp
    val ChartHeight      = 140.dp
}

private val CoreCalmShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small      = RoundedCornerShape(CoreCalmRadius.sm),
    medium     = RoundedCornerShape(CoreCalmRadius.md),
    large      = RoundedCornerShape(CoreCalmRadius.lg),
    extraLarge = RoundedCornerShape(CoreCalmRadius.xl),
)

// ---------------------------------------------------------------------------
// Tema
// Tasarım şimdilik yalnızca açık tema içeriyor; koyu tema tasarlanınca
// buraya darkColorScheme eklenecek.
// ---------------------------------------------------------------------------

@Composable
fun CoreCalmTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CoreCalmColorScheme,
        typography  = CoreCalmTypography,
        shapes      = CoreCalmShapes,
        content     = content,
    )
}
