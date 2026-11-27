package com.example.ui.components

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.BioQuestData
import com.example.data.BioTitle

@Composable
fun ProfileDialog(
    onDismiss: () -> Unit,
    onNavigateToRanking: () -> Unit,
    darkTheme: Boolean,
    onToggleDarkTheme: (Boolean) -> Unit,
    userNickname: String,
    onUpdateNickname: (String) -> Unit,
    userPhotoUri: Uri?,
    onUpdatePhotoUri: (Uri?) -> Unit,
    activeTitle: String,
    activeTitleColor: Color,
    onSelectTitle: (String, Color) -> Unit,
    unlockedBossTitles: List<String>
) {
    var tempNickname by remember { mutableStateOf(userNickname) }
    val context = LocalContext.current

    val allTitles = BioQuestData.defaultTitles + unlockedBossTitles.map { BioTitle(it, it, "Chefes", Color(0xFFf59e0b)) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            onUpdatePhotoUri(uri)
            Toast.makeText(context, "Foto de perfil atualizada!", Toast.LENGTH_SHORT).show()
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(28.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "👤 Meu Perfil BioQuest", fontWeight = FontWeight.Black, fontSize = 18.sp)
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Fechar")
                }
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Profile photo / upload
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .border(3.dp, Color.Black, CircleShape)
                        .background(Color(0xFF0284c7), CircleShape)
                        .clickable {
                            photoPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    if (userPhotoUri != null) {
                        AsyncImage(
                            model = userPhotoUri,
                            contentDescription = "Sua foto de perfil",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                        )
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "📸", fontSize = 24.sp)
                            Text(text = "Upar foto", fontSize = 8.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                OutlinedTextField(
                    value = tempNickname,
                    onValueChange = { tempNickname = it },
                    label = { Text("Seu Nome / Nickname") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )

                // Title selector below name
                Text(text = "Selecione seu Título Ativo:", fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.align(Alignment.Start))

                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(allTitles) { t ->
                        val isSelected = activeTitle == t.name
                        Surface(
                            color = if (isSelected) t.color else Color.White,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .border(2.dp, if (isSelected) Color.Black else t.color, RoundedCornerShape(12.dp))
                                .clickable {
                                    onSelectTitle(t.name, t.color)
                                    Toast.makeText(context, "Título ativo: ${t.name}", Toast.LENGTH_SHORT).show()
                                }
                        ) {
                            Text(
                                text = t.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = if (isSelected) Color.White else Color.Black,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                // Dark mode toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.DarkMode, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(text = "Modo Escuro (Dark Mode)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                    Switch(
                        checked = darkTheme,
                        onCheckedChange = { onToggleDarkTheme(it) }
                    )
                }

                Button(
                    onClick = {
                        onUpdateNickname(tempNickname)
                        Toast.makeText(context, "Perfil salvo!", Toast.LENGTH_SHORT).show()
                        onDismiss()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10b981)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Salvar Alterações", fontWeight = FontWeight.Bold, color = Color.White)
                }

                HorizontalDivider()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onDismiss()
                            onNavigateToRanking()
                        }
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.MilitaryTech, contentDescription = null, tint = Color(0xFFf59e0b), modifier = Modifier.size(28.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Ver Ranking Semanal", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Text(text = "Consulte pesquisadores, títulos brilhantes e fotos", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        },
        confirmButton = {}
    )
}
