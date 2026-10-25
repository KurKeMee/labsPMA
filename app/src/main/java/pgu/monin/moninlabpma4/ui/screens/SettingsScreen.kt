package pgu.monin.moninlabpma4.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pgu.monin.moninlabpma4.R

@Composable
fun SettingsScreen(
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(stringResource(R.string.settings_theme), fontSize = 20.sp)
        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = !isDarkTheme,
                onClick = { onThemeChange(false) }
            )
            Text(stringResource(R.string.theme_light))
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = isDarkTheme,
                onClick = { onThemeChange(true) }
            )
            Text(stringResource(R.string.theme_dark))
        }

        Spacer(Modifier.height(24.dp))
        Button(onClick = onBack) { Text("Назад") }
    }
}