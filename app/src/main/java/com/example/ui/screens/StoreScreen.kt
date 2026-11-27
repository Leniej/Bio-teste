package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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

@Composable
fun StoreScreen(
    userJeni: Int,
    onUpdateJeni: (Int) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var dailyPurchases by remember { mutableStateOf(mapOf<String, Int>()) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CartoonButton(
                    text = "← Voltar",
                    onClick = onBack,
                    backgroundColor = Color(0xFFE2E8F0)
                )

                Surface(
                    color = Color(0xFFfef08a),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.border(2.dp, Color.Black, RoundedCornerShape(16.dp))
                ) {
                    Text(
                        text = "🧬 $userJeni Jeni",
                        fontWeight = FontWeight.Black,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        item {
            Text(text = "🛒 Loja Oficial Jeni", fontWeight = FontWeight.Black, fontSize = 20.sp)
            Text(text = "Compre power-ups (máx 3/dia) e badges colecionáveis.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        item {
            Text(text = "Power-ups Táticos", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp))
        }

        items(BioQuestData.items.filter { it.type == "powerup" }) { item ->
            val countToday = dailyPurchases[item.id] ?: 0
            CartoonCard(backgroundColor = Color(0xFFe0f2fe)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = item.emoji, fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(text = item.name, fontWeight = FontWeight.Black, fontSize = 15.sp)
                            Text(text = item.description, fontSize = 11.sp, color = Color.DarkGray)
                            Text(text = "Comprados hoje: $countToday/3", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0284c7))
                        }
                    }
                    CartoonButton(
                        text = "${item.cost} Jeni",
                        onClick = {
                            if (countToday >= 3) {
                                Toast.makeText(context, "Limite de 3 compras diárias atingido para este item!", Toast.LENGTH_SHORT).show()
                            } else if (userJeni >= item.cost) {
                                onUpdateJeni(userJeni - item.cost)
                                dailyPurchases = dailyPurchases + (item.id to (countToday + 1))
                                Toast.makeText(context, "${item.name} adquirido!", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "Jeni insuficiente!", Toast.LENGTH_SHORT).show()
                            }
                        },
                        backgroundColor = Color(0xFFfef08a)
                    )
                }
            }
        }

        item {
            Text(text = "Figurinhas Colecionáveis (Badges)", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp))
        }

        items(BioQuestData.items.filter { it.type == "badge" }) { item ->
            val countToday = dailyPurchases[item.id] ?: 0
            CartoonCard(backgroundColor = Color(0xFFa7f3d0)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = item.emoji, fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(text = item.name, fontWeight = FontWeight.Black, fontSize = 15.sp)
                            Text(text = item.description, fontSize = 11.sp, color = Color.DarkGray)
                        }
                    }
                    CartoonButton(
                        text = if (countToday > 0) "Adquirido" else "${item.cost} Jeni",
                        onClick = {
                            if (countToday > 0) {
                                Toast.makeText(context, "Você já possui esta badge!", Toast.LENGTH_SHORT).show()
                            } else if (userJeni >= item.cost) {
                                onUpdateJeni(userJeni - item.cost)
                                dailyPurchases = dailyPurchases + (item.id to 1)
                                Toast.makeText(context, "Badge ${item.name} resgatada para seu álbum!", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "Jeni insuficiente!", Toast.LENGTH_SHORT).show()
                            }
                        },
                        backgroundColor = Color(0xFF38bdf8)
                    )
                }
            }
        }
    }
}
