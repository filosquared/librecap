package com.filiplopes.librecap

import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.foundation.combinedClickable
import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.SideEffect
import androidx.compose.animation.AnimatedContent
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.History
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ButtonDefaults
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.spring
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.Brush
import androidx.compose.material.icons.filled.NorthEast
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Palette
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Grade
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.unit.IntOffset
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.ui.draw.rotate
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Forward
import androidx.compose.material.icons.automirrored.filled.Reply
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.AssignmentLate
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Grade
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.NoteAlt
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Today
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.core.view.WindowCompat
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.time.temporal.TemporalAdjusters
import java.util.Locale

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<SchoolViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.attributes = window.attributes.apply {
            preferredRefreshRate = 120f
        }
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent { LibreCapRoot(viewModel) }
    }
}

private enum class Route { HOME, GRADES, SCHEDULE, MESSAGES, MORE, HOMEWORK, ATTENDANCE, CALENDAR, REMARKS, SETTINGS, GRADE_DETAIL, LESSON_DETAIL, HOMEWORK_DETAIL, MESSAGE_DETAIL, NEW_MESSAGE }

private val mainRoutes = setOf(Route.HOME, Route.GRADES, Route.SCHEDULE, Route.MESSAGES, Route.MORE)

private fun AppLanguage.text(english: String, polish: String): String = if (this == AppLanguage.POLISH) polish else english

@Composable
private fun LibreCapTheme(appearance: AppAppearance, amoled: Boolean, accent: AccentColor, motion: MotionLevel, content: @Composable () -> Unit) {
    val dark = when (appearance) {
        AppAppearance.DARK -> true
        AppAppearance.LIGHT -> false
        AppAppearance.SYSTEM -> androidx.compose.foundation.isSystemInDarkTheme()
    }
    MaterialTheme(
        colorScheme = remember(dark, amoled, accent) { libreColorScheme(dark, amoled, accent) },
        shapes = LibreShapes,
        typography = LibreTypography,
        content = {
            val view = LocalView.current
            val window = (view.context as? Activity)?.window

            SideEffect {
                window?.let {
                    it.statusBarColor = Color.Transparent.toArgb()
                    it.navigationBarColor = Color.Transparent.toArgb()
                    if (android.os.Build.VERSION.SDK_INT >= 29) {
                        it.isNavigationBarContrastEnforced = false
                        it.isStatusBarContrastEnforced = false
                    }
                    WindowCompat.getInsetsController(it, view).apply {
                        isAppearanceLightStatusBars = !dark
                        isAppearanceLightNavigationBars = !dark
                    }
                }
            }

            androidx.compose.runtime.CompositionLocalProvider(LocalMotion provides motion) { content() }
        }
    )
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
private fun LibreCapRoot(viewModel: SchoolViewModel) {
    val ui = viewModel.state.value
    LibreCapTheme(ui.appearance, ui.amoled, ui.accent, ui.motion) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
            val root = when {
                !ui.ready -> RootScreen.LOADING
                !ui.authenticated -> RootScreen.LOGIN
                else -> RootScreen.APP
            }
            var renderedRoot by remember { mutableStateOf(root) }
            var rootOpacity by remember { mutableStateOf(1f) }
            val animatedRootOpacity = animateFloatAsState(rootOpacity, tween(70), label = "root-fade")
            LaunchedEffect(root) {
                if (renderedRoot == root) return@LaunchedEffect
                rootOpacity = 0.86f
                withFrameNanos { }
                renderedRoot = root
                rootOpacity = 1f
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = animatedRootOpacity.value }
            ) {
                when (renderedRoot) {
                    RootScreen.LOADING -> Box(Modifier.fillMaxSize().safeDrawingPadding()) { LoadingScreen(ui.language) }
                    RootScreen.LOGIN -> Box(Modifier.fillMaxSize().safeDrawingPadding()) { LoginScreen(ui, viewModel) }
                    RootScreen.APP -> AuthenticatedApp(ui, viewModel)
                }
            }
        }
    }
}

private enum class RootScreen { LOADING, LOGIN, APP }

