package pgu.monin.moninlabpma4.ui.screens

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class RpsChoice(val title: String) {
    ROCK("Камень"), PAPER("Бумага"), SCISSORS("Ножницы")
}

@Composable
fun GameScreen(onBack: () -> Unit) {
    var playerChoice by remember { mutableStateOf<RpsChoice?>(null) }
    var cpuChoice by remember { mutableStateOf<RpsChoice?>(null) }
    var resultText by remember { mutableStateOf("Сделайте выбор") }
    val context = LocalContext.current

    fun vibratePhone() {
        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager =
                context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vibratorManager.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(500)
        }
    }

    fun play(player: RpsChoice) {
        playerChoice = player
        val cpu = RpsChoice.entries.random()
        cpuChoice = cpu

        resultText = when {
            player == cpu -> "Ничья!"
            (player == RpsChoice.ROCK && cpu == RpsChoice.SCISSORS) ||
                    (player == RpsChoice.PAPER && cpu == RpsChoice.ROCK) ||
                    (player == RpsChoice.SCISSORS && cpu == RpsChoice.PAPER) -> "Вы победили!"

            else -> {
                vibratePhone()
                "Вы проиграли!"
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Камень-Ножницы-Бумага", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(32.dp))

        Text("Ваш выбор: ${playerChoice?.title ?: "-"}", fontSize = 18.sp)
        Text("Выбор ПК: ${cpuChoice?.title ?: "-"}", fontSize = 18.sp)

        Spacer(Modifier.height(16.dp))
        Text(
            text = resultText,
            fontSize = 22.sp,
            color = if (resultText.contains("проиграли")) androidx.compose.ui.graphics.Color.Red else androidx.compose.ui.graphics.Color.Unspecified
        )
        Spacer(Modifier.height(32.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { play(RpsChoice.ROCK) }) { Text("Камень") }
            Button(onClick = { play(RpsChoice.PAPER) }) { Text("Бумага") }
            Button(onClick = { play(RpsChoice.SCISSORS) }) { Text("Ножницы") }
        }

        Spacer(Modifier.height(48.dp))
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text("Назад в меню")
        }
    }
}