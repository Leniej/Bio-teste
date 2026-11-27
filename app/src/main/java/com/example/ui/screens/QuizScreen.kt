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
import com.example.data.BioQuestData
import com.example.ui.components.CartoonButton
import com.example.ui.components.CartoonCard
import kotlinx.coroutines.delay

@Composable
fun QuizScreen(
    selectedAxis: String? = null,
    selectedSubArea: String? = null,
    maxQuestions: Int = 15,
    onQuizCompleted: (Int, Int) -> Unit, // score, total
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val questions = remember(selectedAxis, selectedSubArea, maxQuestions) {
        var list = BioQuestData.questions
        if (selectedAxis != null) {
            list = list.filter { it.axis.contains(selectedAxis, ignoreCase = true) }
        }
        if (selectedSubArea != null) {
            list = list.filter { it.subArea.contains(selectedSubArea, ignoreCase = true) }
        }
        if (list.isEmpty()) {
            list = BioQuestData.questions
        }
        list.shuffled().take(maxQuestions.coerceAtMost(15))
    }

    var currentIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var showFeedback by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }
    var eliminatedOptions by remember { mutableStateOf(setOf<String>()) }
    var showHint by remember { mutableStateOf(false) }

    // Power-up usage tracking (1 use per round)
    var used5050 by remember { mutableStateOf(false) }
    var usedHint by remember { mutableStateOf(false) }

    // Timer per question (seconds)
    var timeLeft by remember { mutableStateOf(60) }
    var totalSecondsElapsed by remember { mutableStateOf(0) }

    LaunchedEffect(currentIndex, showFeedback, isFinished) {
        if (!showFeedback && !isFinished) {
            timeLeft = 60
            while (timeLeft > 0 && !showFeedback && !isFinished) {
                delay(1000L)
                timeLeft--
                totalSecondsElapsed++
            }
        }
    }

    val currentQ = questions.getOrNull(currentIndex) ?: questions[0]

    if (isFinished) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CartoonCard(backgroundColor = Color(0xFFfef08a)) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "🏆 Simulado Concluído!", fontWeight = FontWeight.Black, fontSize = 24.sp)
                    Text(text = "Você acertou $score de ${questions.size} questões.", fontSize = 16.sp)
                    Text(text = "Tempo total: ${totalSecondsElapsed}s", fontSize = 13.sp, fontWeight = FontWeight.Bold)

                    if (score == 15 && questions.size == 15) {
                        Surface(
                            color = Color(0xFFf59e0b).copy(alpha = 0.2f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.border(2.dp, Color(0xFFf59e0b), RoundedCornerShape(12.dp))
                        ) {
                            Text(
                                text = "✨ PARABÉNS! Você gabaritou 15/15 e conquistou o título supremo de Mestre da Biologia com cor dourada brilhante!",
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp,
                                color = Color(0xFFb45309),
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    CartoonButton(
                        text = "Voltar ao Início",
                        onClick = onBack,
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
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            CartoonButton(
                text = "← Voltar",
                onClick = onBack,
                backgroundColor = Color(0xFFE2E8F0)
            )
        }

        // Header progress & Timer
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Questão ${currentIndex + 1} de ${questions.size}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Surface(
                color = if (timeLeft <= 10) Color(0xFFfca5a5) else Color(0xFFe0f2fe),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.border(2.dp, Color.Black, RoundedCornerShape(12.dp))
            ) {
                Text(
                    text = "⏱️ ${timeLeft}s",
                    fontWeight = FontWeight.Black,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        LinearProgressIndicator(
            progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .border(2.dp, Color.Black, RoundedCornerShape(4.dp)),
            color = Color(0xFF0284c7),
            trackColor = Color.White
        )

        // Power-ups bar (max 1 use per round)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = {
                    if (used5050) {
                        Toast.makeText(context, "Power-up 50:50 já foi usado nesta rodada!", Toast.LENGTH_SHORT).show()
                    } else {
                        val wrong = currentQ.alternativas.keys.filter { it != currentQ.correta && !eliminatedOptions.contains(it) }
                        if (wrong.isNotEmpty()) {
                            eliminatedOptions = eliminatedOptions + wrong.random()
                            used5050 = true
                            Toast.makeText(context, "50:50 aplicado (1 uso por rodada)!", Toast.LENGTH_SHORT).show()
                        }
                    }
                },
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(if (used5050) "✂️ 50:50 (Usado)" else "✂️ 50:50", fontSize = 11.sp)
            }
            OutlinedButton(
                onClick = {
                    if (usedHint) {
                        Toast.makeText(context, "Dica já foi usada nesta rodada!", Toast.LENGTH_SHORT).show()
                    } else {
                        showHint = true
                        usedHint = true
                        Toast.makeText(context, "Dica e autor revelados!", Toast.LENGTH_SHORT).show()
                    }
                },
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(if (usedHint) "💡 Dica (Usada)" else "💡 Dica / Autor", fontSize = 11.sp)
            }
        }

        if (showHint) {
            Surface(
                color = Color(0xFFfef08a),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.border(2.dp, Color.Black, RoundedCornerShape(12.dp))
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = "✍️ Autor: ${currentQ.autor}", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
                    Text(text = "📚 Referência: ${currentQ.bibliografia}", fontSize = 11.sp, color = Color.Black)
                }
            }
        }

        // Question card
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
                    if (eliminatedOptions.contains(key)) return@forEach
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
                    Text(text = "📖 Gabarito Comentado (Autor: ${currentQ.autor}):", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(text = currentQ.gabaritoComentado, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = "Ref: ${currentQ.bibliografia}", fontSize = 11.sp, color = Color.DarkGray)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (!showFeedback) {
            CartoonButton(
                text = "Confirmar Resposta",
                onClick = {
                    if (selectedOption != null) {
                        showFeedback = true
                        val correct = selectedOption == currentQ.correta
                        if (correct) {
                            score++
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
                text = if (currentIndex < questions.size - 1) "Próxima Questão" else "Ver Resultado Final",
                onClick = {
                    if (currentIndex < questions.size - 1) {
                        currentIndex++
                        selectedOption = null
                        showFeedback = false
                        eliminatedOptions = emptySet()
                        showHint = false
                    } else {
                        isFinished = true
                        onQuizCompleted(score, questions.size)
                    }
                },
                backgroundColor = Color(0xFFa7f3d0),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
