package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Boss
import com.example.data.BioQuestData
import com.example.ui.components.CartoonCard

@Composable
fun BossesScreen(
    onSelectBoss: (Boss) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(text = "👑 Batalhas contra Chefes", fontWeight = FontWeight.Black, fontSize = 20.sp)
            Text(text = "Toque em um chefe para iniciar o duelo épico em tempo real.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        items(BioQuestData.bosses) { boss ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectBoss(boss) }
            ) {
                CartoonCard(backgroundColor = Color(android.graphics.Color.parseColor(boss.color))) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            Text(text = boss.emoji, fontSize = 32.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(text = boss.name, fontWeight = FontWeight.Black, fontSize = 16.sp)
                                Text(text = boss.title, fontSize = 12.sp, color = Color.DarkGray)
                            }
                        }
                        Text(text = "⚔️ Desafiar", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}
