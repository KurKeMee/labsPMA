package pgu.monin.moninlabpma4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import pgu.monin.moninlabpma4.data.User
import pgu.monin.moninlabpma4.ui.AppViewModel
import pgu.monin.moninlabpma4.ui.screens.*

enum class Screen { WELCOME, MENU, SETTINGS, PROFILE, REGISTER, USER_LIST, ADMIN, LOG, GAME }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val prefs = getSharedPreferences("settings", MODE_PRIVATE)

        setContent {
            var isDarkTheme by rememberSaveable {
                mutableStateOf(prefs.getBoolean("is_dark_theme", false))
            }

            val onThemeChange: (Boolean) -> Unit = { newValue ->
                isDarkTheme = newValue
                prefs.edit().putBoolean("is_dark_theme", newValue).apply()
            }

            val viewModel: AppViewModel = viewModel()
            var screen by rememberSaveable { mutableStateOf(Screen.WELCOME) }
            var targetProfileUser by remember { mutableStateOf<User?>(null) }

            MaterialTheme(
                colorScheme = if (isDarkTheme) darkColorScheme() else lightColorScheme()
            ) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    when (screen) {
                        Screen.WELCOME -> WelcomeScreen(
                            viewModel = viewModel,
                            onLoginSuccess = { screen = Screen.MENU },
                            onRegister = { screen = Screen.REGISTER })

                        Screen.MENU -> MenuScreen(
                            isAdmin = viewModel.currentUser?.isAdmin == true,
                            onStart = { screen = Screen.GAME },
                            onProfile = {
                                targetProfileUser = viewModel.currentUser
                                screen = Screen.PROFILE
                            },
                            onSettings = { screen = Screen.SETTINGS },
                            onAdmin = { screen = Screen.ADMIN },
                            onExit = {
                                viewModel.logout()
                                screen = Screen.WELCOME
                            })
                        Screen.GAME -> GameScreen(onBack = { screen = Screen.MENU })
                        Screen.REGISTER -> RegisterScreen(
                            viewModel = viewModel, onRegisterSuccess = { screen = Screen.WELCOME })

                        Screen.PROFILE -> ProfileScreen(
                            user = targetProfileUser,
                            isCurrentUserAdmin = viewModel.currentUser?.isAdmin == true,
                            isTargetAdmin = targetProfileUser?.isAdmin == true,
                            viewModel = viewModel,
                            onMakeAdminClick = {
                                targetProfileUser?.let { viewModel.makeAdmin(it.id) }
                            },
                            onBack = { screen = Screen.MENU })

                        Screen.ADMIN -> AdminScreen(
                            users = viewModel.allUsers.collectAsState().value,
                            onUserClick = { user ->
                                targetProfileUser = user
                                screen = Screen.PROFILE
                            },
                            onViewLogs = { screen = Screen.LOG },
                            onBack = { screen = Screen.MENU })

                        Screen.SETTINGS -> SettingsScreen(
                            isDarkTheme = isDarkTheme,
                            onThemeChange = onThemeChange,
                            onBack = { screen = Screen.MENU })

                        Screen.USER_LIST -> UserListScreen(
                            users = viewModel.allUsers.collectAsState().value,
                            onBack = { screen = Screen.MENU })

                        Screen.LOG -> LogScreen(
                            onBack = { screen = Screen.ADMIN })
                    }
                }
            }
        }
    }
}