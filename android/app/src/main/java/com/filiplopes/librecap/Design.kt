package com.filiplopes.librecap

import androidx.compose.animation.core.Animatable
import kotlinx.coroutines.flow.first
import androidx.compose.runtime.withFrameNanos
import androidx.compose.runtime.snapshotFlow
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.Typography
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

// ---------------------------------------------------------------------------------------------
// Colours. The base palette was sampled from the AniHyou reference screenshots: near-black blue
// background, tonal blue containers and a periwinkle accent. The accent can be swapped in Settings.
// ---------------------------------------------------------------------------------------------

private data class AccentSpec(
    val darkPrimary: Color, val darkOnPrimary: Color, val darkContainer: Color, val darkOnContainer: Color,
    val darkSecondaryContainer: Color, val darkOnSecondaryContainer: Color,
    val lightPrimary: Color, val lightContainer: Color, val lightOnContainer: Color
)

private fun accentSpec(accent: AccentColor): AccentSpec = when (accent) {
    AccentColor.BLUE -> AccentSpec(
        Color(0xFFAEC6FF), Color(0xFF002E69), Color(0xFF395283), Color(0xFFD8E2FF), Color(0xFF343B4D), Color(0xFFDBE2F9),
        Color(0xFF3F5F9F), Color(0xFFD8E2FF), Color(0xFF001A41)
    )
    AccentColor.VIOLET -> AccentSpec(
        Color(0xFFD0BCFF), Color(0xFF381E72), Color(0xFF4F378A), Color(0xFFEADDFF), Color(0xFF3A3450), Color(0xFFE8DEF8),
        Color(0xFF66558E), Color(0xFFEADDFF), Color(0xFF211047)
    )
    AccentColor.GREEN -> AccentSpec(
        Color(0xFFA0D57B), Color(0xFF173800), Color(0xFF2F5222), Color(0xFFBBF294), Color(0xFF2E3A2B), Color(0xFFD2E8CC),
        Color(0xFF3F6A2A), Color(0xFFBBF294), Color(0xFF042100)
    )
    AccentColor.ROSE -> AccentSpec(
        Color(0xFFFFB1C8), Color(0xFF5E1133), Color(0xFF7B2949), Color(0xFFFFD9E2), Color(0xFF4A2F38), Color(0xFFFFD9E2),
        Color(0xFF8F4A63), Color(0xFFFFD9E2), Color(0xFF3B0720)
    )
    AccentColor.ORANGE -> AccentSpec(
        Color(0xFFFFB68A), Color(0xFF512400), Color(0xFF723600), Color(0xFFFFDCC5), Color(0xFF4A3326), Color(0xFFFFDCC5),
        Color(0xFF8F4E1A), Color(0xFFFFDCC5), Color(0xFF301400)
    )
}

/** The colour swatch shown in the accent picker. */
internal fun accentPreview(accent: AccentColor, dark: Boolean): Color =
    accentSpec(accent).let { if (dark) it.darkPrimary else it.lightPrimary }

private val BaseDark = darkColorScheme(
    primary = Color(0xFFAEC6FF),
    onPrimary = Color(0xFF002E69),
    primaryContainer = Color(0xFF395283),
    onPrimaryContainer = Color(0xFFD8E2FF),
    inversePrimary = Color(0xFF455E91),
    secondary = Color(0xFFBFC6DC),
    onSecondary = Color(0xFF293041),
    secondaryContainer = Color(0xFF343B4D),
    onSecondaryContainer = Color(0xFFDBE2F9),
    tertiary = Color(0xFFA0D57B),
    onTertiary = Color(0xFF173800),
    tertiaryContainer = Color(0xFF2A4F13),
    onTertiaryContainer = Color(0xFFBBF294),
    background = Color(0xFF0D0E12),
    onBackground = Color(0xFFE3E2E9),
    surface = Color(0xFF0D0E12),
    onSurface = Color(0xFFE3E2E9),
    surfaceVariant = Color(0xFF1D1F26),
    onSurfaceVariant = Color(0xFFC4C6D0),
    surfaceTint = Color(0xFFAEC6FF),
    outline = Color(0xFF8E9099),
    outlineVariant = Color(0xFF454850),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    surfaceBright = Color(0xFF33353C),
    surfaceDim = Color(0xFF0D0E12),
    surfaceContainerLowest = Color(0xFF080A0D),
    surfaceContainerLow = Color(0xFF12141A),
    surfaceContainer = Color(0xFF17191F),
    surfaceContainerHigh = Color(0xFF1D1F26),
    surfaceContainerHighest = Color(0xFF272A32)
)

