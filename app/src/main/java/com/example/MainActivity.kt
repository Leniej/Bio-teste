package com.example

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Boss
import com.example.ui.components.ProfileDialog
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var darkTheme by remember { mutableStateOf(false) }
            MyApplicationTheme(darkTheme = darkTheme) {
                BioQuestApp(
                    darkTheme = darkTheme,
                    onToggleDarkTheme = { darkTheme = it }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BioQuestApp(
    darkTheme: Boolean,
    onToggleDarkTheme: (Boolean) -> Unit
) {
    var selectedTab by remember { mutableStateOf("dashboard") }
    var selectedArea by remember { mutableStateOf<String?>(null) }
    var selectedSubArea by remember { mutableStateOf<String?>(null) }
    var questionCount by remember { mutableStateOf(15) }
    var showProfileDialog by remember { mutableStateOf(false) }

    // User State
    var userNickname by remember { mutableStateOf("Estudante Biológicas") }
    var userJeni by remember { mutableStateOf(350) }
    var userPhotoUri by remember { mutableStateOf<Uri?>(null) }
    var userScore by remember { mutableStateOf(15) }
    var activeTitle by remember { mutableStateOf("Pesquisador Jr") }
    var activeTitleColor by remember { mutableStateOf(Color(0xFF64748b)) }
    var unlockedBossTitles by remember { mutableStateOf(listOf<String>()) }

    // Active Boss Battle
    var activeBoss by remember { mutableStateOf<Boss?>(null) }

    if (activeBoss != null) {
        BossBattleScreen(
            boss = activeBoss!!,
            onBack = { activeBoss = null },
            onBossDefeated = { defeatTitle, color ->
                if (!unlockedBossTitles.contains(defeatTitle)) {
                    unlockedBossTitles = unlockedBossTitles + defeatTitle
                }
                activeTitle = defeatTitle
                activeTitleColor = color
            }
        )
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (selectedTab != "dashboard") {
                            IconButton(onClick = { selectedTab = "dashboard" }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                            }
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                        Text(text = "🧬 BioQuest Arena", fontWeight = FontWeight.Black, fontSize = 18.sp)
                    }
                },
                actions = {
                    IconButton(onClick = { showProfileDialog = true }) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .border(2.dp, Color.Black, CircleShape)
                                .background(Color(0xFF0284c7), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "👤", fontSize = 16.sp)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ) {
                NavigationBarItem(
                    selected = selectedTab == "dashboard",
                    onClick = { selectedTab = "dashboard" },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Painel") },
                    label = { Text("Painel") }
                )
                NavigationBarItem(
                    selected = selectedTab == "explorer",
                    onClick = { selectedTab = "explorer" },
                    icon = { Icon(Icons.Default.Book, contentDescription = "Áreas") },
                    label = { Text("Áreas") }
                )
                NavigationBarItem(
                    selected = selectedTab == "quiz",
                    onClick = {
                        selectedArea = null
                        selectedSubArea = null
                        questionCount = 15
                        selectedTab = "quiz"
                    },
                    icon = { Icon(Icons.Default.Quiz, contentDescription = "Simulador") },
                    label = { Text("Simulador") }
                )
                NavigationBarItem(
                    selected = selectedTab == "multiplayer",
                    onClick = { selectedTab = "multiplayer" },
                    icon = { Icon(Icons.Default.SportsEsports, contentDescription = "Arena") },
                    label = { Text("Arena") }
                )
                NavigationBarItem(
                    selected = selectedTab == "bosses",
                    onClick = { selectedTab = "bosses" },
                    icon = { Icon(Icons.Default.WorkspacePremium, contentDescription = "Chefes") },
                    label = { Text("Chefes") }
                )
                NavigationBarItem(
                    selected = selectedTab == "store",
                    onClick = { selectedTab = "store" },
                    icon = { Icon(Icons.Default.ShoppingBag, contentDescription = "Loja") },
                    label = { Text("Loja") }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                "dashboard" -> DashboardScreen(
                    onNavigateQuiz = {
                        selectedArea = null
                        selectedSubArea = null
                        questionCount = 15
                        selectedTab = "quiz"
                    },
                    onNavigateExplorer = { selectedTab = "explorer" },
                    onNavigateMultiplayer = { selectedTab = "multiplayer" },
                    onNavigateBosses = { selectedTab = "bosses" },
                    onNavigateStore = { selectedTab = "store" },
                    onNavigateRanking = { selectedTab = "ranking" },
                    onNavigateCelestialArena = { selectedTab = "celestial" }
                )
                "explorer" -> ExplorerScreen(
                    onStartQuizWithFilter = { area, subArea, count ->
                        selectedArea = area
                        selectedSubArea = subArea
                        questionCount = count
                        selectedTab = "quiz"
                    }
                )
                "quiz" -> QuizScreen(
                    selectedAxis = selectedArea,
                    selectedSubArea = selectedSubArea,
                    maxQuestions = questionCount,
                    onQuizCompleted = { s, total ->
                        userScore = s
                        val earnedJeni = (s * 10).coerceAtMost(1000 - userJeni)
                        if (earnedJeni > 0) {
                            userJeni = (userJeni + earnedJeni).coerceAtMost(1000)
                        }
                        if (s == 15 && total == 15) {
                            activeTitle = "Encarnação de Mendel"
                            activeTitleColor = Color(0xFFf59e0b)
                        }
                    },
                    onBack = { selectedTab = "dashboard" }
                )
                "multiplayer" -> MultiplayerScreen()
                "bosses" -> BossesScreen(
                    onSelectBoss = { boss ->
                        activeBoss = boss
                    }
                )
                "store" -> StoreScreen(
                    userJeni = userJeni,
                    onUpdateJeni = { userJeni = it },
                    onBack = { selectedTab = "dashboard" }
                )
                "ranking" -> RankingScreen(
                    currentUserNickname = userNickname,
                    currentUserScore = userScore,
                    currentUserTitle = activeTitle,
                    currentUserTitleColor = activeTitleColor,
                    currentUserPhotoUri = userPhotoUri
                )
                "celestial" -> CelestialArenaScreen(
                    onStartFloorQuiz = { floor ->
                        questionCount = 15
                        selectedTab = "quiz"
                    },
                    onBack = { selectedTab = "dashboard" }
                )
            }
        }

        if (showProfileDialog) {
            ProfileDialog(
                onDismiss = { showProfileDialog = false },
                onNavigateToRanking = {
                    showProfileDialog = false
                    selectedTab = "ranking"
                },
                darkTheme = darkTheme,
                onToggleDarkTheme = onToggleDarkTheme,
                userNickname = userNickname,
                onUpdateNickname = { userNickname = it },
                userPhotoUri = userPhotoUri,
                onUpdatePhotoUri = { userPhotoUri = it },
                activeTitle = activeTitle,
                activeTitleColor = activeTitleColor,
                onSelectTitle = { tName, tColor ->
                    activeTitle = tName
                    activeTitleColor = tColor
                },
                unlockedBossTitles = unlockedBossTitles
            )
        }
    }
}
