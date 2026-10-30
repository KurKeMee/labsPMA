package pgu.monin.moninlabpma4.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pgu.monin.moninlabpma4.R

@Composable
fun MenuScreen(
    isAdmin: Boolean,
    onStart: () -> Unit,
    onProfile: () -> Unit,
    onSettings: () -> Unit,
    onAdmin: () -> Unit,
    onExit: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.menu_title), fontSize = 24.sp)
        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onStart,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.button_start)) }
        Button(
            onClick = onProfile,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.button_profile)) }
        Button(
            onClick = onSettings,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.button_settings)) }
        Button(
            onClick = onExit,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.button_exit)) }

        if (isAdmin) {
            Button(onClick = onAdmin, modifier = Modifier.fillMaxWidth()) {
                Text("Администрирование")
            }
        }
    }
}