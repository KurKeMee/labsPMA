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

@Composable
fun ProfileScreen(userData: UserData, onBack: () -> Unit) {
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
                .background(Color(userData.avatarColor))
        )

        Spacer(Modifier.height(16.dp))
        Text("${stringResource(R.string.label_login)}: ${userData.login}")
        Text("${stringResource(R.string.label_fio)}: ${userData.fio}")
        Text("${stringResource(R.string.label_birthdate)}: ${userData.birth}")
        Text("${stringResource(R.string.label_gender)}: ${userData.gender}")

        Spacer(Modifier.height(24.dp))
        Button(onClick = onBack) { Text("Назад") }
    }
}