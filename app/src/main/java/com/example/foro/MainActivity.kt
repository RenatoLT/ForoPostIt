package com.example.foro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.navigation.compose.rememberNavController
import com.example.foro.database.AppDatabase
import com.example.foro.repository.CommentRepository
import com.example.foro.repository.PostRepository
import com.example.foro.repository.UserRepository
import com.example.foro.ui.nav.NavGraph
import com.example.foro.ui.nav.Routes
import com.example.foro.ui.theme.ForoTheme
import com.example.foro.viewmodel.AuthViewModel
import com.example.foro.viewmodel.HomeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getInstance(applicationContext)
        val postRepository = PostRepository(database.postDao())
        val userRepository = UserRepository(database.userDao())
        val commentRepository = CommentRepository(database.commentDao())
        val homeViewModel = HomeViewModel(
            postRepository,
            commentRepository = commentRepository,
            postVoteDao = database.postVoteDao(),
            userDao = database.userDao(),
        )

        val authViewModel = AuthViewModel()

        setContent {
            var isDarkMode by remember { mutableStateOf(false) }
            val navController = rememberNavController()

            // Estado del usuario actual (leído desde DataStore)
            var currentUserId by remember { mutableStateOf<Int?>(null) }
            var isLoading by remember { mutableStateOf(true) }

            // Leer usuario guardado en DataStore cuando inicia la app
            LaunchedEffect(Unit) {
                authViewModel.getCurrentUser(this@MainActivity).collect { (id, _) ->
                    currentUserId = id?.toIntOrNull()
                    isLoading = false
                }
            }

            // Mientras carga, muestra un Splash o pantalla vacía
            if (isLoading) {
                ForoTheme {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            } else {
                ForoTheme(darkTheme = isDarkMode) {
                    NavGraph(
                        navController = navController,
                        homeViewModel = homeViewModel,
                        isDarkMode = isDarkMode,
                        onToggleDarkMode = { isDarkMode = !isDarkMode },
                        currentUserId = currentUserId ?: -1,
                        startDestination = if (currentUserId != null) Routes.HOME else Routes.LOGIN
                    )
                }
            }
        }
    }
}
