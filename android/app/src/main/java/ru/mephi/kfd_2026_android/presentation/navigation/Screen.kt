package ru.mephi.kfd_2026_android.presentation.navigation

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object NewsList : Screen("news_list")
    data object NewsCreate : Screen("news_create")
    data class NewsEdit(val id: Long) : Screen("news_edit/$id") {
        companion object { const val ROUTE = "news_edit/{newsId}" }
    }
    data class NewsDetail(val id: Long) : Screen("news_detail/$id") {
        companion object { const val ROUTE = "news_detail/{newsId}" }
    }
    data object Profile : Screen("profile")
}
