package pgu.monin.moninlabpma4

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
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
import androidx.compose.ui.platform.LocalContext
import pgu.monin.moninlabpma4.ui.screens.MenuScreen
import pgu.monin.moninlabpma4.ui.screens.ProfileScreen
import pgu.monin.moninlabpma4.ui.screens.RegisterScreen
import pgu.monin.moninlabpma4.ui.screens.SettingsScreen
import pgu.monin.moninlabpma4.ui.screens.User
import pgu.monin.moninlabpma4.ui.screens.UserData
import pgu.monin.moninlabpma4.ui.screens.UserListScreen
import pgu.monin.moninlabpma4.ui.screens.WelcomeScreen

enum class Screen { WELCOME, MENU, SETTINGS, PROFILE, REGISTER, USER_LIST }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { App() }
    }
}

@Composable
fun App() {
    var isDarkTheme by rememberSaveable { mutableStateOf(false) }
    var screen by rememberSaveable { mutableStateOf(Screen.WELCOME) }
    var userData by remember { mutableStateOf(UserData()) }
    val users = remember {
        mutableStateListOf(
            User("Иванов И.И.", 0xFFEF9A9A.toInt()),
            User("Петров П.П.", 0xFFA5D6A7.toInt()),
        )
    }

    val context = LocalContext.current

    MaterialTheme(
        colorScheme = if (isDarkTheme) darkColorScheme() else lightColorScheme()
    ) {
        Surface(modifier = Modifier.fillMaxSize()) {
            when (screen) {

                Screen.WELCOME -> WelcomeScreen(
                    onLogin = { screen = Screen.MENU },
                    onRegister = { screen = Screen.REGISTER },
                    onExit = { (context as? Activity)?.finishAffinity() }
                )

                Screen.MENU -> MenuScreen(
                    onStart = { screen = Screen.USER_LIST },
                    onProfile = { screen = Screen.PROFILE },
                    onSettings = { screen = Screen.SETTINGS },
                    onReport = { sendReport(context) },
                    onExit = { (context as? Activity)?.finishAffinity() }
                )

                Screen.SETTINGS -> SettingsScreen(
                    isDarkTheme = isDarkTheme,
                    onThemeChange = { isDarkTheme = it },
                    onBack = { screen = Screen.MENU }
                )

                Screen.PROFILE -> ProfileScreen(
                    userData = userData,
                    onBack = { screen = Screen.MENU }
                )

                Screen.REGISTER -> RegisterScreen(
                    onRegister = { data ->
                        userData = data
                        screen = Screen.PROFILE
                    },
                    onBack = { screen = Screen.WELCOME }
                )

                Screen.USER_LIST -> UserListScreen(
                    users = users,
                    onBack = { screen = Screen.MENU }
                )
            }
        }
    }
}

fun sendReport(context: Context) {
    val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:support@example.com")
        putExtra(Intent.EXTRA_SUBJECT, "Проблема в приложении")
    }
    if (emailIntent.resolveActivity(context.packageManager) != null) {
        context.startActivity(emailIntent)
        return
    }
    val dialIntent = Intent(
        Intent.ACTION_DIAL,
        Uri.parse("tel:+70000000000")
    )
    if (dialIntent.resolveActivity(context.packageManager) != null) {
        context.startActivity(dialIntent)
    }
}