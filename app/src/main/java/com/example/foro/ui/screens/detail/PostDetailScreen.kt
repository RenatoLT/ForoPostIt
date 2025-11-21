package com.example.foro.ui.screens.detail

import android.graphics.BitmapFactory
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.foro.dao.UserDao
import com.example.foro.ui.components.BaseScaffold
import com.example.foro.ui.nav.Routes
import com.example.foro.viewmodel.HomeViewModel

@Composable
fun PostDetailScreen(
    postId: Int,
    currentUserId: Int,
    navController: NavHostController,
    homeViewModel: HomeViewModel,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onProfileClick: () -> Unit,
    onNavigateBack: () -> Unit = {},
    onCreateClick: () -> Unit
) {
    var newComment by remember { mutableStateOf("") }
    val voteCount by homeViewModel.getVoteCount(postId).collectAsState(initial = 0)
    Text("Votos: $voteCount")

    val post by homeViewModel.getPostFlowById(postId).collectAsState(initial = null)
    val comments by homeViewModel.getCommentsForPost(postId).collectAsState(initial = emptyList())

    BaseScaffold(
        navController = navController,
        currentRoute = Routes.HOME,
        isDarkMode = isDarkMode,
        onToggleDarkMode = onToggleDarkMode,
        onCreateClick = onCreateClick,
        onProfileClick = onProfileClick
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                //  Título
                Text(
                    text = post?.title ?: "Título no encontrado",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
                )

                //  Temática
                if (!post?.topic.isNullOrEmpty()) {
                    Text(
                        text = post!!.topic,
                        style = MaterialTheme.typography.labelMedium.copy(color = Color.Gray),
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Imagen (si existe)
                post?.image?.let {
                    val bitmap = BitmapFactory.decodeByteArray(it, 0, it.size)
                    Image(
                        bitmap = bitmap.asImageBitmap(),
                        contentDescription = "Imagen del post",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .border(1.dp, Color.LightGray, RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                //  Autor
                Text(
                    text = "Autor: ${post?.authorId ?: "Desconocido"}",
                    style = MaterialTheme.typography.labelMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                //  Contenido
                Text(
                    text = post?.content ?: "Contenido no disponible",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                //  Votos y botones
                post?.let { postData ->
                    // Observa la cantidad de votos en tiempo real
                    val voteCount by homeViewModel.getVoteCount(postData.id).collectAsState(initial = 0)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Color.Gray)
                        ) {
                            Row {
                                IconButton(onClick = {
                                    post?.let { homeViewModel.votePost(postData.id, currentUserId,1) }
                                }){
                                    Icon(Icons.Filled.KeyboardArrowUp, contentDescription = "Upvote")
                                }
                                Divider(
                                    color = Color.Gray,
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .width(1.dp)
                                )
                                IconButton(onClick = {
                                    post?.let {
                                        homeViewModel.votePost(
                                            postData.id,
                                            currentUserId,
                                            -1
                                        )
                                    }
                                }) {
                                    Icon(Icons.Filled.KeyboardArrowDown, contentDescription = "Downvote")
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Votos: $voteCount",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))

                //  Caja de comentario
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextField(
                        value = newComment,
                        onValueChange = { newComment = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Escribe un comentario...") },
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = {
                            if (newComment.isNotBlank()) {
                                homeViewModel.addComment(postId, currentUserId, newComment)
                                newComment = ""
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Text("Enviar")
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Divider(thickness = 1.dp)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Comentarios:", style = MaterialTheme.typography.titleMedium)
            }

            //  Lista de comentarios con fecha
            items(comments) { comment ->
                val dateText = java.text.SimpleDateFormat(
                    "dd/MM/yyyy HH:mm",
                    java.util.Locale.getDefault()
                ).format(java.util.Date(comment.time))

                // Obtener el nombre del usuario que escribió este comentario
                val username by homeViewModel.getUsername(comment.userId).collectAsState(initial = "Desconocido")

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color.Gray.copy(alpha = 0.2f), RoundedCornerShape(10.dp))
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("$username:", fontWeight = FontWeight.Bold)
                        Text(dateText, style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray))
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(comment.text)
                }
            }
        }
    }
}


