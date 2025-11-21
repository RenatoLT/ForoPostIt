package com.example.foro.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.foro.ui.components.BaseScaffold
import com.example.foro.ui.nav.Routes
import com.example.foro.ui.screens.discover.PostCard
import com.example.foro.viewmodel.HomeViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    navController: NavHostController,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onProfileClick: () -> Unit,
    onPostClick: (Int) -> Unit,
    onCreateClick: () -> Unit,
    currentUserId: Int
) {
    val posts by viewModel.posts.collectAsState(initial = emptyList())

    val voteFlowsMap = remember(posts) {
        posts.associate { post ->
            post.id to viewModel.getVoteCount(post.id)
        }
    }

    val combinedVotesFlow: Flow<Map<Int, Int>> = remember(voteFlowsMap) {
        if (voteFlowsMap.isEmpty()) {
            flowOf(emptyMap())
        } else {
            val flowsList = voteFlowsMap.values.toList()
            combine(*flowsList.toTypedArray()) { counts ->
                voteFlowsMap.keys.zip(counts).toMap()
            }
        }
    }

    val votesMap by combinedVotesFlow.collectAsState(
        initial = posts.associate { it.id to 0 }
    )

    val topPosts by remember(posts, votesMap) {
        derivedStateOf {
            posts.sortedByDescending { votesMap[it.id] ?: 0 }.take(4)
        }
    }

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
            Text(
                text = "Noticias destacadas",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(topPosts.size) { index ->
                    val post = topPosts[index]
                    val voteCount = votesMap[post.id] ?: 0
                    PostCard(
                        post = post,
                        voteCount = voteCount,
                        onClick = { onPostClick(post.id) },
                        homeViewModel = viewModel,
                        currentUserId = currentUserId
                    )
                }
            }
        }
    }
}