@Composable
private fun LoadingScreen(language: AppLanguage) {
    val motion = LocalMotion.current
    val pulse = if (motion == MotionLevel.OFF) 1f else rememberInfiniteTransition(label = "loading").animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(tween(950, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "loading-pulse"
    ).value
    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Box(
                Modifier.size(84.dp).graphicsLayer { scaleX = pulse; scaleY = pulse }.clip(RoundedCornerShape(28.dp)).background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Default.School, null, Modifier.size(46.dp), tint = MaterialTheme.colorScheme.onPrimaryContainer) }
            Text(language.text("Connecting…", "Łączenie…"), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun LoginScreen(ui: SchoolUiState, viewModel: SchoolViewModel) {
    var username by rememberSaveable { mutableStateOf(ui.username) }
    var password by rememberSaveable { mutableStateOf("") }
    val focus = LocalFocusManager.current
    val lang = ui.language
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 48.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column(Modifier.appear(0)) {
                Box(Modifier.size(76.dp).clip(RoundedCornerShape(24.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.School, null, Modifier.size(42.dp), tint = MaterialTheme.colorScheme.onPrimaryContainer)
                }
                Spacer(Modifier.height(20.dp))
                Text(lang.text("Welcome to LibreCap", "Witaj w LibreCap"), style = MaterialTheme.typography.headlineLarge)
                Text(lang.text("Your local-first school journal", "Twój lokalny dziennik szkolny"), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        item {
            Text(lang.text("School account", "Konto szkolne"), style = MaterialTheme.typography.titleLarge, modifier = Modifier.appear(1))
            Text(lang.text("Use the school-issued Synergia login, not an email address.", "Użyj szkolnego loginu Synergia, nie adresu e-mail."), color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp, bottom = 12.dp))
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text(lang.text("School login", "Login szkolny")) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii, imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(onNext = { focus.clearFocus() }),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().appear(2)
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text(lang.text("Password", "Hasło")) },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Go),
                keyboardActions = KeyboardActions(onGo = { focus.clearFocus(); viewModel.login(username, password) }),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().appear(3)
            )
        }
        if (ui.error != null) {
            item {
                ErrorCard(
                    message = ui.error,
                    language = lang,
                    onRetry = { if (password.isNotEmpty()) viewModel.login(username, password) else viewModel.retry() }
                )
            }
        }
        item {
            Button(
                onClick = { focus.clearFocus(); viewModel.login(username, password) },
                enabled = username.isNotBlank() && password.isNotEmpty() && !ui.syncing,
                shape = RoundedCornerShape(28.dp),
                modifier = Modifier.fillMaxWidth().height(56.dp).appear(4)
            ) { Text(if (ui.syncing) lang.text("Signing in…", "Logowanie…") else lang.text("Sign in", "Zaloguj się")) }
            Text(lang.text("Your password is stored only on this device in secure storage.", "Hasło jest przechowywane wyłącznie na tym urządzeniu w bezpiecznym magazynie."), color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 12.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
private fun AuthenticatedApp(ui: SchoolUiState, viewModel: SchoolViewModel) {
    var route by rememberSaveable { mutableStateOf(Route.HOME) }
    var selectedId by rememberSaveable { mutableStateOf("") }
    val saveableStateHolder = androidx.compose.runtime.saveable.rememberSaveableStateHolder()
    // Where the "back" of a sub-screen (Homework, Attendance, Settings...) leads: the tab it was opened from.
    var backTarget by rememberSaveable { mutableStateOf(Route.MORE) }
    val messageSubroute = route == Route.MESSAGES && selectedId in setOf(MessageFolder.ANNOUNCEMENTS.name, MessageFolder.NOTES.name)
    val messageParentFolder = ui.data.messages.firstOrNull { it.id == selectedId }?.folder
        ?.takeIf { it == MessageFolder.ANNOUNCEMENTS || it == MessageFolder.NOTES }
        ?.name
        .orEmpty()
    // Messages opened from the Home tile goes back to Home instead of leaving the app.
    var messagesFromHome by rememberSaveable { mutableStateOf(false) }
    BackHandler(enabled = route !in mainRoutes || messageSubroute || (route == Route.MESSAGES && messagesFromHome)) {
        when (route) {
            Route.MESSAGES -> {
                selectedId = ""
                route = if (messageSubroute) Route.MORE else Route.HOME
                messagesFromHome = false
            }
            Route.HOMEWORK, Route.ATTENDANCE, Route.CALENDAR, Route.REMARKS, Route.SETTINGS -> {
                selectedId = ""
                route = backTarget
            }
            Route.GRADE_DETAIL -> {
                route = if (selectedId.startsWith("home:")) Route.HOME else Route.GRADES
                selectedId = ""
            }
            Route.LESSON_DETAIL -> {
                selectedId = ""
                route = Route.SCHEDULE
            }
            Route.HOMEWORK_DETAIL -> {
                route = if (selectedId.startsWith("cal:")) Route.CALENDAR else Route.HOMEWORK
                selectedId = ""
            }
            Route.MESSAGE_DETAIL -> {
                selectedId = messageParentFolder
                route = Route.MESSAGES
            }
            Route.NEW_MESSAGE -> {
                selectedId = ""
                route = Route.MESSAGES
            }
            else -> {
                selectedId = ""
                route = Route.HOME
            }
        }
    }
    val go: (Route, String) -> Unit = remember {
        { requested, id ->
            val leavingSubScreen = route.depth() == 1 && requested == Route.MORE
            val next = if (leavingSubScreen) backTarget else requested
            if (next.depth() == 1 && route.depth() == 0) {
                // Opening a sub-screen afresh: remember where we came from and start it at the top.
                backTarget = route
                saveableStateHolder.removeState(next.name + ":")
                forgetScroll(next.name.lowercase())
            }
            if (requested == Route.MESSAGES && id == "home") messagesFromHome = true
            selectedId = if (leavingSubScreen || id == "home") "" else id
            route = next
        }
    }
    // The bottom bar is an overlay and every screen reserves its own bottom space. This keeps a
    // screen's viewport size constant while it animates out, so its scroll position is never clamped
    // (the old "list jumps to top while a sub-screen opens" flash).
    var barHeightPx by remember { mutableIntStateOf(0) }
    val density = LocalDensity.current
    Scaffold { padding ->
        val navInset = padding.calculateBottomPadding()
        val barPad = if (barHeightPx > 0) with(density) { barHeightPx.toDp() } else 80.dp + navInset
        val bottomReserve by animateDpAsState(
            if (route in mainRoutes) barPad else navInset,
            tween(ui.motion.ms(260), easing = FastOutSlowInEasing),
            label = "bottom-reserve"
        )
        Box(Modifier.fillMaxSize().padding(top = padding.calculateTopPadding())) {
            AnimatedContent(
                targetState = NavState(route, selectedId),
                modifier = Modifier.fillMaxSize(),
                transitionSpec = {
                    val from = initialState.route
                    val to = targetState.route
                    val slide = tween<IntOffset>(ui.motion.ms(320), easing = FastOutSlowInEasing)
                    val noResize = SizeTransform(clip = false) { _, _ -> snap() }
                    when {
                        ui.motion == MotionLevel.OFF -> (EnterTransition.None togetherWith ExitTransition.None).using(noResize)
                        ui.motion == MotionLevel.REDUCED -> (fadeIn(tween(ui.motion.ms(260))) togetherWith fadeOut(tween(ui.motion.ms(140)))).using(noResize)
                        from == to -> (fadeIn(tween(180)) togetherWith fadeOut(tween(110))).using(noResize)
                        to.depth() > from.depth() ->
                            ((slideInHorizontally(slide) { it / 6 } + fadeIn(tween(240))) togetherWith
                                (slideOutHorizontally(slide) { -it / 10 } + fadeOut(tween(140)))).using(noResize)
                        to.depth() < from.depth() ->
                            ((slideInHorizontally(slide) { -it / 10 } + fadeIn(tween(240))) togetherWith
                                (slideOutHorizontally(slide) { it / 6 } + fadeOut(tween(140)))).using(noResize)
                        else -> {
                            // Tab to tab: light, direction-aware shift + cross-fade. No scaling (it re-rasterises the whole screen).
                            val dir = if (mainRoutes.indexOf(to) >= mainRoutes.indexOf(from)) 1 else -1
                            val shift = tween<IntOffset>(ui.motion.ms(280), easing = FastOutSlowInEasing)
                            ((slideInHorizontally(shift) { dir * (it / 12) } + fadeIn(tween(ui.motion.ms(220), delayMillis = 30, easing = LinearOutSlowInEasing))) togetherWith
                                (slideOutHorizontally(shift) { -dir * (it / 16) } + fadeOut(tween(ui.motion.ms(110), easing = FastOutLinearInEasing)))).using(noResize)
                        }
                    }
                },
                label = "route"
            ) { state ->
                Box(Modifier.fillMaxSize().padding(bottom = if (state.route in mainRoutes) barPad else navInset)) {
                    saveableStateHolder.SaveableStateProvider(state.route.name + ":" + state.id) {
                        RouteHost(state.route, ui, viewModel, state.id, go)
                    }
                }
            }
            Box(Modifier.align(Alignment.BottomCenter).padding(bottom = bottomReserve)) {
                AnimatedVisibility(
                    visible = ui.error != null,
                    enter = fadeIn(tween(ui.motion.ms(220))) + expandVertically(tween(ui.motion.ms(260))),
                    exit = fadeOut(tween(ui.motion.ms(120))) + shrinkVertically(tween(ui.motion.ms(200)))
                ) {
                    ui.error?.let {
                        ErrorCard(
                            message = it,
                            language = ui.language,
                            onRetry = viewModel::retry,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }
            AnimatedVisibility(
                visible = route in mainRoutes,
                modifier = Modifier.align(Alignment.BottomCenter),
                enter = slideInVertically(tween(ui.motion.ms(260), easing = FastOutSlowInEasing)) { it } + fadeIn(tween(ui.motion.ms(200))),
                exit = slideOutVertically(tween(ui.motion.ms(200), easing = FastOutLinearInEasing)) { it } + fadeOut(tween(ui.motion.ms(160)))
            ) {
                Box(Modifier.onSizeChanged { barHeightPx = it.height }) {
                    BottomBar(route, ui.language) { messagesFromHome = false; selectedId = ""; route = it }
                }
            }
        }
    }
}

@Composable
private fun BottomBar(route: Route, language: AppLanguage, select: (Route) -> Unit) {
    val items = remember(language) {
        listOf(
            NavItem(Route.HOME, language.text("Home", "Główna"), Icons.Filled.Home, Icons.Outlined.Home),
            NavItem(Route.GRADES, language.text("Grades", "Oceny"), Icons.Filled.Grade, Icons.Outlined.Grade),
            NavItem(Route.SCHEDULE, language.text("Schedule", "Plan"), Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
            NavItem(Route.MESSAGES, language.text("Messages", "Wiadomości"), Icons.Filled.Email, Icons.Outlined.Email),
            NavItem(Route.MORE, language.text("More", "Więcej"), Icons.Filled.MoreHoriz, Icons.Outlined.MoreHoriz)
        )
    }
    NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainer, tonalElevation = 0.dp) {
        items.forEach { item ->
            val selected = route == item.route
            NavigationBarItem(
                selected = selected,
                onClick = { select(item.route) },
                icon = { Icon(if (selected) item.filled else item.outlined, item.label) },
                label = { Text(item.label, maxLines = 1, softWrap = false, style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.sp)) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                    selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    selectedTextColor = MaterialTheme.colorScheme.onSurface,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

private data class NavItem(val route: Route, val label: String, val filled: ImageVector, val outlined: ImageVector)

private data class NavState(val route: Route, val id: String)

private fun Route.depth(): Int = when (this) {
    in mainRoutes -> 0
    Route.HOMEWORK, Route.ATTENDANCE, Route.CALENDAR, Route.REMARKS, Route.SETTINGS -> 1
    else -> 2
}

@Composable
private fun RouteHost(
    route: Route,
    ui: SchoolUiState,
    viewModel: SchoolViewModel,
    selectedId: String,
    go: (Route, String) -> Unit
) {
    RouteContent(route, ui, viewModel, selectedId, go)
}

@Composable
private fun RouteContent(
    route: Route,
    ui: SchoolUiState,
    viewModel: SchoolViewModel,
    selectedId: String,
    go: (Route, String) -> Unit
) {
    when (route) {
        Route.HOME -> HomeScreen(ui, viewModel, { go(Route.HOMEWORK, "") }, { go(Route.ATTENDANCE, "") }, { go(Route.MESSAGES, "home") }, { go(Route.LESSON_DETAIL, it) }, { go(Route.GRADES, "") }, { go(Route.GRADE_DETAIL, "home:$it") })
        Route.GRADES -> GradesScreen(ui, viewModel) { go(Route.GRADE_DETAIL, it) }
        Route.SCHEDULE -> ScheduleScreen(ui, viewModel) { go(Route.LESSON_DETAIL, it) }
        Route.MESSAGES -> MessagesScreen(
            ui,
            viewModel,
            initialFolder = when (selectedId) {
                MessageFolder.ANNOUNCEMENTS.name -> MessageFolder.ANNOUNCEMENTS
                MessageFolder.NOTES.name -> MessageFolder.NOTES
                else -> MessageFolder.INBOX
            },
            open = { go(Route.MESSAGE_DETAIL, it) },
            newMessage = { viewModel.clearDraft(); go(Route.NEW_MESSAGE, "") }
        )
        Route.NEW_MESSAGE -> NewMessageScreen(ui, viewModel, { viewModel.clearDraft(); go(Route.MESSAGES, "") }) {
            viewModel.clearDraft()
            viewModel.clearMessageAction()
            go(Route.MESSAGES, "")
            viewModel.sync()
        }
        Route.MORE -> MoreScreen(ui, viewModel, { go(it, "") }) { folder -> go(Route.MESSAGES, folder.name) }
        Route.HOMEWORK -> HomeworkScreen(ui, viewModel, { go(Route.MORE, "") }) { go(Route.HOMEWORK_DETAIL, it) }
        Route.ATTENDANCE -> AttendanceScreen(ui, viewModel) { go(Route.MORE, "") }
        Route.CALENDAR -> CalendarScreen(ui, viewModel, { go(Route.MORE, "") }) { go(Route.HOMEWORK_DETAIL, "cal:$it") }
        Route.REMARKS -> RemarksScreen(ui, viewModel) { go(Route.MORE, "") }
        Route.SETTINGS -> SettingsScreen(ui, viewModel) { go(Route.MORE, "") }
        Route.GRADE_DETAIL -> ui.data.grades.firstOrNull { it.id == selectedId.removePrefix("home:") }?.let { DetailScaffold(ui.language.text("Grade", "Ocena"), { go(if (selectedId.startsWith("home:")) Route.HOME else Route.GRADES, "") }) { GradeDetail(it, ui.language) } }
        Route.LESSON_DETAIL -> findLesson(ui.data, selectedId)?.let { lesson -> DetailScaffold(ui.language.text("Lesson", "Lekcja"), { go(Route.SCHEDULE, "") }) { LessonDetail(lesson, ui, viewModel) } }
        Route.HOMEWORK_DETAIL -> {
            val fromCalendar = selectedId.startsWith("cal:")
            ui.data.homeworks.firstOrNull { it.id == selectedId.removePrefix("cal:") }?.let {
                DetailScaffold(if (it.isAssessment) ui.language.text("Test", "Sprawdzian") else ui.language.text("Homework", "Zadanie"), { go(if (fromCalendar) Route.CALENDAR else Route.HOMEWORK, "") }) { HomeworkDetail(it, ui, viewModel) }
            }
        }
        Route.MESSAGE_DETAIL -> ui.data.messages.firstOrNull { it.id == selectedId }?.let { message ->
            val folderId = message.folder.takeIf { it == MessageFolder.ANNOUNCEMENTS || it == MessageFolder.NOTES }?.name.orEmpty()
            MessageDetailScreen(message, ui, viewModel, { go(Route.NEW_MESSAGE, "") }) { go(Route.MESSAGES, folderId) }
        }
    }
}

@Composable
private fun ScreenTopBar(
    title: String,
    back: Boolean = false,
    onBack: (() -> Unit)? = null,
    onRefresh: (() -> Unit)? = null,
    refreshing: Boolean = false,
    actions: @Composable (() -> Unit)? = null,
    subtitle: String? = null
) {
    Column {
        Row(
            Modifier.fillMaxWidth().height(72.dp).padding(start = if (back) 4.dp else 20.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (back) IconButton(onClick = { onBack?.invoke() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
            Column(Modifier.weight(1f).padding(start = if (back) 4.dp else 0.dp), verticalArrangement = Arrangement.Center) {
                Text(
                    title,
                    style = if (subtitle != null) MaterialTheme.typography.titleLarge else MaterialTheme.typography.headlineMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (subtitle != null) {
                    Text(
                        subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            actions?.invoke()
            onRefresh?.let { RefreshAction(refreshing, it) }
        }
        val barAlpha by animateFloatAsState(if (refreshing) 1f else 0f, tween(260), label = "sync-bar")
        Box(Modifier.fillMaxWidth().height(3.dp)) {
            if (barAlpha > 0.01f) {
                LinearProgressIndicator(
                    Modifier.fillMaxWidth().graphicsLayer { alpha = barAlpha },
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = Color.Transparent
                )
            }
        }
    }
}

@Composable
private fun DetailScaffold(title: String, onBack: () -> Unit, content: @Composable () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(title, back = true, onBack = onBack)
        content()
    }
}

@Composable
private fun HomeScreen(ui: SchoolUiState, viewModel: SchoolViewModel, homework: () -> Unit, attendance: () -> Unit, messages: () -> Unit, openLesson: (String) -> Unit, openGrades: () -> Unit, openGrade: (String) -> Unit) {
    val lang = ui.language
    val uriHandler = LocalUriHandler.current
    val assessmentCount = remember(ui.data.homeworks) { ui.data.homeworks.count { it.isAssessment } }
    val messageCount = remember(ui.data.messages) { ui.data.messages.count { !it.isLikelyHeaderRow } }
    val absenceCount = remember(ui.data.attendances) { ui.data.attendances.count { !it.isPresence } }
    var showUpdatePrompt by remember {
        mutableStateOf(ui.availableUpdate != null && viewModel.updatePromptHandledTag != ui.availableUpdate.tagName)
    }
    LaunchedEffect(ui.availableUpdate?.tagName) {
        val tag = ui.availableUpdate?.tagName
        if (tag != null && viewModel.updatePromptHandledTag != tag) showUpdatePrompt = true
    }
    LaunchedEffect(showUpdatePrompt) {
        if (showUpdatePrompt) viewModel.updatePromptHandledTag = ui.availableUpdate?.tagName
    }
    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(
            ui.data.profile?.fullName ?: "LibreCap",
            onRefresh = viewModel::sync,
            refreshing = ui.syncing,
            subtitle = ui.data.profile?.let { "${lang.text("Class", "Klasa")} ${it.className}" }
        )
        val latestGrades = remember(ui.data.grades) { ui.data.grades.sortedByDescending { it.addedDate }.take(5) }
        val today = LocalDate.now()
        val now = LocalTime.now()
        val nowMin = now.hour * 60 + now.minute
        val lessons = ui.data.timetable?.days?.get(today.dayOfWeek.getDisplayName(TextStyle.FULL, Locale.ENGLISH)).orEmpty()
            .filter { it.effectiveDate.isBlank() || it.effectiveDate == today.toString() }
        val remaining = lessons.filter { it.endMinutes()?.let { end -> end > nowMin } ?: true }
        val locale = if (lang == AppLanguage.POLISH) Locale("pl", "PL") else Locale.ENGLISH
        LazyColumn(state = rememberPersistedListState("home"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ui.availableUpdate?.let { release ->
                item { UpdateCard(release, lang) { uriHandler.openUri(release.installUrl) } }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SummaryCard(lang.text("Tests", "Testy"), assessmentCount.toString(), Icons.Default.Checklist, Color(0xFF8455C7), homework, Modifier.weight(1f))
                    SummaryCard(lang.text("Homework", "Zadania"), ui.data.homeworks.size.toString(), Icons.AutoMirrored.Filled.Assignment, Color(0xFFE78225), homework, Modifier.weight(1f))
                    SummaryCard(lang.text("Messages", "Poczta"), messageCount.toString(), Icons.Default.Email, Color(0xFF299A91), messages, Modifier.weight(1f))
                    SummaryCard(lang.text("Attendance", "Obecność"), absenceCount.toString(), Icons.Default.EventAvailable, Color(0xFFD45151), attendance, Modifier.weight(1f))
                }
            }
            if (latestGrades.isNotEmpty()) {
                item {
                    HomeHeader(lang.text("Latest grades", "Ostatnie oceny"), lang.text("See all", "Wszystkie"), openGrades)
                }
                items(latestGrades, key = { "grade-${it.id}" }) { grade -> HomeGradeCard(grade, ui) { openGrade(grade.id) } }
            }
            item {
                HomeHeader(
                    lang.text("Today", "Dziś"),
                    today.format(DateTimeFormatter.ofPattern("EEEE, d MMM", locale)).replaceFirstChar { it.uppercase() } +
                        if (remaining.isNotEmpty()) " \u00b7 ${remaining.size} ${lang.text("left", "pozostało")}" else ""
                )
            }
            if (remaining.isEmpty()) {
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer), modifier = Modifier.fillMaxWidth()) {
                        Text(
                            if (lessons.isEmpty()) lang.text("No lessons today", "Dziś brak lekcji") else lang.text("All lessons are done for today", "Na dziś koniec lekcji"),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                items(remaining, key = { "lesson-${it.id}" }) { lesson ->
                    val start = lesson.startMinutes()
                    val end = lesson.endMinutes()
                    ScheduleLessonCard(lesson, ui, viewModel, start != null && end != null && nowMin in start until end) { openLesson(lesson.id) }
                }
            }
        }
    }
    ui.availableUpdate?.let { release ->
        if (showUpdatePrompt) {
            UpdateDialog(
                release = release,
                language = lang,
                onDismiss = { showUpdatePrompt = false },
                onInstall = {
                    showUpdatePrompt = false
                    uriHandler.openUri(release.installUrl)
                }
            )
        }
    }
}

@Composable
private fun ErrorCard(message: String, language: AppLanguage, onRetry: (() -> Unit)? = null, modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.ErrorOutline, null, tint = MaterialTheme.colorScheme.onErrorContainer)
                Text(
                    message,
                    Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            onRetry?.let {
                TextButton(onClick = it, modifier = Modifier.align(Alignment.End)) {
                    Text(language.text("Try again", "Spróbuj ponownie"))
                }
            }
        }
    }
}

@Composable
private fun UpdateCard(release: AppRelease, language: AppLanguage, openRelease: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Info, null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(10.dp))
                Text(
                    language.text("A new LibreCap version is available", "Dostępna jest nowa wersja LibreCap"),
                    fontWeight = FontWeight.SemiBold
                )
            }
            Text("${release.displayName} (${release.tagName})", style = MaterialTheme.typography.bodyMedium)
            Text(
                language.text(
                    "Open the release page to install the update.",
                    "Otwórz stronę wydania, aby zainstalować aktualizację."
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(onClick = openRelease) { Text(language.text("Install", "Zainstaluj")) }
        }
    }
}

@Composable
private fun UpdateDialog(
    release: AppRelease?,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onInstall: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                if (release == null) language.text("No new update", "Brak nowej aktualizacji")
                else language.text("New update available", "Dostępna nowa aktualizacja")
            )
        },
        text = {
            Text(
                if (release == null) language.text(
                    "You are using the latest version of LibreCap.",
                    "Masz najnowszą wersję LibreCap."
                ) else language.text(
                    "${release.displayName} is ready to install.",
                    "${release.displayName} jest gotowa do zainstalowania."
                )
            )
        },
        confirmButton = {
            if (release == null) {
                TextButton(onClick = onDismiss) { Text(language.text("OK", "OK")) }
            } else {
                Button(onClick = onInstall) { Text(language.text("Install", "Zainstaluj")) }
            }
        },
        dismissButton = {
            if (release != null) {
                TextButton(onClick = onDismiss) { Text(language.text("Not now", "Nie teraz")) }
            }
        }
    )
}
@Composable
private fun HomeHeader(title: String, detail: String, onClick: (() -> Unit)? = null) {
    Row(Modifier.fillMaxWidth().padding(start = 4.dp, end = 4.dp, top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        Text(
            detail,
            style = MaterialTheme.typography.labelMedium,
            color = if (onClick != null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = if (onClick != null) Modifier.clip(RoundedCornerShape(50)).clickable(onClick = onClick).padding(horizontal = 8.dp, vertical = 4.dp) else Modifier
        )
    }
}

@Composable
private fun HomeGradeCard(grade: GradeRecord, ui: SchoolUiState, onClick: () -> Unit) {
    val lang = ui.language
    val (badge, onBadge) = gradeBadgeColors(grade)
    val bar = subjectColor(ui, grade.subject)
    AppCard(onClick = onClick, modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
        Row(Modifier.height(IntrinsicSize.Min), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.width(5.dp).fillMaxHeight().background(bar))
            Row(Modifier.weight(1f).padding(horizontal = 12.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.size(38.dp).background(badge, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                    Text(grade.value, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, color = onBadge, maxLines = 1)
                }
                Column(Modifier.weight(1f)) {
                    Text(grade.subject, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(
                        listOf(grade.category.ifBlank { lang.text("Grade", "Ocena") }, if (grade.weight == "none") "" else "${lang.text("Weight", "Waga")} ${grade.weight}").filter(String::isNotBlank).joinToString(" \u00b7 "),
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                }
                Text(grade.addedDate.take(10).drop(5).split('-').reversed().joinToString("."), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun SummaryCard(title: String, value: String, icon: ImageVector, color: Color, onClick: () -> Unit, modifier: Modifier) {
    val container = MaterialTheme.colorScheme.surfaceContainer
    // A soft tint of the card's own colour fades into the neutral container, top to bottom.
    val tinted = remember(color, container) { Brush.verticalGradient(listOf(color.copy(alpha = 0.22f).compositeOver(container), container)) }
    AppCard(
        onClick = onClick,
        modifier = modifier.appear(kotlin.math.abs(title.hashCode()) % 4),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Column(
            Modifier.fillMaxWidth().aspectRatio(1f).background(tinted).padding(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
            val number = value.toIntOrNull()
            if (number != null) AnimatedCount(number, MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
            else Text(value, style = MaterialTheme.typography.titleLarge)
            Text(
                title,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun GradesScreen(ui: SchoolUiState, viewModel: SchoolViewModel, open: (String) -> Unit) {
    var semester by rememberSaveable { mutableStateOf(GradeSemester.FIRST) }
    val lang = ui.language
    val filtered = remember(ui.data.grades, semester) { ui.data.grades.filter { it.belongsTo(semester) } }
    val gradesBySubject = remember(filtered) { filtered.groupBy { it.subject }.toSortedMap() }
    val allSubjects = remember(ui.data.grades) { ui.data.grades.map { it.subject }.distinct().sorted() }
    var expanded by rememberSaveable { mutableStateOf(setOf<String>()) }
    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(lang.text("Grades", "Oceny"), onRefresh = viewModel::sync, refreshing = ui.syncing)
        PillSelector(
            listOf(lang.text("1st semester", "I półrocze"), lang.text("2nd semester", "II półrocze"), lang.text("All", "Wszystkie")),
            semester.ordinal
        ) { semester = GradeSemester.entries[it] }
        LazyColumn(state = rememberPersistedListState("grades"), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fadeOnChange(semester)) {
            item {
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f), horizontalAlignment = Alignment.Start) {
                            Text(lang.text("Average", "Średnia"), color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                            Text(filtered.weightedAcrossSubjects()?.let { "%.2f".format(it) } ?: "—", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                        Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(lang.text("Grades", "Ocen"), color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                            Text(filtered.size.toString(), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        }
                        Column(Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                            Text(lang.text("At risk", "Zagrożone"), color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                            val atRisk = filtered.groupBy { it.subject }.values.count { g -> (g.weightedAverage() ?: g.numericAverage())?.let { it < 2.0 } == true }
                            Text(atRisk.toString(), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = if (atRisk > 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            }
            if (filtered.isEmpty()) item { EmptyState(lang.text("No grades", "Brak ocen"), lang.text("No data for this semester.", "Brak danych dla tego półrocza."), Icons.AutoMirrored.Filled.MenuBook) }
            if (filtered.isNotEmpty()) item {
                Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(lang.text("Subjects", "Przedmioty"), style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                    Text(
                        "${gradesBySubject.size} ${lang.text("subjects", "przedmiotów")} \u00b7 ${filtered.size} ${lang.text("grades", "ocen")}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            items(gradesBySubject.entries.toList(), key = { it.key }) { (subject, grades) ->
                val color = subjectPalette[(allSubjects.indexOf(subject).coerceAtLeast(0)) % subjectPalette.size]
                SubjectGradeCard(
                    subject = subject,
                    grades = grades,
                    color = color,
                    expanded = subject in expanded,
                    language = lang,
                    onToggle = { expanded = if (subject in expanded) expanded - subject else expanded + subject },
                    open = open
                )
            }
        }
    }
}

private val subjectPalette = listOf(
    Color(0xFF3F5A99), Color(0xFF4A6FA5), Color(0xFF3E7C8A), Color(0xFF5865A8), Color(0xFF6A5F9E), Color(0xFF3F7B71),
    Color(0xFF7A5C8E), Color(0xFF52769A), Color(0xFF4C6E91), Color(0xFF64629F), Color(0xFF3B7189), Color(0xFF58729E)
)

@Composable
private fun SubjectGradeCard(
    subject: String,
    grades: List<GradeRecord>,
    color: Color,
    expanded: Boolean,
    language: AppLanguage,
    onToggle: () -> Unit,
    open: (String) -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    val chevron by androidx.compose.animation.core.animateFloatAsState(
        if (expanded) 180f else 0f,
        androidx.compose.animation.core.spring(dampingRatio = 1f, stiffness = 380f),
        label = "chevron"
    )
    val ordered = remember(grades) { grades.sortedByDescending { it.addedDate } }
    val average = remember(grades) { grades.weightedAverage() ?: grades.numericAverage() }
    val shown = ordered.take(4)
    val strip = remember(color) { Color.White.copy(alpha = 0.14f).compositeOver(color) }
    Column(
        Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(Modifier.clickable(onClick = onToggle)) {
            Row(Modifier.fillMaxWidth().background(color).padding(horizontal = 16.dp).height(54.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    average?.let { "%.2f".format(java.util.Locale.US, it).trimEnd('0').trimEnd('.') } ?: "—",
                    color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.SemiBold, letterSpacing = (-0.5).sp, maxLines = 1
                )
                Spacer(Modifier.weight(1f))
                shown.forEach { grade ->
                    Text(grade.value, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, modifier = Modifier.padding(start = 14.dp))
                }
                if (ordered.size > shown.size) Text("…", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 14.dp))
            }
            Row(Modifier.fillMaxWidth().background(strip).padding(horizontal = 16.dp, vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(subject, color = Color.White, style = MaterialTheme.typography.labelLarge, maxLines = 2, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                Icon(
                    Icons.Default.ExpandMore, null, tint = Color.White,
                    modifier = Modifier.size(18.dp).rotate(chevron)
                )
            }
        }
        AnimatedVisibility(
            visible = expanded,
            enter = androidx.compose.animation.expandVertically(
                androidx.compose.animation.core.tween(300, easing = androidx.compose.animation.core.FastOutSlowInEasing),
                expandFrom = Alignment.Top, clip = true
            ) + androidx.compose.animation.fadeIn(androidx.compose.animation.core.tween(220, delayMillis = 40)),
            exit = androidx.compose.animation.shrinkVertically(
                androidx.compose.animation.core.tween(240, easing = androidx.compose.animation.core.FastOutSlowInEasing),
                shrinkTowards = Alignment.Top, clip = true
            ) + androidx.compose.animation.fadeOut(androidx.compose.animation.core.tween(100))
        ) {
            Column(Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                ordered.forEach { grade -> androidx.compose.runtime.key(grade.id) { CompactGradeRow(grade, language) { open(grade.id) } } }
            }
        }
    }
}

/** Lightweight grade line used inside the expanded subject card: no card, no press animation, cheap to compose. */
@Composable
private fun CompactGradeRow(grade: GradeRecord, language: AppLanguage, onClick: () -> Unit) {
    val (badge, onBadge) = gradeBadgeColors(grade)
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(40.dp).background(badge, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Text(grade.value, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, color = onBadge, maxLines = 1)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(if (grade.category.isBlank()) language.text("Grade", "Ocena") else grade.category, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(
                listOf(grade.kindLabel(language), if (grade.weight == "none") language.text("No weight", "Bez wagi") else "${language.text("Weight", "Waga")} ${grade.weight}", grade.addedDate.take(10)).filter(String::isNotBlank).joinToString(" · "),
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis
            )
        }
        if (grade.isFinal) Icon(Icons.Default.Star, language.text("Final grade", "Ocena końcowa"), tint = Color(0xFFE59D24), modifier = Modifier.size(18.dp))
    }
}


@Composable
private fun GradeRow(grade: GradeRecord, language: AppLanguage, onClick: () -> Unit) {
    AppCard(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            val (badge, onBadge) = gradeBadgeColors(grade)
            Box(Modifier.size(52.dp).background(badge, RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) { Text(grade.value, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge, color = onBadge) }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(if (grade.category.isBlank()) language.text("Grade", "Ocena") else grade.category, fontWeight = FontWeight.Medium)
                Text(listOf(grade.kindLabel(language), if (grade.weight == "none") language.text("No weight", "Bez wagi") else "${language.text("Weight", "Waga")} ${grade.weight}", grade.teacher).filter(String::isNotBlank).joinToString(" · "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (grade.isFinal) Icon(Icons.Default.Star, language.text("Final grade", "Ocena końcowa"), tint = Color(0xFFE59D24))
        }
    }
}

private fun prettyDate(raw: String, language: AppLanguage, withTime: Boolean = false): String {
    val locale = if (language == AppLanguage.POLISH) Locale("pl", "PL") else Locale.ENGLISH
    val date = runCatching { LocalDate.parse(raw.trim().take(10)) }.getOrNull() ?: return raw
    val base = date.format(DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", locale)).replaceFirstChar { it.titlecase(locale) }
    val time = if (withTime) raw.trim().drop(11).take(5).takeIf { it.matches(Regex("\\d{2}:\\d{2}")) } else null
    return if (time != null) "$base, $time" else base
}

private fun relativeDay(date: LocalDate, language: AppLanguage): String {
    val days = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), date)
    return when {
        days == 0L -> language.text("Today", "Dzisiaj")
        days == 1L -> language.text("Tomorrow", "Jutro")
        days == -1L -> language.text("Yesterday", "Wczoraj")
        days > 1 -> language.text("In $days days", "Za $days dni")
        else -> language.text("${-days} days ago", "${-days} dni temu")
    }
}

@Composable
private fun GradeDetail(grade: GradeRecord, language: AppLanguage) {
    val (badge, onBadge) = gradeBadgeColors(grade)
    LazyColumn(contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            DetailHero(
                tint = badge,
                modifier = Modifier.appear(0),
                title = grade.category.ifBlank { language.text("Grade", "Ocena") },
                subtitle = grade.subject,
                pills = buildList {
                    grade.kindLabel(language).takeIf { it.isNotBlank() }?.let { add(it to badge) }
                    add((if (grade.numericWeight != null) language.text("Weight ", "Waga ") + grade.weight else language.text("No weight", "Bez wagi")) to Color(0xFFAEC6FF))
                    if (grade.semester.isNotBlank()) add(language.text("Semester ", "Półrocze ") + grade.semester to Color(0xFFBFC6DC))
                }
            ) {
                Box(Modifier.size(88.dp).clip(RoundedCornerShape(26.dp)).background(badge), contentAlignment = Alignment.Center) {
                    Text(grade.value, style = MaterialTheme.typography.displaySmall, color = onBadge, fontWeight = FontWeight.Bold, maxLines = 1)
                }
            }
        }
        item {
            InfoCard(Modifier.appear(1)) {
                InfoRow(Icons.Default.Person, language.text("Teacher", "Nauczyciel"), grade.teacher)
                InfoRow(Icons.Default.CalendarMonth, language.text("Added", "Dodano"), prettyDate(grade.addedDate, language, withTime = true))
                InfoRow(Icons.Default.Checklist, language.text("Counts toward average", "Wlicza się do średniej"), if (grade.countsTowardAverage) language.text("Yes", "Tak") else language.text("No", "Nie"), tint = MaterialTheme.colorScheme.tertiary)
            }
        }
        if (grade.comment.isNotBlank()) {
            item {
                InfoCard(Modifier.appear(2)) {
                    DetailSectionTitle(language.text("Comment", "Komentarz"), Icons.Default.NoteAlt)
                    Text(grade.comment, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
private fun ScheduleScreen(ui: SchoolUiState, viewModel: SchoolViewModel, open: (String) -> Unit) {
    val lang = ui.language
    val locale = if (lang == AppLanguage.POLISH) Locale("pl") else Locale.ENGLISH
    val calendarToday = LocalDate.now()
    val today = when (calendarToday.dayOfWeek) {
        DayOfWeek.SATURDAY, DayOfWeek.SUNDAY -> calendarToday.with(TemporalAdjusters.next(DayOfWeek.MONDAY))
        else -> calendarToday
    }
    var selectedDateText by rememberSaveable { mutableStateOf(today.toString()) }
    val selectedDate = remember(selectedDateText) {
        runCatching { LocalDate.parse(selectedDateText) }.getOrDefault(today).let { date ->
            if (date.dayOfWeek == DayOfWeek.SATURDAY || date.dayOfWeek == DayOfWeek.SUNDAY) {
                date.with(TemporalAdjusters.next(DayOfWeek.MONDAY))
            } else {
                date
            }
        }
    }
    val weekStart = selectedDate.with(DayOfWeek.MONDAY)
    val weekDays = remember(weekStart) { (0..4).map { weekStart.plusDays(it.toLong()) } }
    val month = YearMonth.from(selectedDate)
    var monthMenuExpanded by remember { mutableStateOf(false) }
    val monthChoices = remember(month) {
        (-6..6).map { month.plusMonths(it.toLong()) }
    }
    val weekLabelFormatter = remember(locale) { DateTimeFormatter.ofPattern("d MMM", locale) }
    val monthLabelFormatter = remember(locale) { DateTimeFormatter.ofPattern("LLLL yyyy", locale) }
    val timetable = ui.data.timetableWeeks[weekStart.toString()]
        ?: ui.data.timetable?.takeIf { it.weekStart == weekStart.toString() }
    val dayKey = selectedDate.dayOfWeek.getDisplayName(TextStyle.FULL, Locale.ENGLISH)
    val lessons = timetable?.days?.get(dayKey).orEmpty().filter {
        it.effectiveDate.isBlank() || it.effectiveDate == selectedDate.toString()
    }

    LaunchedEffect(weekStart, ui.authenticated, ui.ready, ui.syncing) {
        if (ui.ready && !ui.syncing) viewModel.loadTimetableWeek(weekStart)
    }

    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(lang.text("Schedule", "Plan lekcji"), onRefresh = viewModel::sync, refreshing = ui.syncing)
        LazyColumn(state = rememberPersistedListState("schedule"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { selectedDateText = selectedDate.minusWeeks(1).toString() }) {
                                Icon(Icons.Default.ChevronLeft, lang.text("Previous week", "Poprzedni tydzień"))
                            }
                            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    "${weekStart.format(weekLabelFormatter)} - ${weekStart.plusDays(6).format(weekLabelFormatter)}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Box(contentAlignment = Alignment.Center) {
                                    Row(
                                        Modifier.clip(RoundedCornerShape(50)).clickable { monthMenuExpanded = true }.padding(horizontal = 8.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            month.format(monthLabelFormatter).replaceFirstChar { it.uppercase() },
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Icon(Icons.Default.ExpandMore, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                    }
                                    DropdownMenu(expanded = monthMenuExpanded, onDismissRequest = { monthMenuExpanded = false }) {
                                        monthChoices.forEach { choice ->
                                            DropdownMenuItem(
                                                text = { Text(choice.format(monthLabelFormatter)) },
                                                onClick = {
                                                    selectedDateText = choice.atDay(1).toString()
                                                    monthMenuExpanded = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                            IconButton(onClick = { selectedDateText = selectedDate.plusWeeks(1).toString() }) {
                                Icon(Icons.Default.ChevronRight, lang.text("Next week", "Następny tydzień"))
                            }
                        }
                        Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            weekDays.forEach { day ->
                                val selected = day == selectedDate
                                val isToday = day == calendarToday
                                val bg by animateColorAsState(
                                    if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
                                    tween(200), label = "day-bg"
                                )
                                val fg = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(bg)
                                        .clickable(role = Role.Tab) { selectedDateText = day.toString() }
                                        .semantics { this.selected = selected; role = Role.Tab }
                                        .padding(vertical = 6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        day.dayOfWeek.getDisplayName(TextStyle.SHORT, locale),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (selected) fg.copy(alpha = .8f) else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(day.dayOfMonth.toString(), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = fg)
                                    Box(
                                        Modifier.size(4.dp).clip(CircleShape)
                                            .background(if (isToday) (if (selected) fg else MaterialTheme.colorScheme.primary) else Color.Transparent)
                                    )
                                }
                            }
                        }
                    }
                }
            }
            if (lessons.isNotEmpty()) {
                item {
                    Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            selectedDate.format(DateTimeFormatter.ofPattern("EEEE, d MMMM", locale)).replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.weight(1f)
                        )
                        val first = lessons.firstOrNull()?.hourFrom.orEmpty()
                        val last = lessons.lastOrNull()?.hourTo.orEmpty()
                        Text(
                            "${lessons.size} ${lang.text("lessons", "lekcji")} · $first–$last",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            if (ui.scheduleLoading) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.width(8.dp))
                        Text(lang.text("Loading this week...", "\u0141adowanie tygodnia..."), color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            ui.scheduleError?.let { error ->
                item { Text(error, color = MaterialTheme.colorScheme.error) }
            }
            if (lessons.isEmpty() && !ui.scheduleLoading) {
                item {
                    EmptyState(
                        lang.text("No lessons", "Brak lekcji"),
                        lang.text("Choose another day or week.", "Wybierz inny dzie\u0144 lub tydzie\u0144."),
                        Icons.Default.CalendarMonth
                    )
                }
            }
            items(lessons, key = { it.id }) { lesson ->
                val start = lesson.startMinutes()
                val end = lesson.endMinutes()
                val nowMin = LocalTime.now().let { it.hour * 60 + it.minute }
                val ongoing = selectedDate == calendarToday && start != null && end != null && nowMin in start until end
                ScheduleLessonCard(lesson, ui, viewModel, ongoing) { open(lesson.id) }
            }
        }
    }
}
@Composable
private fun ScheduleLessonCard(lesson: TimetableLesson, ui: SchoolUiState, viewModel: SchoolViewModel, ongoing: Boolean, onClick: () -> Unit) {
    val relatedHomeworks = remember(ui.data.homeworks, lesson.id) { ui.data.homeworks.filter { it.matchesLesson(lesson) } }
    val primary = MaterialTheme.colorScheme.primary
    val barColor = subjectColor(ui, lesson.displaySubject)
    val container = MaterialTheme.colorScheme.surfaceContainer
    val bg = if (ongoing) primary.copy(alpha = .16f).compositeOver(container) else container
    AppCard(onClick = onClick, modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = bg)) {
        Row(Modifier.height(IntrinsicSize.Min), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.width(5.dp).fillMaxHeight().background(barColor.copy(alpha = if (lesson.isCancelled) .5f else 1f)))
            Row(Modifier.weight(1f).padding(horizontal = 14.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Column(Modifier.width(48.dp)) {
                    Text(lesson.hourFrom, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, color = if (ongoing) primary else MaterialTheme.colorScheme.onSurface)
                    Text(lesson.hourTo, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        lesson.displaySubject,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Medium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        textDecoration = if (lesson.isCancelled) TextDecoration.LineThrough else TextDecoration.None
                    )
                    val teacherText = when {
                        lesson.teacher.isNotBlank() && lesson.hasOriginalTeacher -> "${lesson.teacher} > ${lesson.originalTeacher}"
                        lesson.teacher.isNotBlank() -> lesson.teacher
                        lesson.hasOriginalTeacher -> lesson.originalTeacher.orEmpty()
                        else -> ""
                    }
                    val detail = listOf(teacherText, lesson.classroom.takeIf { it != "—" }.orEmpty()).filter(String::isNotBlank).joinToString(" · ")
                    if (detail.isNotBlank()) Text(detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    val tags = buildList {
                        if (ongoing) add(ui.language.text("Now", "Teraz") to primary)
                        if (lesson.isCancelled) add(ui.language.text("Cancelled", "Odwołana") to MaterialTheme.colorScheme.error)
                        else if (lesson.isSubstitution) add(ui.language.text("Substitution", "Zastępstwo") to Color(0xFFE78225))
                        relatedHomeworks.forEach { add(it.displayType to Color(0xFF8455C7)) }
                    }
                    if (tags.isNotEmpty()) {
                        Row(Modifier.padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            tags.forEach { (text, color) ->
                                Text(
                                    text,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = color,
                                    maxLines = 1,
                                    modifier = Modifier.clip(RoundedCornerShape(50)).background(color.copy(alpha = .16f)).padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
                if (viewModel.note(lesson.id) != null) Icon(Icons.Default.NoteAlt, ui.language.text("Note", "Notatka"), tint = primary, modifier = Modifier.size(20.dp))
            }
        }
    }
}
@Composable
private fun LessonRow(lesson: TimetableLesson, ui: SchoolUiState, viewModel: SchoolViewModel, onClick: (() -> Unit)? = null) {
    val relatedHomeworks = remember(ui.data.homeworks, lesson.id) { ui.data.homeworks.filter { it.matchesLesson(lesson) } }
    AppCard(onClick = { onClick?.invoke() }, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.width(50.dp)) { Text(lesson.hourFrom, fontWeight = FontWeight.SemiBold); Text(lesson.hourTo, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            HorizontalDivider(Modifier.height(42.dp).width(1.dp).padding(horizontal = 4.dp))
            Column(Modifier.weight(1f).padding(start = 10.dp)) {
                Text(
                    lesson.displaySubject,
                    fontWeight = FontWeight.Medium,
                    textDecoration = if (lesson.isCancelled) TextDecoration.LineThrough else TextDecoration.None
                )
                val teacherText = when {
                    lesson.teacher.isNotBlank() && lesson.hasOriginalTeacher ->
                        "${lesson.teacher} > ${lesson.originalTeacher}"
                    lesson.teacher.isNotBlank() -> lesson.teacher
                    lesson.hasOriginalTeacher -> lesson.originalTeacher.orEmpty()
                    else -> ""
                }
                Text(listOf(teacherText, lesson.classroom.takeIf { it != "—" }.orEmpty()).filter(String::isNotBlank).joinToString(" · "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                relatedHomeworks.forEach { homework ->
                    Text(
                        homework.displayType,
                        color = Color(0xFF8455C7),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (lesson.isCancelled || lesson.isSubstitution) Text(if (lesson.isCancelled) ui.language.text("Cancelled", "Odwołana") else ui.language.text("Substitution", "Zastępstwo"), color = if (lesson.isCancelled) MaterialTheme.colorScheme.error else Color(0xFFE78225), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            }
            if (viewModel.note(lesson.id) != null) Icon(Icons.Default.NoteAlt, ui.language.text("Note", "Notatka"), tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun LessonDetail(lesson: TimetableLesson, ui: SchoolUiState, viewModel: SchoolViewModel) {
    val lang = ui.language
    val relatedHomeworks = remember(ui.data.homeworks, lesson.id) { ui.data.homeworks.filter { it.matchesLesson(lesson) } }
    val tint = when {
        lesson.isCancelled -> MaterialTheme.colorScheme.error
        lesson.isSubstitution -> Color(0xFFE78225)
        else -> MaterialTheme.colorScheme.primary
    }
    val day = runCatching { LocalDate.parse(lesson.effectiveDate) }.getOrNull()
    LazyColumn(contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            DetailHero(
                tint = tint,
                modifier = Modifier.appear(0),
                title = lesson.displaySubject,
                subtitle = "${lesson.hourFrom} – ${lesson.hourTo}",
                pills = buildList {
                    if (lesson.isCancelled) add(lang.text("Cancelled", "Odwołana") to MaterialTheme.colorScheme.error)
                    else if (lesson.isSubstitution) add(lang.text("Substitution", "Zastępstwo") to Color(0xFFE78225))
                    if (day != null) add(relativeDay(day, lang) to Color(0xFFAEC6FF))
                    if (lesson.lessonNumber.isNotBlank()) add(lang.text("Lesson ", "Lekcja ") + lesson.lessonNumber to Color(0xFFBFC6DC))
                }
            ) {
                Box(Modifier.size(80.dp).clip(RoundedCornerShape(24.dp)).background(tint.copy(alpha = .22f)), contentAlignment = Alignment.Center) {
                    Text(lesson.lessonNumber.ifBlank { "–" }, style = MaterialTheme.typography.displaySmall, color = tint, fontWeight = FontWeight.Bold)
                }
            }
        }
        item {
            InfoCard(Modifier.appear(1)) {
                InfoRow(Icons.Default.Person, lang.text("Teacher", "Nauczyciel"), lesson.teacher)
                if (lesson.hasOriginalTeacher) InfoRow(Icons.Default.SwapHoriz, lang.text("Replaced teacher", "Zastąpiony nauczyciel"), lesson.originalTeacher.orEmpty(), tint = Color(0xFFE78225))
                InfoRow(Icons.Default.MeetingRoom, lang.text("Classroom", "Sala"), lesson.classroom.takeIf { it != "—" }.orEmpty())
                InfoRow(Icons.Default.Schedule, lang.text("Time", "Godzina"), "${lesson.hourFrom} – ${lesson.hourTo}")
                if (day != null) InfoRow(Icons.Default.CalendarMonth, lang.text("Date", "Data"), prettyDate(lesson.effectiveDate, lang))
            }
        }
        relatedHomeworks.forEach { homework ->
            item(key = "event-" + homework.id) {
                InfoCard(Modifier.appear(2)) {
                    DetailSectionTitle(homework.displayType, Icons.Default.Checklist)
                    if (homework.content.isNotBlank()) Text(homework.content, style = MaterialTheme.typography.bodyLarge)
                    InfoRow(Icons.Default.Person, lang.text("Added by", "Dodane przez"), homework.addedBy)
                }
            }
        }
        item { NoteEditor(lesson.id, ui, viewModel) }
    }
}

@Composable
private fun HomeworkScreen(ui: SchoolUiState, viewModel: SchoolViewModel, onBack: () -> Unit, open: (String) -> Unit) {
    var testsOnly by rememberSaveable { mutableStateOf(false) }
    val lang = ui.language
    val records = remember(ui.data.homeworks, testsOnly) {
        val todayText = LocalDate.now().toString()
        // Upcoming first (nearest on top), then past ones from the newest.
        val (upcoming, past) = ui.data.homeworks.filter { it.isAssessment == testsOnly }.partition { it.date.trim().take(10) >= todayText }
        upcoming.sortedBy { it.date } + past.sortedByDescending { it.date }
    }
    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(lang.text("Homework", "Prace domowe"), back = true, onBack = onBack, onRefresh = viewModel::sync, refreshing = ui.syncing)
        PillSelector(
            listOf(lang.text("Homework", "Prace domowe"), lang.text("Tests & classwork", "Kartkówki i klasówki")),
            if (testsOnly) 1 else 0
        ) { testsOnly = it == 1 }
        LazyColumn(state = rememberPersistedListState("homework"), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp), verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fadeOnChange(testsOnly)) {
            if (records.isEmpty()) item { EmptyState(lang.text("No homework", "Brak prac domowych"), lang.text("No data available.", "Brak danych."), Icons.AutoMirrored.Filled.Assignment) }
            if (records.isNotEmpty()) item {
                Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "${records.count { it.id in ui.doneHomework }} / ${records.size} ${lang.text("done", "zrobione")}",
                        style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f)
                    )
                    Text(
                        lang.text("Hold to mark as done", "Przytrzymaj, aby odhaczyć"),
                        style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            items(records, key = { it.id }) { homework -> HomeworkRow(homework, ui, viewModel) { open(homework.id) } }
        }
    }
}

private enum class CalendarFilter { ALL, TESTS, HOMEWORK }

@Composable
private fun CalendarScreen(ui: SchoolUiState, viewModel: SchoolViewModel, onBack: () -> Unit, open: (String) -> Unit) {
    val lang = ui.language
    var filter by rememberSaveable { mutableStateOf(CalendarFilter.ALL) }
    var showPast by rememberSaveable { mutableStateOf(false) }
    val today = LocalDate.now()
    val locale = if (lang == AppLanguage.POLISH) Locale("pl", "PL") else Locale.ENGLISH
    val entries = remember(ui.data.homeworks, filter, showPast) { ui.data.homeworks
        .mapNotNull { record -> runCatching { LocalDate.parse(record.date.trim().take(10)) }.getOrNull()?.let { it to record } }
        .filter { (_, record) ->
            when (filter) {
                CalendarFilter.ALL -> true
                CalendarFilter.TESTS -> record.isAssessment
                CalendarFilter.HOMEWORK -> !record.isAssessment
            }
        }
        .filter { (date, _) -> if (showPast) date.isBefore(today) else !date.isBefore(today) }
        .sortedWith(compareBy<Pair<LocalDate, HomeworkRecord>> { if (showPast) -it.first.toEpochDay() else it.first.toEpochDay() }) }
    val grouped = remember(entries) { entries.groupBy { it.first.withDayOfMonth(1) } }
    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(
            if (showPast) lang.text("Calendar · past", "Terminarz · minione") else lang.text("Calendar", "Terminarz"),
            back = true,
            onBack = onBack,
            onRefresh = viewModel::sync,
            refreshing = ui.syncing,
            actions = {
                IconButton(onClick = { showPast = !showPast }) {
                    Icon(
                        Icons.Default.History,
                        contentDescription = lang.text("Past events", "Minione wydarzenia"),
                        tint = if (showPast) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        )
        PillSelector(
            listOf(lang.text("All", "Wszystko"), lang.text("Tests", "Sprawdziany"), lang.text("Homework", "Zadania")),
            filter.ordinal
        ) { filter = CalendarFilter.entries[it] }
        LazyColumn(state = rememberPersistedListState("calendar"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fadeOnChange(filter to showPast)) {
            if (entries.isEmpty()) item { EmptyState(lang.text("Nothing here", "Brak wpisów"), lang.text("No events for this filter.", "Brak wydarzeń dla tego filtra."), Icons.Default.CalendarMonth) }
            grouped.forEach { (month, items) ->
                item(key = "month-$month") {
                    Text(
                        month.month.getDisplayName(java.time.format.TextStyle.FULL_STANDALONE, locale).replaceFirstChar { it.titlecase(locale) } + " " + month.year,
                        style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
                    )
                }
                items(items, key = { it.second.id }) { (date, record) ->
                    val days = java.time.temporal.ChronoUnit.DAYS.between(today, date)
                    val relative = when {
                        days == 0L -> lang.text("Today", "Dzisiaj")
                        days == 1L -> lang.text("Tomorrow", "Jutro")
                        days > 1 -> lang.text("In $days days", "Za $days dni")
                        else -> lang.text("${-days} days ago", "${-days} dni temu")
                    }
                    TaskCard(
                        record, ui, viewModel,
                        dayTop = date.dayOfMonth.toString(),
                        dayBottom = date.dayOfWeek.getDisplayName(java.time.format.TextStyle.SHORT, locale),
                        relative = relative
                    ) { open(record.id) }
                }
            }
        }
    }
}

@Composable
private fun HomeworkRow(homework: HomeworkRecord, ui: SchoolUiState, viewModel: SchoolViewModel, onClick: () -> Unit) {
    val locale = if (ui.language == AppLanguage.POLISH) Locale("pl", "PL") else Locale.ENGLISH
    val day = remember(homework.date) { runCatching { LocalDate.parse(homework.date.trim().take(10)) }.getOrNull() }
    TaskCard(
        homework, ui, viewModel,
        dayTop = day?.dayOfMonth?.toString() ?: "—",
        dayBottom = day?.month?.getDisplayName(java.time.format.TextStyle.SHORT, locale).orEmpty(),
        relative = day?.let { relativeDay(it, ui.language) }.orEmpty(),
        onClick = onClick
    )
}

/** Homework and calendar entry. Tap opens it, long press toggles "done". */
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
private fun TaskCard(
    record: HomeworkRecord,
    ui: SchoolUiState,
    viewModel: SchoolViewModel,
    dayTop: String,
    dayBottom: String,
    relative: String,
    onClick: () -> Unit
) {
    val lang = ui.language
    val done = record.id in ui.doneHomework
    val haptics = androidx.compose.ui.platform.LocalHapticFeedback.current
    val green = Color(0xFF4CAF6A)
    val surface = MaterialTheme.colorScheme.surfaceContainer
    val bar by animateColorAsState(if (done) green else subjectColor(ui, record.subject), tween(250), label = "task-bar")
    val bg by animateColorAsState(if (done) green.copy(alpha = .16f).compositeOver(surface) else surface, tween(250), label = "task-bg")
    val typeColor = if (record.isAssessment) Color(0xFF8455C7) else Color(0xFFE78225)
    Card(colors = CardDefaults.cardColors(containerColor = bg), modifier = Modifier.fillMaxWidth()) {
        Row(
            Modifier
                .fillMaxWidth()
                .combinedClickable(
                    onClick = onClick,
                    onLongClickLabel = lang.text("Mark as done", "Oznacz jako zrobione"),
                    onLongClick = {
                        haptics.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                        viewModel.setHomeworkDone(record.id, !done)
                    }
                )
                .height(IntrinsicSize.Min)
        ) {
            Box(Modifier.width(5.dp).fillMaxHeight().background(bar))
            Column(Modifier.padding(start = 10.dp, top = 14.dp, bottom = 14.dp).width(46.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(dayTop, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold)
                Text(dayBottom, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Column(Modifier.weight(1f).padding(start = 12.dp, end = 14.dp, top = 14.dp, bottom = 14.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(record.subject, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    if (done) Icon(Icons.Default.CheckCircle, lang.text("Done", "Zrobione"), tint = green, modifier = Modifier.size(20.dp))
                    else Text(relative, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Text(record.displayType, style = MaterialTheme.typography.labelMedium, color = if (done) green else typeColor)
                val text = record.content.ifBlank { record.type }
                if (text.isNotBlank()) Text(
                    text,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodySmall,
                    textDecoration = if (done) TextDecoration.LineThrough else null,
                    color = if (done) MaterialTheme.colorScheme.onSurfaceVariant else Color.Unspecified
                )
                if (viewModel.note(record.id)?.isNoLongerRelevant == true) Text(lang.text("No longer relevant", "Nieaktualne"), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

/** Rounded segmented control with a filled pill on the selected option. */
@Composable
private fun PillSelector(
    options: List<String>,
    selectedIndex: Int,
    modifier: Modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
    onSelect: (Int) -> Unit
) {
    Row(
        modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        options.forEachIndexed { index, label ->
            val selected = index == selectedIndex
            val bg by animateColorAsState(if (selected) MaterialTheme.colorScheme.primary else Color.Transparent, tween(200), label = "pill-bg")
            Box(
                Modifier
                    .weight(1f)
                    .height(38.dp)
                    .clip(RoundedCornerShape(50))
                    .background(bg)
                    .clickable(role = Role.Tab) { onSelect(index) }
                    .semantics { this.selected = selected },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    label,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/** Same colour a subject has on the Grades screen. */
@Composable
private fun subjectColor(ui: SchoolUiState, subject: String): Color = remember(ui.data.grades, subject) {
    val index = ui.data.grades.map { it.subject }.distinct().sorted().indexOf(subject)
    subjectPalette[(if (index >= 0) index else kotlin.math.abs(subject.hashCode() % subjectPalette.size)) % subjectPalette.size]
}

@Composable
private fun HomeworkDetail(homework: HomeworkRecord, ui: SchoolUiState, viewModel: SchoolViewModel) {
    val lang = ui.language
    val assessment = homework.isAssessment
    val tint = if (assessment) Color(0xFF8455C7) else Color(0xFFE78225)
    val day = runCatching { LocalDate.parse(homework.date.trim().take(10)) }.getOrNull()
    val done = homework.id in ui.doneHomework
    LazyColumn(contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            DetailHero(
                tint = tint,
                modifier = Modifier.appear(0),
                title = homework.subject,
                subtitle = homework.displayType,
                pills = buildList {
                    if (day != null) add(relativeDay(day, lang) to if (day.isBefore(LocalDate.now())) Color(0xFFBFC6DC) else tint)
                    if (day != null) add(day.format(DateTimeFormatter.ofPattern("d MMM yyyy", if (lang == AppLanguage.POLISH) Locale("pl", "PL") else Locale.ENGLISH)) to Color(0xFFAEC6FF))
                    if (!assessment && done) add(lang.text("Done", "Zrobione") to Color(0xFFA0D57B))
                }
            ) {
                Box(Modifier.size(80.dp).clip(RoundedCornerShape(24.dp)).background(tint.copy(alpha = .22f)), contentAlignment = Alignment.Center) {
                    Icon(if (assessment) Icons.Default.Checklist else Icons.AutoMirrored.Filled.Assignment, null, tint = tint, modifier = Modifier.size(42.dp))
                }
            }
        }
        item {
            InfoCard(Modifier.appear(1)) {
                InfoRow(Icons.Default.CalendarMonth, lang.text("Date", "Termin"), prettyDate(homework.date, lang), tint = tint)
                InfoRow(Icons.Default.Person, lang.text("Added by", "Dodane przez"), homework.addedBy)
                InfoRow(Icons.Default.Bookmark, lang.text("Category", "Kategoria"), homework.type)
                if (!homework.lessonNumber.isNullOrBlank()) InfoRow(Icons.Default.Schedule, lang.text("Lesson", "Lekcja"), homework.lessonNumber.orEmpty())
            }
        }
        if (homework.content.isNotBlank()) {
            item {
                InfoCard(Modifier.appear(2)) {
                    DetailSectionTitle(if (assessment) lang.text("Scope", "Zakres") else lang.text("Content", "Treść"), Icons.Default.NoteAlt)
                    Text(homework.content, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        if (!assessment) {
            item {
                InfoCard(Modifier.appear(3)) {
                    Row(
                        Modifier.fillMaxWidth().clickable { viewModel.setHomeworkDone(homework.id, !done) },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        androidx.compose.material3.Checkbox(checked = done, onCheckedChange = { viewModel.setHomeworkDone(homework.id, it) })
                        Spacer(Modifier.width(8.dp))
                        Text(lang.text("Mark as done", "Oznacz jako zrobione"), style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
        item { NoteEditor(homework.id, ui, viewModel) }
    }
}

@Composable
private fun MessagesScreen(
    ui: SchoolUiState,
    viewModel: SchoolViewModel,
    initialFolder: MessageFolder,
    open: (String) -> Unit,
    newMessage: () -> Unit
) {
    var folder by rememberSaveable(initialFolder) { mutableStateOf(initialFolder) }
    var query by rememberSaveable { mutableStateOf("") }
    val listState = rememberPersistedListState("messages")
    val lang = ui.language
    val folders = listOf(MessageFolder.INBOX, MessageFolder.SENT)
    val labels = listOf(lang.text("Received", "Odebrane"), lang.text("Sent", "Wysłane"))
    val records = remember(ui.data.messages, folder, query) {
        ui.data.messages.filter { it.folder == folder && !it.isLikelyHeaderRow }.filter {
            query.isBlank() || "${it.sender} ${it.subject} ${it.date}".contains(query.trim(), ignoreCase = true)
        }
    }
    val showFolderTabs = folder == MessageFolder.INBOX || folder == MessageFolder.SENT
    val folderLabel = when (folder) {
        MessageFolder.INBOX -> labels[0]
        MessageFolder.SENT -> labels[1]
        MessageFolder.ANNOUNCEMENTS -> lang.text("Announcements", "Ogłoszenia")
        MessageFolder.NOTES -> lang.text("Notes", "Uwagi")
    }
    val screenTitle = when (folder) {
        MessageFolder.ANNOUNCEMENTS -> lang.text("Announcements", "Ogłoszenia")
        MessageFolder.NOTES -> lang.text("Notes", "Uwagi")
        else -> lang.text("Messages", "Wiadomości")
    }
    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            ScreenTopBar(screenTitle, onRefresh = viewModel::sync, refreshing = ui.syncing)
            if (showFolderTabs) {
                PillSelector(labels, folders.indexOf(folder)) { folder = folders[it] }
            }
            PillSearchField(query, { query = it }, lang.text("Search messages", "Szukaj wiadomości"), Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
            LazyColumn(state = listState, contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fadeOnChange(folder)) {
                if (records.isEmpty()) item { EmptyState(folderLabel, lang.text("No messages in this folder.", "Brak wiadomości w tej kategorii."), Icons.Default.Email) }
                items(records, key = { it.id }) { message -> MessageCard(message, lang) { open(message.id) } }
            }
        }
        if (folder == MessageFolder.SENT) {
            androidx.compose.material3.ExtendedFloatingActionButton(
                expanded = listState.firstVisibleItemIndex == 0 && listState.firstVisibleItemScrollOffset < 60,
                onClick = newMessage,
                modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text(lang.text("New message", "Nowa wiadomość")) }
            )
        }
    }
}

@Composable
private fun NewMessageScreen(ui: SchoolUiState, viewModel: SchoolViewModel, onBack: () -> Unit, onSent: () -> Unit) {
    val lang = ui.language
    val draft = viewModel.draft.value
    var recipientId by rememberSaveable { mutableStateOf("") }
    var recipientQuery by rememberSaveable { mutableStateOf(draft?.recipientName.orEmpty()) }
    var subject by rememberSaveable { mutableStateOf(draft?.subject.orEmpty()) }
    var content by rememberSaveable { mutableStateOf(draft?.content.orEmpty()) }
    var recipientMenuExpanded by remember { mutableStateOf(false) }
    val matchingRecipients = ui.messageRecipients.filter {
        (it.name + " " + it.group).contains(recipientQuery.trim(), ignoreCase = true)
    }.take(8)
    val canSend = recipientId.isNotBlank() && subject.isNotBlank() && content.isNotBlank() && !ui.sendingMessage

    LaunchedEffect(Unit) {
        viewModel.clearMessageAction()
        viewModel.loadMessageRecipients()
    }
    // Reply: once recipients are loaded, pick the one whose name matches the original sender.
    LaunchedEffect(ui.messageRecipients) {
        val wanted = draft?.recipientName?.replace(Regex("\\s+"), " ")?.trim()?.lowercase().orEmpty()
        if (wanted.isNotBlank() && recipientId.isBlank() && ui.messageRecipients.isNotEmpty()) {
            val match = ui.messageRecipients.firstOrNull {
                val name = it.name.replace(Regex("\\s+"), " ").trim().lowercase()
                name == wanted || wanted.contains(name) || name.contains(wanted)
            }
            if (match != null) {
                recipientId = match.id
                recipientQuery = match.name + " · " + match.group
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(
            when {
                draft?.subject?.startsWith("Re:") == true -> lang.text("Reply", "Odpowiedź")
                draft?.subject?.startsWith("Fwd:") == true -> lang.text("Forward", "Przekazanie")
                else -> lang.text("New message", "Nowa wiadomość")
            },
            back = true, onBack = onBack
        )
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(lang.text("Recipient", "Odbiorca"), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Box {
                    OutlinedTextField(
                        value = recipientQuery,
                        onValueChange = {
                            recipientQuery = it
                            recipientId = ""
                            recipientMenuExpanded = it.isNotBlank()
                        },
                        label = { Text(lang.text("Choose a recipient", "Wybierz odbiorcę")) },
                        placeholder = { Text(lang.text("Type teacher's first name", "Wpisz imię nauczyciela")) },
                        singleLine = true,
                        enabled = !ui.loadingMessageRecipients && ui.messageRecipients.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (recipientMenuExpanded && recipientQuery.isNotBlank()) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 72.dp)
                        ) {
                            Column {
                                if (matchingRecipients.isEmpty()) {
                                    Text(
                                        lang.text("No matching recipients.", "Brak pasujących odbiorców."),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(16.dp)
                                    )
                                } else {
                                    matchingRecipients.forEach { recipient ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable {
                                                    recipientId = recipient.id
                                                    recipientQuery = recipient.name + " · " + recipient.group
                                                    recipientMenuExpanded = false
                                                }
                                                .padding(horizontal = 16.dp, vertical = 12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(Modifier.weight(1f)) {
                                                Text(recipient.name, fontWeight = FontWeight.SemiBold)
                                                Text(
                                                    recipient.group,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (ui.loadingMessageRecipients) {
                    CircularProgressIndicator(Modifier.padding(top = 8.dp).size(20.dp), strokeWidth = 2.dp)
                } else if (ui.messageRecipients.isEmpty()) {
                    Text(lang.text("No recipients available.", "Brak dostępnych odbiorców."), color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            item {
                OutlinedTextField(
                    value = subject,
                    onValueChange = { subject = it },
                    label = { Text(lang.text("Subject", "Temat")) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text(lang.text("Message", "Treść wiadomości")) },
                    minLines = 7,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (ui.messageActionError != null) {
                item {
                    ErrorCard(
                        ui.messageActionError,
                        lang,
                        onRetry = if (ui.messageRecipients.isEmpty()) viewModel::loadMessageRecipients else null
                    )
                }
            }
            item {
                Button(
                    onClick = { viewModel.sendMessage(recipientId, subject, content, onSent) },
                    enabled = canSend,
                    modifier = Modifier.fillMaxWidth().height(52.dp)
                ) {
                    if (ui.sendingMessage) CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                    else Text(lang.text("Send message", "Wyślij wiadomość"))
                }
            }
        }
    }
}

@Composable
private fun MessageDetailScreen(summary: MessageSummary, ui: SchoolUiState, viewModel: SchoolViewModel, compose: () -> Unit, onBack: () -> Unit) {
    LaunchedEffect(summary.id) {
        if (summary.folder == MessageFolder.INBOX || summary.folder == MessageFolder.SENT) viewModel.loadMessage(summary.id, summary.folder)
    }
    val detail = viewModel.currentMessage.value
    val lang = ui.language
    val remote = summary.folder == MessageFolder.INBOX || summary.folder == MessageFolder.SENT
    val locale = if (lang == AppLanguage.POLISH) Locale("pl", "PL") else Locale.ENGLISH
    val dateText = remember(summary.date, locale) {
        runCatching {
            val raw = summary.date.trim()
            val day = LocalDate.parse(raw.take(10)).format(DateTimeFormatter.ofPattern("d MMMM yyyy", locale))
            if (raw.length >= 16) "$day \u00b7 ${raw.substring(11, 16)}" else day
        }.getOrDefault(summary.date)
    }
    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(lang.text("Message", "Wiadomo\u015b\u0107"), back = true, onBack = onBack)
        LazyColumn(Modifier.weight(1f), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer), shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth().appear(0)) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            SenderAvatar(summary.sender, 42.dp)
                            Column(Modifier.weight(1f)) {
                                Text(summary.sender, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                Text(dateText, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Text(summary.subject, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = .5f))
                        if (!remote) {
                            Text(summary.content.ifBlank { lang.text("No content.", "Brak tre\u015bci.") }, style = MaterialTheme.typography.bodyMedium)
                        } else if (ui.messageDetailError != null) {
                            Text(ui.messageDetailError, color = MaterialTheme.colorScheme.error)
                            TextButton(onClick = { viewModel.loadMessage(summary.id, summary.folder) }, modifier = Modifier.align(Alignment.End)) {
                                Text(lang.text("Try again", "Spr\u00f3buj ponownie"))
                            }
                        } else if (ui.loadingMessage || detail == null) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                                Spacer(Modifier.width(10.dp))
                                Text(lang.text("Loading message\u2026", "Wczytywanie wiadomo\u015bci\u2026"), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        } else {
                            androidx.compose.foundation.text.selection.SelectionContainer {
                                Text(detail.content.ifBlank { lang.text("No message content.", "Brak tre\u015bci wiadomo\u015bci.") }, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
            if (detail != null && detail.attachments.isNotEmpty()) {
                item { HomeHeader(lang.text("Attachments", "Za\u0142\u0105czniki"), detail.attachments.size.toString()) }
                items(detail.attachments, key = { it.id }) { attachment ->
                    AttachmentCard(
                        attachment, lang,
                        busy = ui.downloadingAttachmentId == attachment.id,
                        onOpen = { if (ui.downloadingAttachmentId == null) viewModel.openAttachment(summary, attachment, share = false) },
                        onShare = { if (ui.downloadingAttachmentId == null) viewModel.openAttachment(summary, attachment, share = true) }
                    )
                }
            }
            if (ui.attachmentError != null) {
                item { Text(ui.attachmentError, color = MaterialTheme.colorScheme.error) }
            }
        }
        if (remote) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { viewModel.startReply(summary); compose() }, modifier = Modifier.weight(1f).height(50.dp)) {
                    Icon(Icons.AutoMirrored.Filled.Reply, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(lang.text("Reply", "Odpowiedz"))
                }
                androidx.compose.material3.FilledTonalButton(onClick = { viewModel.startForward(summary); compose() }, enabled = detail != null, modifier = Modifier.weight(1f).height(50.dp)) {
                    Icon(Icons.AutoMirrored.Filled.Forward, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(lang.text("Forward", "Przeka\u017c dalej"))
                }
            }
        }
    }
}

/** A file tile with a coloured type badge, in the style of the grade cards. */
@Composable
private fun AttachmentCard(attachment: MessageAttachment, lang: AppLanguage, busy: Boolean, onOpen: () -> Unit, onShare: () -> Unit) {
    val name = attachment.name.ifBlank { lang.text("Attachment", "Za\u0142\u0105cznik") }
    val extension = name.substringAfterLast('.', "").takeIf { it.length in 1..4 }?.uppercase().orEmpty()
    val badge = when (extension) {
        "PDF" -> Color(0xFF8E4A55)
        "JPG", "JPEG", "PNG", "GIF", "WEBP" -> Color(0xFF3E7C8A)
        "DOC", "DOCX", "ODT", "TXT" -> Color(0xFF3F5A99)
        "XLS", "XLSX", "CSV" -> Color(0xFF3F7B71)
        else -> Color(0xFF6A5F9E)
    }
    val size = attachment.size?.takeIf { it > 0 }?.let {
        if (it >= 1_048_576) "%.1f MB".format(it / 1_048_576.0) else "${(it / 1024).coerceAtLeast(1)} KB"
    }
    AppCard(onClick = onOpen, modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
        Row(Modifier.padding(start = 12.dp, top = 10.dp, bottom = 10.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.size(42.dp).background(badge, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                if (busy) CircularProgressIndicator(Modifier.size(18.dp), color = Color.White, strokeWidth = 2.dp)
                else if (extension.isNotEmpty()) Text(extension, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Color.White)
                else Icon(Icons.Default.AttachFile, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text(
                    listOfNotNull(size, lang.text("Tap to open", "Dotknij, aby otworzy\u0107")).joinToString(" \u00b7 "),
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onShare) { Icon(Icons.Default.Share, contentDescription = lang.text("Share", "Udost\u0119pnij"), modifier = Modifier.size(20.dp)) }
        }
    }
}

private fun senderColor(sender: String): Color = subjectPalette[kotlin.math.abs(sender.hashCode() % subjectPalette.size)]

@Composable
private fun SenderAvatar(sender: String, size: androidx.compose.ui.unit.Dp) {
    val initials = sender.split(" ").filter { it.firstOrNull()?.isLetter() == true }.take(2).joinToString("") { it.first().uppercase() }.ifBlank { "?" }
    Box(Modifier.size(size).clip(CircleShape).background(senderColor(sender)), contentAlignment = Alignment.Center) {
        Text(initials, style = MaterialTheme.typography.titleSmall, color = Color.White)
    }
}

/** A message row in the same style as the schedule and homework cards. */
@Composable
private fun MessageCard(message: MessageSummary, lang: AppLanguage, onClick: () -> Unit) {
    val date = message.date.trim()
    val day = runCatching { LocalDate.parse(date.take(10)) }.getOrNull()
    val shortDate = when {
        day == null -> date
        day == LocalDate.now() && date.length >= 16 -> date.substring(11, 16)
        day.year == LocalDate.now().year -> "%02d.%02d".format(day.dayOfMonth, day.monthValue)
        else -> "%02d.%02d.%d".format(day.dayOfMonth, day.monthValue, day.year)
    }
    AppCard(onClick = onClick, modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
        Row(Modifier.height(IntrinsicSize.Min), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.width(5.dp).fillMaxHeight().background(senderColor(message.sender)))
            Row(Modifier.weight(1f).padding(horizontal = 12.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SenderAvatar(message.sender, 40.dp)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(message.sender.ifBlank { lang.text("Unknown sender", "Nieznany nadawca") }, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                        Text(shortDate, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Text(message.subject, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
}

private enum class AttendanceFilter { ALL, ABSENCES }

// Librus abbreviates the type ("Nieobecność uspr.", short "u"), so match the stem, not the full word.
private fun AttendanceRecord.isExcused(): Boolean =
    !isPresence && (shortType.equals("u", ignoreCase = true) || type.lowercase().let { it.contains("uspr") && !it.contains("nieuspr") })

private data class AttendanceStats(val present: Int, val absent: Int, val excused: Int) {
    val total: Int get() = present + absent
    val unexcused: Int get() = absent - excused
    val percent: Float? get() = if (total == 0) null else present * 100f / total
}

private sealed interface AttendanceRow {
    data class Month(val key: String, val label: String) : AttendanceRow
    data class Entry(val record: AttendanceRecord) : AttendanceRow
}

@Composable
private fun AttendanceScreen(ui: SchoolUiState, viewModel: SchoolViewModel, onBack: () -> Unit) {
    val lang = ui.language
    val locale = if (lang == AppLanguage.POLISH) Locale("pl", "PL") else Locale.ENGLISH
    var filter by rememberSaveable { mutableStateOf(AttendanceFilter.ALL) }
    var semester by rememberSaveable { mutableStateOf(GradeSemester.ALL) }
    val middle = remember(ui.data.profile) {
        runCatching { LocalDate.parse(ui.data.profile?.schoolYearMiddles.orEmpty().trim().take(10)) }.getOrNull()
    }
    val inSemester = remember(ui.data.attendances, semester, middle) {
        ui.data.attendances.filter { record ->
            val date = runCatching { LocalDate.parse(record.date.trim().take(10)) }.getOrNull()
            when {
                semester == GradeSemester.ALL || middle == null || date == null -> true
                semester == GradeSemester.FIRST -> !date.isAfter(middle)
                else -> date.isAfter(middle)
            }
        }
    }
    val stats = remember(inSemester) {
        AttendanceStats(
            present = inSemester.count { it.isPresence },
            absent = inSemester.count { !it.isPresence },
            excused = inSemester.count { it.isExcused() }
        )
    }
    val bySubject = remember(inSemester) {
        inSemester.groupBy { it.subject }
            .map { (subject, records) -> Triple(subject, records.count { !it.isPresence }, records.size) }
            .filter { it.second > 0 }
            .sortedByDescending { it.second }
    }
    val rows = remember(inSemester, filter, locale) {
        val source = if (filter == AttendanceFilter.ABSENCES) inSemester.filter { !it.isPresence } else inSemester
        val sorted = source.sortedByDescending { it.date }
        buildList {
            var lastKey = ""
            for (record in sorted) {
                val key = record.date.trim().take(7)
                if (key != lastKey) {
                    lastKey = key
                    val label = runCatching {
                        val ym = java.time.YearMonth.parse(key)
                        ym.month.getDisplayName(java.time.format.TextStyle.FULL_STANDALONE, locale).replaceFirstChar { it.titlecase(locale) } + " " + ym.year
                    }.getOrDefault(key)
                    add(AttendanceRow.Month(key, label))
                }
                add(AttendanceRow.Entry(record))
            }
        }
    }
    val percent = stats.percent
    val ringColor = when {
        percent == null -> MaterialTheme.colorScheme.outline
        percent >= 90f -> MaterialTheme.colorScheme.tertiary
        percent >= 75f -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.error
    }
    val presentColor = MaterialTheme.colorScheme.tertiary
    val excusedColor = Color(0xFFFFD97A)
    val unexcusedColor = MaterialTheme.colorScheme.error

    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(lang.text("Attendance", "Frekwencja"), back = true, onBack = onBack, onRefresh = viewModel::sync, refreshing = ui.syncing)
        LazyColumn(state = rememberPersistedListState("attendance"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Card(Modifier.fillMaxWidth().appear(0), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
                  Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        ProgressRing(progress = (percent ?: 0f) / 100f, color = ringColor, modifier = Modifier.size(124.dp), thickness = 13.dp) {
                            if (percent == null) Text("—", style = MaterialTheme.typography.headlineMedium)
                            else AnimatedCount(percent.toInt(), MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Medium), suffix = "%")
                        }
                        Spacer(Modifier.width(20.dp))
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(lang.text("Attendance", "Frekwencja"), style = MaterialTheme.typography.titleLarge)
                            AttendanceLegend(presentColor, lang.text("Present", "Obecności"), stats.present)
                            AttendanceLegend(MaterialTheme.colorScheme.onSurfaceVariant, lang.text("Absent", "Nieobecności"), stats.absent)
                            AttendanceLegend(MaterialTheme.colorScheme.outline, lang.text("Total", "Razem"), stats.total)
                        }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        AttendancePill(excusedColor, lang.text("Excused", "Usprawiedliwione"), stats.excused, Modifier.weight(1f))
                        AttendancePill(unexcusedColor, lang.text("Unexcused", "Nieusprawiedliwione"), stats.unexcused, Modifier.weight(1f))
                    }
                  }
                }
            }
            item {
                if (middle != null) {
                    val semesters = listOf(GradeSemester.ALL, GradeSemester.FIRST, GradeSemester.SECOND)
                    PillSelector(
                        listOf(lang.text("Whole year", "Cały rok"), lang.text("1st semester", "I półrocze"), lang.text("2nd semester", "II półrocze")),
                        semesters.indexOf(semester),
                        Modifier
                    ) { semester = semesters[it] }
                }
            }
            if (bySubject.isNotEmpty()) {
                item { Text(lang.text("Absences by subject", "Nieobecności wg przedmiotów"), style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(top = 8.dp)) }
                item {
                    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
                        Column(Modifier.padding(horizontal = 16.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            bySubject.forEach { (subject, absent, total) ->
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(subject, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        Text("$absent", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.error)
                                        Text(" / $total", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    AnimatedProgress(absent.toFloat() / total, color = MaterialTheme.colorScheme.error.copy(alpha = .85f), thickness = 6.dp)
                                }
                            }
                        }
                    }
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 8.dp)) {
                    Text(lang.text("Records", "Wpisy"), style = MaterialTheme.typography.titleLarge)
                    PillSelector(
                        listOf(lang.text("All", "Wszystkie") + " (${stats.total})", lang.text("Absences", "Nieobecności") + " (${stats.absent})"),
                        filter.ordinal,
                        Modifier
                    ) { filter = AttendanceFilter.entries[it] }
                }
            }
            if (rows.isEmpty()) item { EmptyState(lang.text("No attendance", "Brak frekwencji"), lang.text("No data available.", "Brak danych."), Icons.Default.EventAvailable) }
            items(rows, key = { row -> if (row is AttendanceRow.Month) "m-" + row.key else (row as AttendanceRow.Entry).record.id }) { row ->
                when (row) {
                    is AttendanceRow.Month -> Text(
                        row.label,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 10.dp)
                    )
                    is AttendanceRow.Entry -> {
                        val record = row.record
                        val tint = when {
                            record.isPresence -> presentColor
                            record.isExcused() -> excusedColor
                            else -> unexcusedColor
                        }
                        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
                            Row(Modifier.padding(horizontal = 14.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(46.dp).clip(RoundedCornerShape(14.dp)).background(tint.copy(alpha = .20f)), contentAlignment = Alignment.Center) {
                                    Text(record.shortType, color = tint, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 1)
                                }
                                Spacer(Modifier.width(14.dp))
                                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(record.subject, style = MaterialTheme.typography.bodyLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(
                                        listOf(record.date.trim().take(10), record.teacher).filter { it.isNotBlank() }.joinToString(" · "),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    if (record.type.isNotBlank() && !record.isPresence) Text(record.type, style = MaterialTheme.typography.labelMedium, color = tint)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AttendancePill(color: Color, label: String, count: Int, modifier: Modifier = Modifier) {
    Row(
        modifier.clip(RoundedCornerShape(16.dp)).background(color.copy(alpha = .14f)).padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.sp), color = color, maxLines = 1, softWrap = false)
            AnimatedCount(count, MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
private fun AttendanceLegend(color: Color, label: String, count: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(10.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(10.dp))
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text("$count", style = MaterialTheme.typography.titleSmall)
    }
}

@Composable
private fun RemarksScreen(ui: SchoolUiState, viewModel: SchoolViewModel, onBack: () -> Unit) {
    val lang = ui.language
    var filter by rememberSaveable { mutableStateOf(0) }
    val remarks = ui.data.messages.filter { it.folder == MessageFolder.NOTES && !it.isLikelyHeaderRow }
    fun MessageSummary.positive() = subject.contains("pozyt", true) || subject.contains("positive", true) || subject.contains("pochwa", true)
    fun MessageSummary.negative() = subject.contains("negat", true)
    val visible = when (filter) {
        1 -> remarks.filter { it.positive() }
        2 -> remarks.filter { it.negative() }
        else -> remarks
    }
    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(lang.text("Remarks", "Uwagi"), back = true, onBack = onBack, onRefresh = viewModel::sync, refreshing = ui.syncing)
        PillSelector(
            listOf(
                lang.text("All", "Wszystkie") + " (${remarks.size})",
                lang.text("Positive", "Pozytywne") + " (${remarks.count { it.positive() }})",
                lang.text("Negative", "Negatywne") + " (${remarks.count { it.negative() }})"
            ),
            filter
        ) { filter = it }
        LazyColumn(state = rememberPersistedListState("remarks"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            if (visible.isEmpty()) item { EmptyState(lang.text("No remarks", "Brak uwag"), lang.text("Nothing to show for this filter.", "Brak wpisów dla tego filtra."), Icons.Default.NoteAlt) }
            items(visible, key = { it.id }) { remark ->
                val tint = when {
                    remark.positive() -> Color(0xFF2E8B57)
                    remark.negative() -> MaterialTheme.colorScheme.error
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.NoteAlt, contentDescription = null, tint = tint)
                            Spacer(Modifier.width(8.dp))
                            Text(remark.subject, fontWeight = FontWeight.SemiBold, color = tint, modifier = Modifier.weight(1f))
                            Text(remark.date, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text(remark.sender, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        if (remark.content.isNotBlank()) Text(remark.content)
                    }
                }
            }
        }
    }
}

@Composable
private fun MoreScreen(ui: SchoolUiState, viewModel: SchoolViewModel, open: (Route) -> Unit, openMessageFolder: (MessageFolder) -> Unit) {
    val lang = ui.language
    val uriHandler = LocalUriHandler.current
    var aboutUpdateCheckRequested by rememberSaveable { mutableStateOf(false) }
    var showAboutUpdateResult by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(aboutUpdateCheckRequested, ui.checkingForUpdates) {
        if (aboutUpdateCheckRequested && !ui.checkingForUpdates) {
            aboutUpdateCheckRequested = false
            showAboutUpdateResult = true
        }
    }
    val luckyDate = LocalDate.now().format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale.getDefault()))
    val appContext = androidx.compose.ui.platform.LocalContext.current
    val appVersion = remember { runCatching { appContext.packageManager.getPackageInfo(appContext.packageName, 0).versionName }.getOrNull().orEmpty() }
    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(lang.text("More", "Więcej"), onRefresh = viewModel::sync, refreshing = ui.syncing)
        LazyColumn(state = rememberPersistedListState("more"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item { StudentInfoCard(ui) }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Star, null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                lang.text("Lucky number", "Szczęśliwy numerek"),
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                luckyDate,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            ui.data.luckyNumber?.toString() ?: "—",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(end = 24.dp)
                        )
                    }
                }
            }
            item { MoreRow(Icons.AutoMirrored.Filled.Assignment, lang.text("Homework", "Prace domowe"), lang.text("Assignments and tests", "Zadania i sprawdziany")) { open(Route.HOMEWORK) } }
            item { MoreRow(Icons.Default.CalendarMonth, lang.text("Calendar", "Terminarz"), lang.text("Upcoming tests and deadlines by date", "Nadchodzące sprawdziany i terminy wg dat")) { open(Route.CALENDAR) } }
            item { MoreRow(Icons.Default.Info, lang.text("Announcements", "Ogłoszenia"), lang.text("School announcements", "Ogłoszenia szkolne")) { openMessageFolder(MessageFolder.ANNOUNCEMENTS) } }
            item { MoreRow(Icons.Default.NoteAlt, lang.text("Remarks", "Uwagi"), lang.text("Positive and negative teacher remarks", "Uwagi pozytywne i negatywne od nauczycieli")) { open(Route.REMARKS) } }
            item { MoreRow(Icons.Default.EventAvailable, lang.text("Attendance", "Frekwencja"), lang.text("Presence and absences", "Obecności i nieobecności")) { open(Route.ATTENDANCE) } }
            item { MoreRow(Icons.Default.Settings, lang.text("Settings", "Ustawienia"), lang.text("Language, appearance, and sync", "Język, wygląd i synchronizacja")) { open(Route.SETTINGS) } }
            item { MoreRow(Icons.Default.Info, lang.text("About LibreCap", "O LibreCap"), "LibreCap " + appVersion.substringBefore("-")) { aboutUpdateCheckRequested = true; viewModel.checkForUpdates() } }
        }
    }
    if (showAboutUpdateResult) {
        UpdateDialog(
            release = ui.availableUpdate,
            language = lang,
            onDismiss = { showAboutUpdateResult = false },
            onInstall = {
                showAboutUpdateResult = false
                ui.availableUpdate?.let { uriHandler.openUri(it.installUrl) }
            }
        )
    }
}

@Composable
private fun StudentInfoCard(ui: SchoolUiState) {
    val profile = ui.data.profile ?: return
    val lang = ui.language
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                lang.text("Student information", "Informacje o uczniu"),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(profile.fullName, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ProfileField(lang.text("Class", "Klasa"), profile.className, Modifier.weight(1f), lang)
                ProfileField(lang.text("Tutor", "Wychowawca"), profile.tutorName, Modifier.weight(1f), lang)
            }
            ProfileField(lang.text("Account type", "Typ konta"), profile.type, Modifier.fillMaxWidth(), lang)
        }
    }
}

@Composable
private fun ProfileField(label: String, value: String, modifier: Modifier, language: AppLanguage) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value.ifBlank { language.text("Not available", "Brak danych") }, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun MoreRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    AppCard(onClick = onClick, modifier = Modifier.fillMaxWidth()) { Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) { Icon(icon, null, tint = MaterialTheme.colorScheme.primary); Spacer(Modifier.width(14.dp)); Column { Text(title, fontWeight = FontWeight.SemiBold); Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) } } }
}

@Composable
private fun SettingsScreen(ui: SchoolUiState, viewModel: SchoolViewModel, close: () -> Unit) {
    val lang = ui.language
    val context = androidx.compose.ui.platform.LocalContext.current
    val uriHandler = LocalUriHandler.current
    val darkNow = MaterialTheme.colorScheme.background.luminance() < 0.5f
    var freedText by rememberSaveable { mutableStateOf<String?>(null) }
    var updateRequested by rememberSaveable { mutableStateOf(false) }
    var showUpdateResult by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(updateRequested, ui.checkingForUpdates) {
        if (updateRequested && !ui.checkingForUpdates) {
            updateRequested = false
            showUpdateResult = true
        }
    }
    val permissionLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.RequestPermission()
    ) { granted -> viewModel.setNotificationsEnabled(granted) }
    val versionName = remember { runCatching { context.packageManager.getPackageInfo(context.packageName, 0).versionName }.getOrNull().orEmpty() }
    val syncChoices = listOf(15, 30, 45, 60)
    val backgroundChoices = listOf(30, 60, 120)

    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(lang.text("Settings", "Ustawienia"), true, close)
        LazyColumn(state = rememberPersistedListState("settings"), contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                SettingsCard(Icons.Default.Palette, lang.text("Appearance", "Wygląd"), Modifier.appear(0)) {
                    SettingLabel(lang.text("Theme", "Motyw"))
                    ChoiceChips(
                        listOf(lang.text("System", "Systemowy"), lang.text("Light", "Jasny"), lang.text("Dark", "Ciemny")),
                        ui.appearance.ordinal
                    ) { viewModel.setAppearance(AppAppearance.entries[it]) }
                    SettingSwitchRow(
                        lang.text("Pure black (AMOLED)", "Czarny AMOLED"),
                        lang.text("Darker background that saves battery on OLED screens.", "Ciemniejsze tło, które oszczędza baterię na ekranach OLED."),
                        ui.amoled,
                        enabled = darkNow
                    ) { viewModel.setAmoled(it) }
                    SettingLabel(lang.text("Accent colour", "Kolor akcentu"))
                    AccentPicker(ui.accent, darkNow) { viewModel.setAccent(it) }
                    SettingLabel(lang.text("Animations", "Animacje"))
                    ChoiceChips(
                        listOf(lang.text("Full", "Pełne"), lang.text("Reduced", "Mniej"), lang.text("Off", "Brak")),
                        ui.motion.ordinal
                    ) { viewModel.setMotion(MotionLevel.entries[it]) }
                }
            }
            item {
                SettingsCard(Icons.Default.Language, lang.text("Language", "Język"), Modifier.appear(1)) {
                    ChoiceChips(listOf("English", "Polski"), ui.language.ordinal) { viewModel.setLanguage(AppLanguage.entries[it]) }
                }
            }
            item {
                SettingsCard(Icons.Default.Sync, lang.text("Synchronisation", "Synchronizacja"), Modifier.appear(2)) {
                    SettingSwitchRow(
                        lang.text("Automatic sync", "Automatyczna synchronizacja"),
                        lang.text("Refresh school data while the app is open.", "Odświeżaj dane, gdy aplikacja jest otwarta."),
                        ui.automaticSync
                    ) { viewModel.setAutomaticSync(it) }
                    androidx.compose.animation.AnimatedVisibility(visible = ui.automaticSync) {
                        Column {
                            SettingLabel(lang.text("Refresh every", "Odświeżaj co"))
                            ChoiceChips(
                                syncChoices.map { if (it == 60) "1 h" else "$it min" },
                                syncChoices.indexOf(ui.syncIntervalMinutes).coerceAtLeast(0)
                            ) { viewModel.setSyncInterval(syncChoices[it]) }
                        }
                    }
                }
            }
            item {
                SettingsCard(Icons.Default.Notifications, lang.text("Notifications", "Powiadomienia"), Modifier.appear(3)) {
                    SettingSwitchRow(
                        lang.text("Background notifications", "Powiadomienia w tle"),
                        lang.text("Check Librus in the background and notify about new items.", "Sprawdzaj Librusa w tle i powiadamiaj o nowościach."),
                        ui.notificationsEnabled
                    ) { on ->
                        if (on && !NotificationSync.hasPermission(context)) permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
                        else viewModel.setNotificationsEnabled(on)
                    }
                    androidx.compose.animation.AnimatedVisibility(visible = ui.notificationsEnabled) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            SettingLabel(lang.text("Check in the background every", "Sprawdzaj w tle co"))
                            ChoiceChips(
                                backgroundChoices.map { if (it >= 60) "${it / 60} h" else "$it min" },
                                backgroundChoices.indexOf(ui.backgroundMinutes).coerceAtLeast(0)
                            ) { viewModel.setBackgroundMinutes(backgroundChoices[it]) }
                            SettingSwitchRow(
                                lang.text("Quiet hours", "Cisza nocna"),
                                lang.text("No notifications between 22:00 and 07:00.", "Brak powiadomień od 22:00 do 07:00."),
                                ui.quietHours
                            ) { viewModel.setQuietHours(it) }
                            SettingLabel(lang.text("Notify about", "Powiadamiaj o"))
                            NotifyCategory.entries.forEach { category ->
                                SettingSwitchRow(lang.text(category.en, category.pl), null, category in ui.notifyCategories) { viewModel.setNotifyCategory(category, it) }
                            }
                            OutlinedButton(onClick = { NotificationSync.runNow(context) }, modifier = Modifier.fillMaxWidth().padding(top = 6.dp)) {
                                Text(lang.text("Check now", "Sprawdź teraz"))
                            }
                        }
                    }
                }
            }
            item {
                SettingsCard(Icons.Default.Storage, lang.text("Data and account", "Dane i konto"), Modifier.appear(4)) {
                    Text(
                        lang.text(
                            "LibreCap connects directly to Librus and keeps school data cached on this device. No LibreCap server is involved.",
                            "LibreCap łączy się bezpośrednio z Librusem i trzyma dane w pamięci tego urządzenia. Nie używa żadnego serwera LibreCap."
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedButton(
                        onClick = {
                            val bytes = viewModel.clearAttachmentCache()
                            freedText = lang.text("Freed %.1f MB", "Zwolniono %.1f MB").format(bytes / 1048576.0)
                        },
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                    ) { Text(lang.text("Clear downloaded attachments", "Wyczyść pobrane załączniki")) }
                    androidx.compose.animation.AnimatedVisibility(visible = freedText != null) {
                        Text(freedText.orEmpty(), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.tertiary)
                    }
                    Button(
                        onClick = viewModel::logout,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.errorContainer, contentColor = MaterialTheme.colorScheme.onErrorContainer),
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                    ) { Text(lang.text("Sign out", "Wyloguj się")) }
                }
            }
            item {
                SettingsCard(Icons.Default.Info, lang.text("About", "O aplikacji"), Modifier.appear(5)) {
                    DetailRow(lang.text("Version", "Wersja"), versionName)
                    OutlinedButton(
                        onClick = { updateRequested = true; viewModel.checkForUpdates() },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(lang.text("Check for updates", "Sprawdź aktualizacje")) }
                }
            }
        }
    }
    if (showUpdateResult) {
        UpdateDialog(
            release = ui.availableUpdate,
            language = lang,
            onDismiss = { showUpdateResult = false },
            onInstall = {
                showUpdateResult = false
                ui.availableUpdate?.let { uriHandler.openUri(it.installUrl) }
            }
        )
    }
}

@Composable
private fun SettingsCard(icon: ImageVector, title: String, modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(36.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) {
                    Icon(icon, null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.width(12.dp))
                Text(title, style = MaterialTheme.typography.titleLarge)
            }
            Spacer(Modifier.height(2.dp))
            content()
        }
    }
}

@Composable
private fun SettingLabel(text: String) {
    Text(text, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp))
}

@Composable
private fun SettingSwitchRow(title: String, subtitle: String?, checked: Boolean, enabled: Boolean = true, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f).padding(end = 12.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, color = if (enabled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurface.copy(alpha = .4f))
            if (subtitle != null) Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onChange, enabled = enabled)
    }
}

@Composable
private fun ChoiceChips(labels: List<String>, selected: Int, onSelect: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        labels.forEachIndexed { index, label ->
            FilterChip(selected = selected == index, onClick = { onSelect(index) }, label = { Text(label) })
        }
    }
}

@Composable
private fun AccentPicker(selected: AccentColor, dark: Boolean, onSelect: (AccentColor) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.padding(vertical = 4.dp)) {
        AccentColor.entries.forEach { accent ->
            val isSelected = accent == selected
            val scale by animateFloatAsState(if (isSelected) 1.12f else 1f, spring(dampingRatio = 0.55f, stiffness = 500f), label = "accent-scale")
            Box(
                Modifier
                    .size(44.dp)
                    .graphicsLayer { scaleX = scale; scaleY = scale }
                    .clip(CircleShape)
                    .background(accentPreview(accent, dark))
                    .then(if (isSelected) Modifier.border(3.dp, MaterialTheme.colorScheme.onSurface, CircleShape) else Modifier)
                    .clickable { onSelect(accent) },
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.animation.AnimatedVisibility(visible = isSelected, enter = fadeIn(tween(160)), exit = fadeOut(tween(100))) {
                    Icon(Icons.Default.Check, null, tint = Color.Black.copy(alpha = .75f))
                }
            }
        }
    }
}

@Composable
private fun NoteEditor(id: String, ui: SchoolUiState, viewModel: SchoolViewModel) {
    val lang = ui.language
    val existing = viewModel.note(id)
    var text by remember(id) { mutableStateOf(existing?.text.orEmpty()) }
    var reminds by remember(id) { mutableStateOf(existing?.reminds == true) }
    var noLongerRelevant by remember(id) { mutableStateOf(existing?.isNoLongerRelevant == true) }
    var saved by remember(id) { mutableStateOf(false) }
    val permissionLauncher = androidx.activity.compose.rememberLauncherForActivityResult(androidx.activity.result.contract.ActivityResultContracts.RequestPermission()) { }
    val appContext = androidx.compose.ui.platform.LocalContext.current
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            DetailSectionTitle(lang.text("Private note", "Prywatna notatka"), Icons.Default.NoteAlt)
            OutlinedTextField(
                value = text,
                onValueChange = { text = it; saved = false },
                placeholder = { Text(lang.text("Write something to remember…", "Napisz coś, żeby zapamiętać…")) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                shape = RoundedCornerShape(16.dp)
            )
            SettingSwitchRow(
                lang.text("Remind me", "Przypomnij mi"),
                if (viewModel.hasHomework(id)) lang.text("Notification the evening before at 18:00", "Powiadomienie dzień wcześniej o 18:00") else null,
                reminds
            ) {
                reminds = it; saved = false
                if (it && !NotificationSync.hasPermission(appContext)) permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
            }
            SettingSwitchRow(lang.text("No longer relevant", "Nieaktualne"), null, noLongerRelevant) { noLongerRelevant = it; saved = false }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(
                    onClick = { viewModel.saveNote(id, text, reminds, noLongerRelevant); saved = true },
                    shape = RoundedCornerShape(28.dp),
                    modifier = Modifier.weight(1f).height(50.dp)
                ) { Text(lang.text("Save note", "Zapisz notatkę")) }
                if (saved) {
                    Icon(Icons.Default.Check, null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.padding(start = 14.dp).size(22.dp))
                    Text(lang.text("Saved", "Zapisano"), color = MaterialTheme.colorScheme.tertiary, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(start = 6.dp))
                }
            }
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.Top) { Text(label, Modifier.weight(.42f), color = MaterialTheme.colorScheme.onSurfaceVariant); Text(value.ifBlank { "—" }, Modifier.weight(.58f), fontWeight = FontWeight.Medium) }
}

@Composable
private fun EmptyState(title: String, message: String, icon: ImageVector) {
    Card(Modifier.fillMaxWidth()) { Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) { Icon(icon, null, Modifier.size(34.dp), tint = MaterialTheme.colorScheme.primary); Text(title, fontWeight = FontWeight.SemiBold); Text(message, color = MaterialTheme.colorScheme.onSurfaceVariant) } }
}

private fun findLesson(data: CachedSchoolData, id: String): TimetableLesson? = data.timetable?.days?.values?.flatten()?.firstOrNull { it.id == id }
private fun List<GradeRecord>.numericAverage(): Double? = filter { it.countsTowardAverage }.mapNotNull { it.numericValue }.averageOrNull()
private fun List<GradeRecord>.averageAcrossSubjects(): Double? =
    groupBy { it.subject }.values.mapNotNull { it.numericAverage() }.averageOrNull()
private fun List<GradeRecord>.weightedAverage(): Double? {
    val rated = filter { it.countsTowardAverage && it.numericWeight != null }
    val totalWeight = rated.sumOf { it.numericWeight ?: 0.0 }
    if (totalWeight <= 0.0) return null
    return rated.sumOf { (it.numericValue ?: 0.0) * (it.numericWeight ?: 0.0) } / totalWeight
}
private fun List<GradeRecord>.weightedAcrossSubjects(): Double? =
    groupBy { it.subject }.values.mapNotNull { it.weightedAverage() }.averageOrNull()
private fun GradeRecord.kindLabel(language: AppLanguage): String = when {
    isFinal -> language.text("Final", "Końcowa")
    isSemester -> language.text("Semester", "Śródroczna")
    isPredicted -> language.text("Predicted", "Przewidywana")
    category.contains("zachowan", ignoreCase = true) || category.contains("behav", ignoreCase = true) -> language.text("Behaviour", "Zachowanie")
    else -> ""
}
private fun List<Double>.averageOrNull(): Double? = if (isEmpty()) null else average()
