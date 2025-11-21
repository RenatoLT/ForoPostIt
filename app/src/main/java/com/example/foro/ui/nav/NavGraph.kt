package com.example.foro.ui.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.foro.ui.screens.create.CreatePostScreen
import com.example.foro.ui.screens.detail.PostDetailScreen
import com.example.foro.ui.screens.discover.DiscoverScreen
import com.example.foro.ui.screens.home.HomeScreen
import com.example.foro.ui.screens.login.LoginScreen
import com.example.foro.ui.screens.login.RegisterScreen
import com.example.foro.ui.screens.profile.ProfileScreen
import com.example.foro.viewmodel.AuthViewModel
import com.example.foro.viewmodel.CreatePostViewModel
import com.example.foro.viewmodel.HomeViewModel


@Composable
fun NavGraph(
    navController: NavHostController,
    homeViewModel: HomeViewModel,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    currentUserId: Int,
    modifier: Modifier = Modifier,
    startDestination: String = Routes.LOGIN
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        //  Home
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = homeViewModel,
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode,
                onProfileClick = { navController.navigate(Routes.PROFILE) },
                onPostClick = { postId -> navController.navigate(Routes.postDetail(postId)) },
                navController = navController,
                onCreateClick = { navController.navigate(Routes.CREATE) },
                currentUserId = currentUserId
            )
        }

        //REGISTRO
        composable(Routes.REGISTER) {
            RegisterScreen(
                onNavigateBack = { navController.popBackStack() },
                onRegisterSuccess = {
                    navController.navigate(Routes.HOME)
                })
        }

        //LOGIN
        composable ( Routes.LOGIN ) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Routes.REGISTER) },
                onLoginSuccess = { navController.navigate(Routes.HOME) },
            )
        }

        //  Discover
        composable(Routes.DISCOVER) {
            DiscoverScreen(
                homeViewModel = homeViewModel,
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode,
                onProfileClick = { navController.navigate(Routes.PROFILE) },
                onPostClick = { postId -> navController.navigate(Routes.postDetail(postId)) },
                navController = navController,
                onCreateClick = { navController.navigate(Routes.CREATE) }
            )
        }

        //  Profile
        composable(Routes.PROFILE) {
            val authViewModel: AuthViewModel = viewModel()

            ProfileScreen(
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode,
                onNavigateToCreate = { navController.navigate(Routes.CREATE) },
                navController = navController,
                authViewModel = authViewModel,
                currentUserId = currentUserId
            )
        }

        //  Crear post
        composable(Routes.CREATE) {
            val createPostViewModel: CreatePostViewModel = viewModel()


            CreatePostScreen(
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode,
                navController = navController,
                onProfileClick = { navController.navigate(Routes.PROFILE) },
                viewModel = createPostViewModel,
                authorId = currentUserId,
            )
        }

        //  Detalle de post
        composable(
            route = Routes.POST_DETAIL,
            arguments = listOf(navArgument("postId") { type = NavType.IntType })
        ) { backStackEntry ->
            val postId = backStackEntry.arguments?.getInt("postId") ?: 0
            PostDetailScreen(
                postId = postId,
                currentUserId = currentUserId,
                homeViewModel = homeViewModel,
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode,
                onProfileClick = { navController.navigate(Routes.PROFILE) },
                onNavigateBack = { navController.popBackStack() },
                navController = navController,
                onCreateClick = { navController.navigate(Routes.CREATE) }
            )
        }
    }
}