private val BaseLight = lightColorScheme(
    primary = Color(0xFF3F5F9F),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD8E2FF),
    onPrimaryContainer = Color(0xFF001A41),
    secondary = Color(0xFF575F71),
    secondaryContainer = Color(0xFFDBE2F9),
    onSecondaryContainer = Color(0xFF141B2C),
    tertiary = Color(0xFF3F6A2A),
    tertiaryContainer = Color(0xFFBBF294),
    onTertiaryContainer = Color(0xFF042100),
    background = Color(0xFFF8F9FF),
    surface = Color(0xFFF8F9FF),
    onSurface = Color(0xFF1A1B20),
    surfaceVariant = Color(0xFFFFFFFF),
    onSurfaceVariant = Color(0xFF44474F),
    outline = Color(0xFF74777F),
    outlineVariant = Color(0xFFC4C6D0),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF2F3FA),
    surfaceContainer = Color(0xFFECEDF4),
    surfaceContainerHigh = Color(0xFFFFFFFF),
    surfaceContainerHighest = Color(0xFFE2E4EC)
)

internal fun libreColorScheme(dark: Boolean, amoled: Boolean, accent: AccentColor): ColorScheme {
    val spec = accentSpec(accent)
    if (!dark) {
        return BaseLight.copy(
            primary = spec.lightPrimary,
            primaryContainer = spec.lightContainer,
            onPrimaryContainer = spec.lightOnContainer,
            surfaceTint = spec.lightPrimary
        )
    }
    // Tint the neutral surfaces a little with the accent so cards, bars and chips all belong together.
    val tint = if (amoled) 0.035f else 0.05f
    fun tinted(base: Color) = lerp(base, spec.darkPrimary, tint)
    val themed = BaseDark.copy(
        primary = spec.darkPrimary,
        onPrimary = spec.darkOnPrimary,
        primaryContainer = spec.darkContainer,
        onPrimaryContainer = spec.darkOnContainer,
        secondaryContainer = spec.darkSecondaryContainer,
        onSecondaryContainer = spec.darkOnSecondaryContainer,
        surfaceTint = spec.darkPrimary,
        surfaceVariant = tinted(BaseDark.surfaceVariant),
        surfaceContainerLow = tinted(BaseDark.surfaceContainerLow),
        surfaceContainer = tinted(BaseDark.surfaceContainer),
        surfaceContainerHigh = tinted(BaseDark.surfaceContainerHigh),
        surfaceContainerHighest = tinted(BaseDark.surfaceContainerHighest),
        outlineVariant = tinted(BaseDark.outlineVariant)
    )
    if (!amoled) return themed
    // AMOLED: true black behind everything, but containers keep a deep shade of the accent
    // (not the bright mid-tones) so the black does not make the coloured parts look pasted on.
    val black = Color(0xFF000000)
    return themed.copy(
        background = black,
        surface = black,
        surfaceDim = black,
        primaryContainer = lerp(spec.darkContainer, black, 0.38f),
        secondaryContainer = lerp(spec.darkSecondaryContainer, black, 0.15f),
        surfaceVariant = lerp(Color(0xFF131418), spec.darkPrimary, tint),
        surfaceContainerLowest = black,
        surfaceContainerLow = lerp(Color(0xFF07080A), spec.darkPrimary, tint),
        surfaceContainer = lerp(Color(0xFF0C0D10), spec.darkPrimary, tint),
        surfaceContainerHigh = lerp(Color(0xFF131418), spec.darkPrimary, tint),
        surfaceContainerHighest = lerp(Color(0xFF1B1D22), spec.darkPrimary, tint),
        outlineVariant = lerp(Color(0xFF2A2C32), spec.darkPrimary, tint)
    )
}

