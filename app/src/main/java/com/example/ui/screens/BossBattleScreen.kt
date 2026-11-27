package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Boss
import com.example.data.BioQuestData
import com.example.ui.components.CartoonButton
import com.example.ui.components.CartoonCard
import kotlinx.coroutines.delay

@Composable
fun BossBattleScreen(
    boss: Boss,
    onBack: () -> Unit,
    onBossDefeated: (String, Color) -> Unit
) {
    var bossHp by remember { mutableStateOf(boss.hp) }
    var playerLives by remember { mutableStateOf(3) }
    val questions = remember { BioQuestData.questions.shuffled() }
    var currentQIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var showFeedback by remember { mutableStateOf(false) }
    var battleWon by remember { mutableStateOf(false) }
    var battleLost by remember { mutableStateOf(false) }

    var timeLeft by remember { mutableStateOf(boss.timeLimit) }
    val context = LocalContext.current

    LaunchedEffect(currentQIndex, showFeedback, battleWon, battleLost) {
        if (!showFeedback && !battleWon && !battleLost) {
            timeLeft = boss.timeLimit
            while (timeLeft > 0 && !showFeedback && !battleWon && !battleLost) {
                delay(1000L)
                timeLeft--
            }
            if (timeLeft <= 0 && !showFeedback) {
                playerLives--
                Toast.makeText(context, "Tempo esgotado! Você perdeu 1 vida.", Toast.LENGTH_SHORT).show()
                if (playerLives <= 0) {
                    battleLost = true
                } else {
                    currentQIndex = (currentQIndex + 1) % questions.size
                }
            }
        }
    }

    val currentQ = questions.getOrNull(currentQIndex) ?: questions[0]

    if (battleWon || battleLost) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CartoonCard(backgroundColor = if (battleWon) Color(0xFFa7f3d0) else Color(0xFFfca5a5)) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (battleWon) "👑 Vitória! Derrotou ${boss.name}!" else "💀 Derrotado por ${boss.name}!",
                        fontWeight = FontWeight.Black,
                        fontSize = 22.sp
                    )
                    if (battleWon) {
                        Surface(
                            color = Color(0xFFf59e0b).copy(alpha = 0.2f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.border(2.dp, Color(0xFFf59e0b), RoundedCornerShape(12.dp))
                        ) {
                            Text(
                                text = "✨ Título Conquistado: ${boss.defeatTitle}!",
                                fontWeight = FontWeight.Black,
                                fontSize = 14.sp,
                                color = Color(0xFFb45309),
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                    CartoonButton(
                        text = "Voltar aos Chefes",
                        onClick = {
                            if (battleWon) {
                                onBossDefeated(boss.defeatTitle, Color(0xFFf59e0b))
                            }
                            onBack()
                        },
                        backgroundColor = Color(0xFF0284c7)
                    )
                }
            }
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            CartoonButton(
                text = "← Desistir da Batalha",
                onClick = onBack,
                backgroundColor = Color(0xFFE2E8F0)
            )
        }

        // Boss Header Card
        CartoonCard(backgroundColor = Color(android.graphics.Color.parseColor(boss.color))) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = boss.emoji, fontSize = 36.sp)
                    Column {
                        Text(text = boss.name, fontWeight = FontWeight.Black, fontSize = 18.sp)
                        Text(text = boss.title, fontSize = 12.sp, color = Color.DarkGray)
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = "👑 HP: $bossHp/${boss.hp}", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(text = "❤️ Vidas: $playerLives", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.Red)
                }
            }
        }

        // Timer bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Batalha em Tempo Real", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Surface(
                color = if (timeLeft <= 10) Color(0xFFfca5a5) else Color(0xFFe0f2fe),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.border(2.dp, Color.Black, RoundedCornerShape(12.dp))
            ) {
                Text(text = "⏱️ ${timeLeft}s", fontWeight = FontWeight.Black, fontSize = 13.sp, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
            }
        }

        LinearProgressIndicator(
            progress = { timeLeft.toFloat() / boss.timeLimit.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .border(2.dp, Color.Black, RoundedCornerShape(4.dp)),
            color = Color(0xFFef4444),
            trackColor = Color.White
        )

        // Question Card
        CartoonCard(backgroundColor = Color.White) {
            Column {
                Text(
                    text = currentQ.enunciado,
                    fontWeight = FontWeight.Medium,
                    fontSize = 15.sp,
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                currentQ.alternativas.forEach { (key, text) ->
                    val isSelected = selectedOption == key
                    val isCorrect = key == currentQ.correta

                    val bg = when {
                        showFeedback && isCorrect -> Color(0xFFa7f3d0)
                        showFeedback && isSelected && !isCorrect -> Color(0xFFfca5a5)
                        isSelected -> Color(0xFFe0f2fe)
                        else -> Color(0xFFf8fafc)
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .border(2.dp, Color.Black, RoundedCornerShape(14.dp))
                            .background(bg, RoundedCornerShape(14.dp))
                            .clickable(enabled = !showFeedback) { selectedOption = key }
                            .padding(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "$key. ", fontWeight = FontWeight.Bold, color = Color.Black)
                            Text(text = text, fontSize = 13.sp, color = Color.Black)
                        }
                    }
                }
            }
        }

        if (showFeedback) {
            CartoonCard(backgroundColor = Color(0xFFf1f5f9)) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = "📖 Explicação:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(text = currentQ.gabaritoComentado, fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (!showFeedback) {
            CartoonButton(
                text = "Atacar Chefe",
                onClick = {
                    if (selectedOption != null) {
                        showFeedback = true
                        if (selectedOption == currentQ.correta) {
                            bossHp--
                            Toast.makeText(context, "Ataque certeiro! Chefe ferido!", Toast.LENGTH_SHORT).show()
                            if (bossHp <= 0) {
                                battleWon = true
                            }
                        } else {
                            playerLives--
                            Toast.makeText(context, "Resposta errada! O chefe contra-atacou!", Toast.LENGTH_SHORT).show()
                            if (playerLives <= 0) {
                                battleLost = true
                            }
                        }
                    } else {
                        Toast.makeText(context, "Selecione uma alternativa!", Toast.LENGTH_SHORT).show()
                    }
                },
                backgroundColor = Color(0xFF0284c7),
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            CartoonButton(
                text = "Próximo Turno",
                onClick = {
                    if (!battleWon && !battleLost) {
                        currentQIndex = (currentQIndex + 1) % questions.size
                        selectedOption = null
                        showFeedback = false
                    }
                },
                backgroundColor = Color(0xFFa7f3d0),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
