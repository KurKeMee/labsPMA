package pgu.monin.moninlabpma4.ui.screens

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pgu.monin.moninlabpma4.data.User

@Composable
fun AdminScreen(
    users: List<User>,
    onUserClick: (User) -> Unit,
    onViewLogs: () -> Unit,
    onBack: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Список пользователей", fontSize = 24.sp)

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(users) { user ->
                Row(modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onUserClick(user) }
                        .padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    UserAvatar(user)
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(user.fio, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(if (user.isAdmin) "Администратор" else "Пользователь", color = Color.Gray)
                    }
                }
                Divider()
            }
        }
        Button(
            onClick = onViewLogs,
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        ) {
            Text("Просмотр логов авторизации")
        }
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Назад") }
    }
}

@Composable
fun UserAvatar(user: User, size: Dp = 120.dp) {
    val bitmap = remember(user.avatarUri) {
        user.avatarUri?.let { BitmapFactory.decodeFile(it) }
    }

    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color(user.avatarColor)),
        contentAlignment = Alignment.Center
    ) {
        if (bitmap != null) {
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    }
}