package pgu.monin.moninlabpma4.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pgu.monin.moninlabpma4.R

private val avatarColors = listOf(
    0xFFEF9A9A, 0xFFA5D6A7, 0xFF90CAF9, 0xFFFFCC80,
    0xFFCE93D8, 0xFF80CBC4, 0xFFF48FB1, 0xFFB39DDB
).map { it.toInt() }

@Composable
fun RegisterScreen(
    onRegister: (UserData) -> Unit,
    onBack: () -> Unit
) {
    var login by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var fio by rememberSaveable { mutableStateOf("") }
    var birth by rememberSaveable { mutableStateOf("") }
    var gender by rememberSaveable { mutableStateOf("") }
    var avatarColor by rememberSaveable { mutableStateOf(avatarColors.first()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(stringResource(R.string.register_title), fontSize = 24.sp)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = login,
            onValueChange = { login = it },
            label = { Text(stringResource(R.string.hint_login)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(stringResource(R.string.hint_password)) },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = fio,
            onValueChange = { fio = it },
            label = { Text(stringResource(R.string.label_fio)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = birth,
            onValueChange = { birth = it },
            label = { Text(stringResource(R.string.label_birthdate)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))
        Text(stringResource(R.string.label_gender))

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = gender == "М",
                onClick = { gender = "М" }
            )
            Text("М")
            Spacer(Modifier.width(16.dp))
            RadioButton(
                selected = gender == "Ж",
                onClick = { gender = "Ж" }
            )
            Text("Ж")
        }

        Spacer(Modifier.height(16.dp))
        Text("Аватар (нажми, чтобы сменить)")
        Spacer(Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color(avatarColor))
                .clickable { avatarColor = avatarColors.random() }
        )

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                onRegister(
                    UserData(
                        login = login,
                        fio = fio,
                        birth = birth,
                        gender = gender.ifBlank { "не указан" },
                        avatarColor = avatarColor
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.button_register)) }

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Назад") }
    }
}