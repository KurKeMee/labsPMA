package pgu.monin.moninlabpma4.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import pgu.monin.moninlabpma4.R
import pgu.monin.moninlabpma4.data.User
import pgu.monin.moninlabpma4.ui.AppViewModel

@Composable
fun ProfileScreen(
    user: User?,
    isCurrentUserAdmin: Boolean,
    isTargetAdmin: Boolean,
    viewModel: AppViewModel,
    onMakeAdminClick: () -> Unit,
    onBack: () -> Unit
) {
    if (user == null) return
    var description by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.profile_title), fontSize = 24.sp)
        Spacer(Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color(user.avatarColor))
        )

        Spacer(Modifier.height(16.dp))
        Text("${stringResource(R.string.label_login)}: ${user.login}")
        Text("${stringResource(R.string.label_fio)}: ${user.fio}")
        Text("${stringResource(R.string.label_birthdate)}: ${user.birth}")
        Text("${stringResource(R.string.label_gender)}: ${user.gender}")
        Text("Описание: ${viewModel.currentUser?.description}")
        Text("Статус: ${if (isTargetAdmin) "Администратор" else "Пользователь"}")
        if(viewModel.currentUser?.id == user.id) {
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Описание") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
//                    viewModel.changeDescription(
//                        description, user.id,
//                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Изменить") }
        }
        Spacer(Modifier.height(24.dp))


        if (isCurrentUserAdmin && !isTargetAdmin) {
            Button(onClick = onMakeAdminClick) {
                Text("Сделать администратором")
            }
        }

        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text("Назад") }
    }
}