package com.example.foro.ui.nav.top

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onProfileClick: () -> Unit
) {
    TopAppBar(
        title = { Text("Foro Noticias") },
        navigationIcon = {
            IconButton(onClick = { onToggleDarkMode() }) {
                Icon(
                    imageVector = if (isDarkMode) Icons.Filled.Star else Icons.Filled.Star,
                    contentDescription = "Toggle Dark/Light Mode"
                )
            }
        },
        actions = {
            IconButton(onClick = { onProfileClick() }) {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = "Mi Perfil"
                )
            }
        },
        modifier = Modifier,
        colors = TopAppBarDefaults.mediumTopAppBarColors()
    )
}