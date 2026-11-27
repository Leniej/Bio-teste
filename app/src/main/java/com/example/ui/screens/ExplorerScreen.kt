package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BioQuestData
import com.example.ui.components.CartoonButton
import com.example.ui.components.CartoonCard

@Composable
fun ExplorerScreen(
    onStartQuizWithFilter: (String, String?, Int) -> Unit
) {
    var selectedMainArea by remember { mutableStateOf<String?>(null) }
    var selectedSubArea by remember { mutableStateOf<String?>(null) }
    var questionCount by remember { mutableStateOf(15) }

    val areas = listOf(
        Triple("Genética & Molecular", "Genética mendeliana, biologia molecular, PCR, Hardy-Weinberg.", Color(0xFFe0f2fe)),
        Triple("Ecologia & Ambiental", "Ecossistemas costeiros, manguezais, SNUC, fluxo de energia.", Color(0xFFccfbf1)),
        Triple("Botânica & Fisiologia", "Anatomia vegetal, fotossíntese C3/C4/CAM, transpiração.", Color(0xFFfef08a)),
        Triple("Zoologia", "Invertebrados, cordados, peçonha e ofidismo.", Color(0xFFfbcfe8)),
        Triple("Microbiologia & Parasitologia", "Metabolismo microbiano, ciclos, Dengue e Wolbachia.", Color(0xFFddd6fe)),
        Triple("Educação & Didática", "Ensino de ciências por investigação, BNCC, DUA.", Color(0xFFfed7aa))
    )

    if (selectedMainArea != null) {
        val subAreas = BioQuestData.subAreasMap[selectedMainArea] ?: emptyList()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CartoonCard(backgroundColor = Color(0xFFe0f2fe)) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "📚 $selectedMainArea", fontWeight = FontWeight.Black, fontSize = 20.sp)
                    Text(text = "Selecione a subárea específica e a quantidade de perguntas (máximo 15 para concorrer ao título supremo).", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Text(text = "Selecione a Subárea:", fontWeight = FontWeight.Bold, fontSize = 15.sp)

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Surface(
                        color = if (selectedSubArea == null) Color(0xFF0284c7) else Color.White,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, Color.Black, RoundedCornerShape(12.dp))
                            .clickable { selectedSubArea = null }
                    ) {
                        Text(
                            text = "Todas as Subáreas da Área",
                            fontWeight = FontWeight.Bold,
                            color = if (selectedSubArea == null) Color.White else Color.Black,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                items(subAreas) { sub ->
                    val isSelected = selectedSubArea == sub
                    Surface(
                        color = if (isSelected) Color(0xFF0284c7) else Color.White,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, Color.Black, RoundedCornerShape(12.dp))
                            .clickable { selectedSubArea = sub }
                    ) {
                        Text(
                            text = sub,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else Color.Black,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }

            // Question count selector (max 15)
            Text(text = "Quantidade de Perguntas (Máx 15): $questionCount", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(5, 10, 15).forEach { count ->
                    OutlinedButton(
                        onClick = { questionCount = count },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (questionCount == count) Color(0xFF0284c7) else Color.Transparent
                        )
                    ) {
                        Text(
                            text = "$count",
                            color = if (questionCount == count) Color.White else Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CartoonButton(
                    text = "Voltar",
                    onClick = { selectedMainArea = null; selectedSubArea = null },
                    backgroundColor = Color(0xFFE2E8F0),
                    modifier = Modifier.weight(1f)
                )
                CartoonButton(
                    text = "▶ Iniciar Simulado",
                    onClick = {
                        onStartQuizWithFilter(selectedMainArea!!, selectedSubArea, questionCount)
                    },
                    backgroundColor = Color(0xFF38BDF8),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(text = "📚 Áreas de Conhecimento", fontWeight = FontWeight.Black, fontSize = 20.sp)
                Text(text = "Selecione uma área para explorar subáreas e configurar seu simulado.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            items(areas) { (title, desc, color) ->
                CartoonCard(
                    backgroundColor = color,
                    onClick = { selectedMainArea = title }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = title, fontWeight = FontWeight.Black, fontSize = 16.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = desc, fontSize = 12.sp, color = Color.DarkGray)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.Black)
                    }
                }
            }
        }
    }
}
