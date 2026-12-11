package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Terminal
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.auth.signOut
import com.example.data.AiTeacherRepository
import com.example.data.CurriculumData
import com.example.data.ProgressRepository
import com.example.firebase.configureAppCheck
import com.example.ui.AiTeacherScreen
import com.example.ui.AuthScreen
import com.example.ui.CoursesScreen
import com.example.ui.DailyQuizScreen
import com.example.ui.HomeScreen
import com.example.ui.LessonDetailScreen
import com.example.ui.MainViewModel
import com.example.ui.TerminalScreen
import com.example.ui.UiState
import com.example.ui.theme.CyberMint
import com.example.ui.theme.CyberObsidian
import com.example.ui.theme.CyberSurface
import com.example.ui.theme.HackingMasterTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent before any UI, ViewModel, or Firebase call.
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            HackingMasterTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppContent()
                }
            }
        }
    }
}

private data class NavTab(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val appTabs = listOf(
    NavTab("home", R.string.nav_home, Icons.Filled.Home, Icons.Outlined.Home),
    NavTab("learn", R.string.nav_learn, Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    NavTab("terminal", R.string.nav_terminal, Icons.Filled.Terminal, Icons.Outlined.Terminal),
    NavTab("teacher", R.string.nav_teacher, Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome),
    NavTab("quiz", R.string.nav_quiz, Icons.Filled.Quiz, Icons.Outlined.Quiz)
)

@Composable
fun AppContent() {
    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    val user = currentUser
    if (user == null) {
        AuthScreen(
            onAuthSuccess = {
                currentUser = Firebase.auth.currentUser
            }
        )
    } else {
        val uid = user.uid
        key(uid) {
            AuthenticatedAcademyShell(
                currentUserId = uid,
                displayName = user.displayName
            )
        }
    }
}

@Composable
private fun AuthenticatedAcademyShell(
    currentUserId: String,
    displayName: String?
) {
    val viewModel: MainViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                MainViewModel(
                    progressRepository = ProgressRepository(db),
                    aiRepository = AiTeacherRepository(),
                    currentUserId = currentUserId,
                    displayName = displayName
                )
            }
        }
    )

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val quizHistoryState by viewModel.quizHistoryState.collectAsStateWithLifecycle()
    val tutorMessagesState by viewModel.tutorMessagesState.collectAsStateWithLifecycle()
    val aiChatState by viewModel.aiChatState.collectAsStateWithLifecycle()
    val dailyQuizState by viewModel.dailyQuizState.collectAsStateWithLifecycle()
    val terminalState by viewModel.terminalState.collectAsStateWithLifecycle()
    val lessonContext by viewModel.selectedLessonContext.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()

    var currentTab by rememberSaveable { mutableStateOf("home") }
    var activeLessonId by rememberSaveable { mutableStateOf<String?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusMessage) {
        val msg = statusMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    val activeLesson = activeLessonId?.let { CurriculumData.getLessonById(it) }
    if (activeLesson != null) {
        BackHandler {
            activeLessonId = null
        }
    }

    val completedLessonIds = (profileState as? UiState.Success)?.data?.completedLessonIds.orEmpty()
    val currentLevelNumber = (profileState as? UiState.Success)?.data?.levelNumber?.toInt() ?: 1

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 720.dp

        Scaffold(
            containerColor = CyberObsidian,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useRail && activeLesson == null) {
                    NavigationBar(
                        containerColor = CyberSurface,
                        tonalElevation = 0.dp
                    ) {
                        appTabs.forEach { tab ->
                            val selected = currentTab == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { currentTab = tab.route },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(tab.labelRes),
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = CyberMint,
                                    selectedTextColor = CyberMint,
                                    indicatorColor = CyberMint.copy(alpha = 0.16f),
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("nav_tab_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail && activeLesson == null) {
                    NavigationRail(
                        containerColor = CyberSurface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        appTabs.forEach { tab ->
                            val selected = currentTab == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentTab = tab.route },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.labelRes)
                                    )
                                },
                                label = { Text(stringResource(tab.labelRes)) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = CyberMint,
                                    selectedTextColor = CyberMint,
                                    indicatorColor = CyberMint.copy(alpha = 0.16f)
                                ),
                                modifier = Modifier.testTag("nav_rail_${tab.route}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    if (activeLesson != null) {
                        LessonDetailScreen(
                            lesson = activeLesson,
                            isCompleted = completedLessonIds.contains(activeLesson.id),
                            onBack = { activeLessonId = null },
                            onLaunchLab = { lab ->
                                viewModel.selectLabChallenge(lab)
                                activeLessonId = null
                                currentTab = "terminal"
                            },
                            onAskAiTeacher = { prompt, contextLabel ->
                                viewModel.setLessonContext(contextLabel)
                                viewModel.askAiTeacher(prompt, contextLabel)
                                activeLessonId = null
                                currentTab = "teacher"
                            },
                            onMarkCompleted = { lesson ->
                                viewModel.completeLesson(lesson)
                            }
                        )
                    } else {
                        when (currentTab) {
                            "home" -> HomeScreen(
                                profileState = profileState,
                                onOpenLesson = { lesson ->
                                    viewModel.setLessonContext(lesson.titleHindi)
                                    activeLessonId = lesson.id
                                },
                                onNavigateTab = { route -> currentTab = route },
                                onSignOutClick = {
                                    signOut(credentialManager, scope)
                                }
                            )

                            "learn" -> CoursesScreen(
                                profileState = profileState,
                                onOpenLesson = { lesson ->
                                    viewModel.setLessonContext(lesson.titleHindi)
                                    activeLessonId = lesson.id
                                }
                            )

                            "terminal" -> TerminalScreen(
                                terminalState = terminalState,
                                profileState = profileState,
                                onSelectLab = { lab -> viewModel.selectLabChallenge(lab) },
                                onRunCommand = { cmd -> viewModel.runTerminalCommand(cmd) }
                            )

                            "teacher" -> AiTeacherScreen(
                                messagesState = tutorMessagesState,
                                aiChatState = aiChatState,
                                lessonContext = lessonContext,
                                onSendPrompt = { prompt -> viewModel.askAiTeacher(prompt) },
                                onClearHistory = { viewModel.clearChatHistory() }
                            )

                            "quiz" -> DailyQuizScreen(
                                dailyQuizState = dailyQuizState,
                                quizHistoryState = quizHistoryState,
                                defaultLevelNumber = currentLevelNumber,
                                onStartAiQuiz = { level -> viewModel.startAiDailyQuiz(level) },
                                onStartCuratedQuiz = { level -> viewModel.startCuratedQuiz(level) },
                                onSelectOption = { idx -> viewModel.selectDailyQuizOption(idx) },
                                onNextQuestion = { viewModel.nextDailyQuizQuestion() },
                                onResetQuiz = { viewModel.resetDailyQuiz() },
                                onAskAiExplain = { prompt, contextLabel ->
                                    viewModel.setLessonContext(contextLabel)
                                    viewModel.askAiTeacher(prompt, contextLabel)
                                    currentTab = "teacher"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
