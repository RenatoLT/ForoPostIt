package com.example.foro.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.example.foro.repository.UserRepository
import com.example.foro.ui.components.BaseScaffold
import com.example.foro.ui.nav.Routes
import com.example.foro.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

@Composable
fun ProfileScreen(
    navController: NavHostController,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onNavigateToCreate: () -> Unit,
    authViewModel: AuthViewModel,
    currentUserId: Int
) {
    var username by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    LaunchedEffect(currentUserId) {
        authViewModel.getUsernameById(currentUserId) { name ->
            username = name
        }
    }

    BaseScaffold(
        navController = navController,
        currentRoute = Routes.PROFILE,
        isDarkMode = isDarkMode,
        onToggleDarkMode = onToggleDarkMode,
        onCreateClick = onNavigateToCreate,
        onProfileClick = { }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "👤 Mi perfil",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (username != null) {
                Text("Bienvenido, $username")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                // 🚀 Ejecutar logout en CoroutineScope
                scope.launch {
                    authViewModel.logout()
                    authViewModel.clearUser(context)
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.PROFILE) { inclusive = true }
                    }
                }
            }) {
                Text("Cerrar sesión")
            }
        }
    }
}