internal val LibreShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

// ---------------------------------------------------------------------------------------------
// Typography: slightly heavier headings, tighter tracking on big text, airy body text.
// ---------------------------------------------------------------------------------------------

internal val LibreTypography = Typography(
    displaySmall = TextStyle(fontSize = 38.sp, lineHeight = 46.sp, fontWeight = FontWeight.Medium, letterSpacing = (-0.6).sp),
    headlineLarge = TextStyle(fontSize = 32.sp, lineHeight = 40.sp, fontWeight = FontWeight.Medium, letterSpacing = (-0.4).sp),
    headlineMedium = TextStyle(fontSize = 28.sp, lineHeight = 36.sp, fontWeight = FontWeight.Normal, letterSpacing = (-0.3).sp),
    headlineSmall = TextStyle(fontSize = 22.sp, lineHeight = 28.sp, fontWeight = FontWeight.Medium, letterSpacing = (-0.1).sp),
    titleLarge = TextStyle(fontSize = 20.sp, lineHeight = 26.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.sp),
    titleMedium = TextStyle(fontSize = 16.sp, lineHeight = 22.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.1.sp),
    titleSmall = TextStyle(fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.1.sp),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.Normal, letterSpacing = 0.2.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 21.sp, fontWeight = FontWeight.Normal, letterSpacing = 0.15.sp),
    bodySmall = TextStyle(fontSize = 12.sp, lineHeight = 17.sp, fontWeight = FontWeight.Normal, letterSpacing = 0.25.sp),
    labelLarge = TextStyle(fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.1.sp),
    labelMedium = TextStyle(fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.4.sp),
    labelSmall = TextStyle(fontSize = 11.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.4.sp)
)
// ---------------------------------------------------------------------------------------------
// Motion. One switch in Settings scales every animation: full, reduced (shorter) or off.
// ---------------------------------------------------------------------------------------------

internal val LocalMotion = compositionLocalOf { MotionLevel.FULL }

internal fun MotionLevel.factor(): Float = when (this) {
    MotionLevel.FULL -> 1f
    MotionLevel.REDUCED -> 0.45f
    MotionLevel.OFF -> 0f
}

internal fun MotionLevel.ms(duration: Int): Int = (duration * factor()).toInt()

/**
 * Entrance animation: the element fades in and slides up a little the first time it is shown.
 * The "already shown" flag is saved, so scrolling does not replay it. Use on a few items only.
 */
internal fun Modifier.appear(index: Int = 0): Modifier = composed {
    val level = LocalMotion.current
    var shown by rememberSaveable { mutableStateOf(level == MotionLevel.OFF) }
    val progress by animateFloatAsState(
        targetValue = if (shown) 1f else 0f,
        animationSpec = tween(durationMillis = level.ms(380), easing = FastOutSlowInEasing),
        label = "appear"
    )
    LaunchedEffect(Unit) {
        if (!shown) {
            delay(level.ms(index.coerceIn(0, 8) * 50).toLong())
            shown = true
        }
    }
    graphicsLayer {
        alpha = progress
        translationY = (1f - progress) * 28.dp.toPx()
    }
}

/** Short fade-in whenever [key] changes (switching a tab or filter), skipping the first composition. */
internal fun Modifier.fadeOnChange(key: Any?): Modifier = composed {
    val level = LocalMotion.current
    val alpha = remember { Animatable(1f) }
    var first by remember { mutableStateOf(true) }
    LaunchedEffect(key) {
        if (first) { first = false; return@LaunchedEffect }
        if (level == MotionLevel.OFF) return@LaunchedEffect
        alpha.snapTo(0.25f)
        alpha.animateTo(1f, tween(level.ms(300), easing = FastOutSlowInEasing))
    }
    graphicsLayer { this.alpha = alpha.value }
}

