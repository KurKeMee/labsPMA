package pgu.monin.moninlabpma4.ui.screens

import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pgu.monin.moninlabpma4.R
import pgu.monin.moninlabpma4.data.User
import pgu.monin.moninlabpma4.ui.AppViewModel
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val avatarColors = listOf(
    0xFFEF9A9A, 0xFFA5D6A7, 0xFF90CAF9, 0xFFFFCC80, 0xFFCE93D8, 0xFF80CBC4, 0xFFF48FB1, 0xFFB39DDB
).map { it.toInt() }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    viewModel: AppViewModel, onRegisterSuccess: () -> Unit
) {
    var login by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var fio by rememberSaveable { mutableStateOf("") }
    var birth by rememberSaveable { mutableStateOf("") }
    var gender by rememberSaveable { mutableStateOf("") }
    var avatarColor by rememberSaveable { mutableIntStateOf(avatarColors.first()) }
    var avatarBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var avatarUriPath by remember { mutableStateOf<String?>(null) }
    var showDatePicker by remember { mutableStateOf(false) }
    val context = LocalContext.current;
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            avatarBitmap = bitmap
            avatarUriPath = saveImageToInternalStorage(context, bitmap)
        }
    }

    val isFormValid =
        login.isNotBlank() && password.isNotBlank() && fio.isNotBlank() && birth.isNotBlank() && gender.isNotBlank()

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
            isError = login.isBlank(),
            supportingText = {
                if (login.isBlank()) Text("Поле не может быть пустым")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(stringResource(R.string.hint_password)) },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            isError = password.isBlank(),
            supportingText = {
                if (password.isBlank()) Text("Поле не может быть пустым")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = fio,
            onValueChange = { fio = it },
            label = { Text(stringResource(R.string.label_fio)) },
            singleLine = true,
            isError = fio.isBlank(),
            supportingText = {
                if (fio.isBlank()) Text("Поле не может быть пустым")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = birth,
                onValueChange = {},
                readOnly = true,
                label = { Text("Дата рождения") },
                isError = birth.isBlank(),
                supportingText = { if (birth.isBlank()) Text("Выберите дату") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = MaterialTheme.colorScheme.onSurface,
                    disabledBorderColor = MaterialTheme.colorScheme.outline,
                    disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
                enabled = false
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable { showDatePicker = true }
            )
        }

        if (showDatePicker) {
            val datePickerState = rememberDatePickerState()
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val formatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
                            birth = formatter.format(Date(millis))
                        }
                        showDatePicker = false
                    }) { Text("ОК") }
                },
                dismissButton = {
                    TextButton(onClick = { showDatePicker = false }) { Text("Отмена") }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        Spacer(Modifier.height(8.dp))
        Text(stringResource(R.string.label_gender))

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = gender == "М", onClick = { gender = "М" })
            Text("М")
            Spacer(Modifier.width(16.dp))
            RadioButton(
                selected = gender == "Ж", onClick = { gender = "Ж" })
            Text("Ж")
        }

        if (gender.isBlank()) {
            Text(
                text = "Выберите пол",
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 16.dp)
            )
        }

        Spacer(Modifier.height(16.dp))
        Text("Аватар:")
        Spacer(Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(if (avatarBitmap == null) Color(avatarColor) else Color.Transparent)
                .clickable { cameraLauncher.launch(null) },
            contentAlignment = Alignment.Center
        ) {
            if (avatarBitmap != null) {
                Image(
                    bitmap = avatarBitmap!!.asImageBitmap(),
                    contentDescription = "Аватар",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Text("Нажмите\nдля фото", textAlign = androidx.compose.ui.text.style.TextAlign.Center, color = Color.White)
            }
        }

        if (viewModel.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        } else {
            Button(
                onClick = {
                    val newUser = User(
                        login = login,
                        password = password,
                        fio = fio,
                        birth = birth,
                        gender = gender,
                        avatarColor = avatarColor,
                        description = "",
                        avatarUri = avatarUriPath,
                    )
                    viewModel.register(newUser) {
                        onRegisterSuccess()
                    }
                }, enabled = isFormValid,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Зарегистрироваться")
            }
        }
    }
}

fun saveImageToInternalStorage(context: android.content.Context, bitmap: Bitmap): String {
    val file = File(context.filesDir, "avatar_${System.currentTimeMillis()}.jpg")
    val stream = FileOutputStream(file)
    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, stream)
    stream.flush()
    stream.close()
    return file.absolutePath // Возвращаем путь к файлу
}