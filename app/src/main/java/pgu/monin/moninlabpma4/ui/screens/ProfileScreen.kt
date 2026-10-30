package pgu.monin.moninlabpma4.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pgu.monin.moninlabpma4.R
import pgu.monin.moninlabpma4.data.User

@Composable
fun ProfileScreen(
    user: User?,
    isCurrentUserAdmin: Boolean,
    isTargetAdmin: Boolean,
    onMakeAdminClick: () -> Unit,
    onBack: () -> Unit
) {
    if (user == null) return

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

        Spacer(Modifier.height(24.dp))
        Text("Статус: ${if (isTargetAdmin) "Администратор" else "Пользователь"}")

        if (isCurrentUserAdmin && !isTargetAdmin) {
            Button(onClick = onMakeAdminClick) {
                Text("Сделать администратором")
            }
        }

        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text("Назад") }
    }
}