/** Clickable card with a springy press effect and the app's tonal container colour. */
@Composable
internal fun AppCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: CardColors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
    content: @Composable ColumnScope.() -> Unit
) {
    val level = LocalMotion.current
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && level != MotionLevel.OFF) 0.97f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "press-scale"
    )
    Card(
        onClick = onClick,
        modifier = modifier.graphicsLayer { scaleX = scale; scaleY = scale },
        colors = colors,
        interactionSource = source,
        content = content
    )
}

/** Large section title with an optional round "open" button, as in the reference app. */
@Composable
internal fun SectionHeader(title: String, modifier: Modifier = Modifier, onClick: (() -> Unit)? = null) {
    Row(modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(1f))
        if (onClick != null) {
            Box(
                Modifier.size(44.dp).clip(CircleShape).background(MaterialTheme.colorScheme.surfaceContainerHigh).clickable(onClick = onClick),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null) }
        }
    }
}

/** Pill-shaped search field. */
@Composable
internal fun PillSearchField(value: String, onValueChange: (String) -> Unit, placeholder: String, modifier: Modifier = Modifier) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder) },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        trailingIcon = {
            if (value.isNotEmpty()) IconButton(onClick = { onValueChange("") }) { Icon(Icons.Default.Close, contentDescription = null) }
        },
        singleLine = true,
        shape = RoundedCornerShape(32.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/** Number that counts up from zero the first time it appears and animates on every change. */
@Composable
internal fun AnimatedCount(value: Int, style: TextStyle, modifier: Modifier = Modifier, color: Color = Color.Unspecified, suffix: String = "") {
    val level = LocalMotion.current
    // Saveable, so the count-up plays once per app start and not on every tab switch.
    var target by rememberSaveable { mutableStateOf(if (level == MotionLevel.OFF) value else 0) }
    LaunchedEffect(value) { target = value }
    val shown by animateIntAsState(target, tween(level.ms(850), easing = FastOutSlowInEasing), label = "count")
    Text("$shown$suffix", style = style, color = color, modifier = modifier)
}

/** Thick rounded progress bar that fills smoothly. */
@Composable
internal fun AnimatedProgress(progress: Float, modifier: Modifier = Modifier, color: Color = MaterialTheme.colorScheme.primary, thickness: Dp = 8.dp) {
    val level = LocalMotion.current
    var target by remember { mutableStateOf(if (level == MotionLevel.OFF) progress.coerceIn(0f, 1f) else 0f) }
    LaunchedEffect(progress) { target = progress.coerceIn(0f, 1f) }
    val shown by animateFloatAsState(target, tween(level.ms(900), easing = FastOutSlowInEasing), label = "progress")
    LinearProgressIndicator(
        progress = { shown },
        modifier = modifier.fillMaxWidth().height(thickness).clip(CircleShape),
        color = color,
        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest
    )
}

/** Refresh button whose icon spins while a sync is running. */
@Composable
internal fun RefreshAction(refreshing: Boolean, onClick: () -> Unit) {
    val angle = if (refreshing) {
        val transition = rememberInfiniteTransition(label = "refresh")
        transition.animateFloat(0f, 360f, infiniteRepeatable(tween(900, easing = LinearEasing)), label = "refresh-angle").value
    } else 0f
    IconButton(onClick = onClick, enabled = !refreshing) {
        Icon(Icons.Default.Refresh, contentDescription = "Refresh", modifier = Modifier.graphicsLayer { rotationZ = angle })
    }
}

/** Badge colours for a grade: green for the best, blue, yellow, orange for the weakest. */
internal fun gradeBadgeColors(grade: GradeRecord): Pair<Color, Color> {
    val value = grade.numericValue
    return when {
        value == null -> Color(0xFF343B4D) to Color(0xFFDBE2F9)
        value >= 5.0 -> Color(0xFFA0D57B) to Color(0xFF173800)
        value >= 4.0 -> Color(0xFFAEC6FF) to Color(0xFF002E69)
        value >= 3.0 -> Color(0xFFFFD97A) to Color(0xFF3F2E00)
        value >= 2.0 -> Color(0xFFFFB68A) to Color(0xFF4A1E00)
        else -> Color(0xFFFB5B2D) to Color(0xFF2A0A00)
    }
}

/** Circular progress ring that sweeps smoothly; [content] is centred inside it. */
@Composable
internal fun ProgressRing(
    progress: Float,
    color: Color,
    modifier: Modifier = Modifier,
    thickness: Dp = 12.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val level = LocalMotion.current
    var target by remember { mutableStateOf(if (level == MotionLevel.OFF) progress.coerceIn(0f, 1f) else 0f) }
    LaunchedEffect(progress) { target = progress.coerceIn(0f, 1f) }
    val shown by animateFloatAsState(target, tween(level.ms(1100), easing = FastOutSlowInEasing), label = "ring")
    val track = MaterialTheme.colorScheme.surfaceContainerHighest
    Box(modifier, contentAlignment = Alignment.Center) {
        Canvas(Modifier.matchParentSize().padding(thickness / 2)) {
            val stroke = Stroke(width = thickness.toPx(), cap = StrokeCap.Round)
            drawArc(track, 0f, 360f, false, style = stroke, size = Size(size.width, size.height), topLeft = Offset.Zero)
            if (shown > 0.001f) drawArc(color, -90f, 360f * shown, false, style = stroke, size = Size(size.width, size.height), topLeft = Offset.Zero)
        }
        content()
    }
}

// ---------------------------------------------------------------------------------------------
// Scroll memory: a screen that is left and re-opened comes back at the same place, also when it
// was scrolled to the very bottom. The position is kept up to date while the user scrolls and
// changes caused only by the list being resized (the bottom bar hiding when a sub-screen opens
// makes the viewport taller and Compose then clamps the scroll) are ignored.
// ---------------------------------------------------------------------------------------------

private object ScrollMemory {
    val positions = HashMap<String, Triple<Int, Int, Boolean>>()
}

private data class ScrollSnapshot(val index: Int, val offset: Int, val total: Int, val viewport: Int, val atEnd: Boolean)

/** Forget a remembered scroll position (a screen opened afresh should start at the top). */
internal fun forgetScroll(key: String) { ScrollMemory.positions.remove(key) }

@Composable
internal fun rememberPersistedListState(key: String): LazyListState {
    val saved = remember(key) { ScrollMemory.positions[key] }
    val state = rememberLazyListState(saved?.first ?: 0, saved?.second ?: 0)
    LaunchedEffect(key) {
        if (saved != null) {
            // Wait until the list has a real size, then put it back where it was.
            snapshotFlow { state.layoutInfo.totalItemsCount > 0 && state.layoutInfo.viewportSize.height > 0 }.first { it }
            withFrameNanos { }
            withFrameNanos { }
            if (saved.third) {
                state.scrollToItem(state.layoutInfo.totalItemsCount - 1)
                state.scrollBy(1_000_000f)
            } else {
                state.scrollToItem(saved.first, saved.second)
            }
        }
        var lastViewport = -1
        snapshotFlow {
            ScrollSnapshot(
                index = state.firstVisibleItemIndex,
                offset = state.firstVisibleItemScrollOffset,
                total = state.layoutInfo.totalItemsCount,
                viewport = state.layoutInfo.viewportSize.height,
                atEnd = state.canScrollBackward && !state.canScrollForward
            )
        }.collect { snap ->
            val viewportStable = lastViewport == -1 || snap.viewport == lastViewport
            if (snap.total > 0 && snap.viewport > 0 && viewportStable) {
                ScrollMemory.positions[key] = Triple(snap.index, snap.offset, snap.atEnd)
            }
            if (snap.viewport > 0) lastViewport = snap.viewport
        }
    }
    return state
}