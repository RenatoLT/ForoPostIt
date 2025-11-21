package com.example.foro.ui.screens.discover

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.foro.model.Post
import com.example.foro.ui.components.BaseScaffold
import com.example.foro.ui.nav.Routes
import com.example.foro.viewmodel.HomeViewModel
import kotlinx.coroutines.flow.combine

@Composable
fun DiscoverScreen(
    homeViewModel: HomeViewModel,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onCreateClick: () -> Unit,
    navController: NavHostController,
    onProfileClick: () -> Unit,
    onPostClick: (Int) -> Unit
) {
    val posts by homeViewModel.posts.collectAsState(initial = emptyList())

    val votesMap by produceState(initialValue = posts.associate { it.id to 0 }, posts) {
        val flows = posts.associate { post -> post.id to homeViewModel.getVoteCount(post.id) }

        // Combinar todos los flujos en uno solo
        if (flows.isNotEmpty()) {
            combine(flows.entries.map { it.value }) { counts ->
                flows.keys.zip(counts).toMap()
            }.collect { value = it }
        }
    }

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    // Filtrar posts por búsqueda y categoría
    val filteredPosts = posts.filter { post ->
        (searchQuery.isBlank() || post.title.contains(searchQuery, ignoreCase = true)) &&
                (selectedCategory == null || post.topic == selectedCategory)
    }



    val categories = posts.map { it.topic }.distinct()

    BaseScaffold(
        navController = navController,
        currentRoute = Routes.HOME,
        isDarkMode = isDarkMode,
        onToggleDarkMode = onToggleDarkMode,
        onCreateClick = onCreateClick,
        onProfileClick = onProfileClick
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Barra de búsqueda
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Buscar noticias...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            )

            // Categorías horizontal scroll
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextButton(
                    onClick = { selectedCategory = null },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = if (selectedCategory == null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                ) {
                    Text("Todas")
                }
                categories.forEach { category ->
                    TextButton(
                        onClick = { selectedCategory = category },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = if (selectedCategory == category) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        Text(category)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Lista de posts
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredPosts) { post ->
                    PostCard(
                        post = post, onClick = { onPostClick(post.id) },
                        homeViewModel = homeViewModel,
                        currentUserId = 1,
                        voteCount = votesMap[post.id] ?:0
                    )
                }
            }
        }
    }
}

@Composable
fun PostCard(
    post: Post,
    voteCount: Int,
    onClick: () -> Unit,
    homeViewModel: HomeViewModel,
    currentUserId: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Imagen (si existe)
            post.image?.let {
                val bitmap = BitmapFactory.decodeByteArray(it, 0, it.size)
                Image(
                    bitmap = bitmap.asImageBitmap(),
                    contentDescription = "Imagen del post",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(30.dp))
                )
            }

            // Texto y botones
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = post.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = post.content.take(80) + if (post.content.length > 80) "..." else "",
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Autor: ${post.authorId}",
                        style = MaterialTheme.typography.labelSmall
                    )

                    // Caja de votos a la derecha
                    Row(
                        modifier = Modifier
                            .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { homeViewModel.votePost(post.id, currentUserId,1) }
                        ) {
                            Icon(Icons.Filled.KeyboardArrowUp, contentDescription = "Upvote")
                        }

                        Text(
                            text = voteCount.toString(),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                        )

                        IconButton(
                            onClick = { homeViewModel.votePost(post.id, currentUserId,-1) }
                        ) {
                            Icon(Icons.Filled.KeyboardArrowDown, contentDescription = "Downvote")
                        }
                    }
                }
            }
        }
    }
}
