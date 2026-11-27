package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun MultiplayerScreen() {
    var roomCode by remember { mutableStateOf("") }
    var inRoom by remember { mutableStateOf(false) }
    var matchStarted by remember { mutableStateOf(false) }
    var myHp by remember { mutableStateOf(100) }
    var enemyHp by remember { mutableStateOf(100) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (!inRoom) {
            CartoonCard(backgroundColor = Color(0xFFfbcfe8)) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "⚔️ Arena Online 1x1", fontWeight = FontWeight.Black, fontSize = 20.sp)
                    Text(text = "Crie uma sala ou entre com um código para duelar em tempo real contra outro estudante de biologia.", fontSize = 12.sp, color = Color.DarkGray)

                    CartoonButton(
                        text = "Criar Nova Sala",
                        onClick = {
                            roomCode = (10000..99999).random().toString()
                            inRoom = true
                        },
                        backgroundColor = Color(0xFF0284c7),
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = roomCode,
                        onValueChange = { roomCode = it },
                        label = { Text("Código da Sala (ex: 48152)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    CartoonButton(
                        text = "Entrar na Sala",
                        onClick = {
                            if (roomCode.length >= 4) {
                                inRoom = true
                            }
                        },
                        backgroundColor = Color(0xFFa7f3d0),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        } else if (!matchStarted) {
            CartoonCard(backgroundColor = Color(0xFFfef08a)) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Sala de Espera Online", fontWeight = FontWeight.Black, fontSize = 18.sp)
                    Text(text = roomCode, fontWeight = FontWeight.ExtraBold, fontSize = 36.sp, color = Color(0xFF0284c7))
                    Text(text = "Aguardando o oponente conectar na rede do IFPB...", fontSize = 13.sp)

                    CartoonButton(
                        text = "Iniciar Duelo 1x1",
                        onClick = { matchStarted = true },
                        backgroundColor = Color(0xFF0284c7),
                        modifier = Modifier.fillMaxWidth()
                    )

                    TextButton(onClick = { inRoom = false; roomCode = "" }) {
                        Text("Sair da Sala", color = Color.Red, fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            // Live Match Screen
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("👤 Você ($myHp%)", fontWeight = FontWeight.Bold)
                        LinearProgressIndicator(
                            progress = { myHp / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp)
                                .border(2.dp, Color.Black, RoundedCornerShape(6.dp)),
                            color = Color(0xFF10b981)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("👾 Oponente ($enemyHp%)", fontWeight = FontWeight.Bold)
                        LinearProgressIndicator(
                            progress = { enemyHp / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp)
                                .border(2.dp, Color.Black, RoundedCornerShape(6.dp)),
                            color = Color(0xFFef4444)
                        )
                    }
                }

                CartoonCard(backgroundColor = Color.White) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(text = "Qual o principal vetor urbano da malária e febre amarela silvestre?", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        listOf("Aedes aegypti", "Anopheles darlingi", "Culex quinquefasciatus", "Lutzomyia longipalpis").forEach { opt ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(2.dp, Color.Black, RoundedCornerShape(12.dp))
                                    .background(Color(0xFFf1f5f9), RoundedCornerShape(12.dp))
                                    .clickable {
                                        enemyHp = (enemyHp - 34).coerceAtLeast(0)
                                        if (enemyHp <= 0) {
                                            matchStarted = false
                                            inRoom = false
                                        }
                                    }
                                    .padding(12.dp)
                            ) {
                                Text(opt, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
            }
        }
    }
}
