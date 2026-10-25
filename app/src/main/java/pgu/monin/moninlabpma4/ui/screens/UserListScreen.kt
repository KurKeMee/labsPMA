package pgu.monin.moninlabpma4.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val avatarColors = listOf(
    0xFFEF9A9A, 0xFFA5D6A7, 0xFF90CAF9, 0xFFFFCC80,
    0xFFCE93D8, 0xFF80CBC4, 0xFFF48FB1, 0xFFB39DDB
).map { it.toInt() }

@Composable
fun UserListScreen(
    users: MutableList<User>,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(users) { user ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color(user.avatarColor))
                    )
                    Spacer(Modifier.width(16.dp))
                    Text(user.name, fontSize = 18.sp)
                }
            }
        }

        Button(
            onClick = {
                users.add(
                    User(
                        name = "Пользователь ${users.size + 1}",
                        avatarColor = avatarColors.random()
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Добавить") }

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Назад в меню") }
    }
}