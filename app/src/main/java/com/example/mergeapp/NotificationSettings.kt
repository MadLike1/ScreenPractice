package com.example.mergeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NotificationSettingsScreen() {
    Scaffold(
        containerColor = Color(0xFFf5f5f3),
        topBar = {
            TopBarDisplay()
        }
    ) {innerPadding ->
        var allowNotifications by rememberSaveable { mutableStateOf(true) }

        var cryptoSwapped by rememberSaveable { mutableStateOf(true) }
        var purchasedCrypto by rememberSaveable { mutableStateOf(true) }
        var fiatReceived by rememberSaveable { mutableStateOf(true) }

        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 32.dp)
        ) {
            CreateText(
                text = stringResource(id = R.string.notificationsettings),
                color = Color.DarkGray,
                textSize = 28.sp
            )

            Column(
                modifier = Modifier
                    .padding(vertical = 18.dp, horizontal = 16.dp)
            ) {
                CreateText(
                    text = stringResource(id = R.string.control),
                    color = Color.Gray,
                    textSize = 12.sp
                )
            }


            SettingsGroup {
                SettingsRow(
                    label = stringResource(id = R.string.allowpush),
                    checked = allowNotifications,
                    onCheckedChange = { allowNotifications = it }
                )
            }


            if (allowNotifications) {
                Text(
                    text = stringResource(id = R.string.transactionactivities),
                    modifier = Modifier
                        .padding(top = 24.dp, bottom = 8.dp, start = 16.dp),
                    color = Color.Gray,
                    style = MaterialTheme.typography.labelLarge
                )

                SettingsGroup {
                    SettingsRow(
                        label = stringResource(id = R.string.cryptoswapped),
                        checked = cryptoSwapped,
                        onCheckedChange = { cryptoSwapped = it }
                    )

                    SettingsRow(
                        label = stringResource(id = R.string.purchasedcrypto),
                        checked = purchasedCrypto,
                        onCheckedChange = { purchasedCrypto = it }
                    )

                    SettingsRow(
                        label = stringResource(id = R.string.flatreceived),
                        checked = fiatReceived,
                        onCheckedChange = { fiatReceived = it }
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsGroup(content: @Composable ColumnScope.() -> Unit) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column() {
            content()
        }
    }
}

@Composable
private fun SettingsRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFFD4E157),
            )
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBarDisplay() {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent
        ),
        navigationIcon = {
            Image(
                painter = painterResource(id = R.drawable.ic_back_arrow),
                contentDescription = null,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .size(35.dp),
                colorFilter = ColorFilter.tint(Color.DarkGray)
            )
        },
        title = {}
    )
}