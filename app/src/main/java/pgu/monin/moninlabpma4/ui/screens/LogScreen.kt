package pgu.monin.moninlabpma4.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import pgu.monin.moninlabpma4.data.AuthLogger

@Composable
fun LogScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var logText by remember { mutableStateOf("Загрузка...") }

    LaunchedEffect(Unit) {
        logText = withContext(Dispatchers.IO) {
            AuthLogger.readLogs(context)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Логи авторизации", fontSize = 24.sp)
        Spacer(Modifier.height(16.dp))

        Text(
            text = logText,
            fontFamily = FontFamily.Monospace,
            fontSize = 14.sp,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        )

        Spacer(Modifier.height(16.dp))
        Button(
            onClick = onBack, modifier = Modifier.fillMaxWidth()
        ) {
            Text("Назад в Администрирование")
        }
    }
}