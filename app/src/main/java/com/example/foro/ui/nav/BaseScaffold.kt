package com.example.foro.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.foro.ui.nav.bot.BotBar
import com.example.foro.ui.nav.button.ButtonCreate
import com.example.foro.ui.nav.top.TopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseScaffold(
    navController: NavHostController,
    currentRoute: String?,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onCreateClick: () -> Unit,
    onProfileClick: () -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {
            TopBar(
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode,
                onProfileClick = onProfileClick
            )
        },
        bottomBar = {
            BotBar(
                navController = navController,
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode,
            )
        },
        floatingActionButton = {
            ButtonCreate(onClick = onCreateClick)
        }
    ) { paddingValues ->
        content(paddingValues)
    }
}
