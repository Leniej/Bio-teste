package com.example.ui.screens

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.components.CartoonCard

data class RankUser(
    val name: String,
    val score: Int,
    val title: String,
    val titleColor: Color,
    val photoUri: Uri?,
    val emojiAvatar: String
)

@Composable
fun RankingScreen(
    currentUserNickname: String,
    currentUserScore: Int,
    currentUserTitle: String,
    currentUserTitleColor: Color,
    currentUserPhotoUri: Uri?
) {
    val defaultRankUsers = listOf(
        RankUser("Mendel_Rei", 15, "Mestre da Genética", Color(0xFFf59e0b), null, "🧬"),
        RankUser("Ecologa_Costeira", 15, "Titã dos Manguezais", Color(0xFF06b6d4), null, "🌎"),
        RankUser("Darwin_Fan", 14, "Oráculo Celular", Color(0xFFec4899), null, "🔬"),
        RankUser("BioEstudante_PB", 12, "Pesquisador Jr", Color(0xFF64748b), null, "🌿")
    )

    val allUsers = (defaultRankUsers + RankUser(
        name = currentUserNickname,
        score = currentUserScore,
        title = currentUserTitle,
        titleColor = currentUserTitleColor,
        photoUri = currentUserPhotoUri,
        emojiAvatar = "🧬"
    )).sortedByDescending { it.score }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(text = "🏆 Ranking Semanal da Arena", fontWeight = FontWeight.Black, fontSize = 20.sp)
            Text(text = "Pesquisadores destacados com títulos brilhantes e fotos.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        itemsIndexed(allUsers) { index, user ->
            val isMe = user.name == currentUserNickname
            val bg = if (isMe) Color(0xFFe0f2fe) else Color.White

            CartoonCard(backgroundColor = bg) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "#${index + 1}",
                            fontWeight = FontWeight.Black,
                            fontSize = 18.sp,
                            modifier = Modifier.width(32.dp)
                        )

                        // Avatar / Photo
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .border(2.dp, Color.Black, CircleShape)
                                .background(Color(0xFF0284c7), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            if (user.photoUri != null) {
                                AsyncImage(
                                    model = user.photoUri,
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize().clip(CircleShape)
                                )
                            } else {
                                Text(text = user.emojiAvatar, fontSize = 20.sp)
                            }
                        }

                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(text = user.name + if (isMe) " (Você)" else "", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            }
                            if (user.title.isNotEmpty()) {
                                Surface(
                                    color = user.titleColor.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.border(1.dp, user.titleColor, RoundedCornerShape(8.dp)).padding(top = 2.dp)
                                ) {
                                    Text(
                                        text = user.title,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 10.sp,
                                        color = user.titleColor,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        color = Color(0xFFfef08a),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.border(2.dp, Color.Black, RoundedCornerShape(12.dp))
                    ) {
                        Text(
                            text = "${user.score} pts",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}
