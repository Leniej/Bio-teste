package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CartoonButton
import com.example.ui.components.CartoonCard

@Composable
fun DashboardScreen(
    onNavigateQuiz: () -> Unit,
    onNavigateExplorer: () -> Unit,
    onNavigateMultiplayer: () -> Unit,
    onNavigateBosses: () -> Unit,
    onNavigateStore: () -> Unit,
    onNavigateRanking: () -> Unit,
    onNavigateCelestialArena: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(3.dp, Color.Black, RoundedCornerShape(24.dp))
                .background(
                    brush = Brush.horizontalGradient(listOf(Color(0xFF0284c7), Color(0xFF0d9488))),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🧬 BioQuest Arena",
                        fontWeight = FontWeight.Black,
                        fontSize = 22.sp,
                        color = Color.White
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = Color(0xFFfde047), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "1 Dia", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 12.sp)
                    }
                }
                Text(
                    text = "Preparatório gamificado para o Enade em Ciências Biológicas • IFPB Cabedelo.",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                CartoonButton(
                    text = "▶ Iniciar Simulado Rápido",
                    onClick = onNavigateQuiz,
                    backgroundColor = Color(0xFFfde047)
                )
            }
        }

        // Quick Grid
        Text(text = "Modos de Jogo & Acessos", fontWeight = FontWeight.Bold, fontSize = 16.sp)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(modifier = Modifier.weight(1f)) {
                CartoonCard(
                    backgroundColor = Color(0xFFe0f2fe),
                    onClick = onNavigateExplorer
                ) {
                    Text(text = "📚", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Áreas", fontWeight = FontWeight.Black, fontSize = 15.sp)
                    Text(text = "Subáreas e contagem", fontSize = 11.sp, color = Color.DarkGray)
                }
            }
            Box(modifier = Modifier.weight(1f)) {
                CartoonCard(
                    backgroundColor = Color(0xFFfbcfe8),
                    onClick = onNavigateMultiplayer
                ) {
                    Text(text = "⚔️", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Arena 1x1", fontWeight = FontWeight.Black, fontSize = 15.sp)
                    Text(text = "Duelo online", fontSize = 11.sp, color = Color.DarkGray)
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(modifier = Modifier.weight(1f)) {
                CartoonCard(
                    backgroundColor = Color(0xFFfef08a),
                    onClick = onNavigateCelestialArena
                ) {
                    Text(text = "🗼", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Torre 50A", fontWeight = FontWeight.Black, fontSize = 15.sp)
                    Text(text = "Torre Celestial", fontSize = 11.sp, color = Color.DarkGray)
                }
            }
            Box(modifier = Modifier.weight(1f)) {
                CartoonCard(
                    backgroundColor = Color(0xFFa7f3d0),
                    onClick = onNavigateStore
                ) {
                    Text(text = "🛒", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Loja", fontWeight = FontWeight.Black, fontSize = 15.sp)
                    Text(text = "Power-ups & Badges", fontSize = 11.sp, color = Color.DarkGray)
                }
            }
        }
    }
}
