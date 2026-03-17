package ru.mephi.kfd_2026_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.koin.android.ext.android.inject
import ru.mephi.kfd_2026_android.domain.repository.AuthRepository
import ru.mephi.kfd_2026_android.presentation.navigation.AppNavGraph
import ru.mephi.kfd_2026_android.ui.theme.Kfd_2026_androidTheme

class MainActivity : ComponentActivity() {
    private val authRepository: AuthRepository by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kfd_2026_androidTheme {
                AppNavGraph(authRepository = authRepository)
            }
        }
    }
}
