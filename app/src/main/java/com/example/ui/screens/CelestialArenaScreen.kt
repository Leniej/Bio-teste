package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CartoonButton
import com.example.ui.components.CartoonCard

@Composable
fun CelestialArenaScreen(
    onStartFloorQuiz: (Int) -> Unit,
    onBack: () -> Unit
) {
    var unlockedFloor by remember { mutableStateOf(1) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth()) {
                CartoonButton(
                    text = "← Voltar",
                    onClick = onBack,
                    backgroundColor = Color(0xFFE2E8F0)
                )
            }
        }

        item {
            CartoonCard(backgroundColor = Color(0xFFe0f2fe)) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "🗼 Torre Celestial (50 Andares)", fontWeight = FontWeight.Black, fontSize = 20.sp)
                    Text(text = "Desafio supremo de velocidade. O andar 50 tem 3% de taxa de erro, o andar 49 tem 3.5%, escalando sequencialmente. Vence quem responde mais rápido!", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        items((1..50).toList().reversed()) { floor ->
            val isUnlocked = floor <= unlockedFloor
            val isBossFloor = floor % 10 == 0
            val errorRate = 3.0f + (50 - floor) * 0.5f

            val bg = when {
                !isUnlocked -> Color(0xFFE2E8F0)
                isBossFloor -> Color(0xFFfecdd3)
                else -> Color(0xFFe0f2fe)
            }

            Surface(
                color = bg,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black, RoundedCornerShape(16.dp))
                    .clickable(enabled = isUnlocked) {
                        onStartFloorQuiz(floor)
                    }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = if (isBossFloor) "👑" else "🧬",
                            fontSize = 24.sp
                        )
                        Column {
                            Text(
                                text = "Andar $floor" + if (isBossFloor) " (CHEFE DA TORRE)" else "",
                                fontWeight = FontWeight.Black,
                                fontSize = 15.sp,
                                color = if (isUnlocked) Color.Black else Color.Gray
                            )
                            Text(
                                text = "Taxa de erro limite: %.1f%% • Timer estrito".format(errorRate),
                                fontSize = 11.sp,
                                color = Color.DarkGray
                            )
                        }
                    }

                    if (!isUnlocked) {
                        Icon(Icons.Default.Lock, contentDescription = "Bloqueado", tint = Color.Gray)
                    } else {
                        Icon(Icons.Default.Star, contentDescription = "Desbloqueado", tint = Color(0xFFf59e0b))
                    }
                }
            }
        }
    }
}
