package ru.mephi.kfd_2026_android.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf
import ru.mephi.kfd_2026_android.domain.repository.AuthRepository
import ru.mephi.kfd_2026_android.presentation.screen.auth.LoginScreen
import ru.mephi.kfd_2026_android.presentation.screen.auth.RegisterScreen
import ru.mephi.kfd_2026_android.presentation.screen.news.create.NewsCreateScreen
import ru.mephi.kfd_2026_android.presentation.screen.news.detail.NewsDetailScreen
import ru.mephi.kfd_2026_android.presentation.screen.news.list.NewsListScreen
import ru.mephi.kfd_2026_android.presentation.screen.profile.ProfileScreen

@Composable
fun AppNavGraph(authRepository: AuthRepository) {
    val navController = rememberNavController()
    val isLoggedIn by authRepository.isLoggedIn().collectAsState(initial = false)

    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn) Screen.NewsList.route else Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { navController.navigate(Screen.NewsList.route) { popUpTo(0) } },
                onGoToRegister = { navController.navigate(Screen.Register.route) }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = { navController.navigate(Screen.NewsList.route) { popUpTo(0) } },
                onGoToLogin = { navController.popBackStack() }
            )
        }
        composable(Screen.NewsList.route) {
            NewsListScreen(
                onNewsClick = { id -> navController.navigate(Screen.NewsDetail(id).route) },
                onCreateClick = { navController.navigate(Screen.NewsCreate.route) },
                onProfileClick = { navController.navigate(Screen.Profile.route) }
            )
        }
        composable(
            route = Screen.NewsDetail.ROUTE,
            arguments = listOf(navArgument("newsId") { type = NavType.LongType })
        ) { backStack ->
            val newsId = backStack.arguments!!.getLong("newsId")
            NewsDetailScreen(
                viewModel = koinViewModel(parameters = { parametersOf(newsId) }),
                onBack = { navController.popBackStack() },
                onEditClick = { navController.navigate(Screen.NewsEdit(newsId).route) }
            )
        }
        composable(Screen.NewsCreate.route) {
            NewsCreateScreen(
                viewModel = koinViewModel(parameters = { parametersOf(null) }),
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.NewsEdit.ROUTE,
            arguments = listOf(navArgument("newsId") { type = NavType.LongType })
        ) { backStack ->
            val newsId = backStack.arguments!!.getLong("newsId")
            NewsCreateScreen(
                viewModel = koinViewModel(parameters = { parametersOf(newsId) }),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onLogout = { navController.navigate(Screen.Login.route) { popUpTo(0) } },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
