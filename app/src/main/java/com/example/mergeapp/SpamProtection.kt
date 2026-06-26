package com.example.mergeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.runtime.remember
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
fun SpamProtectionScreen() {
    Scaffold(
        containerColor = Color(0xFFf5f5f3),
        topBar = {
            TopBarDisplay()
        }
    ) {innerPadding ->
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 8.dp, vertical = 32.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
            ) {
                CreateText(
                    text = stringResource(id = R.string.spamprotection),
                    color = Color.Black,
                    fontWeight = FontWeight.Normal,
                    textSize = 28.sp
                )

                Spacer(modifier = Modifier.size(16.dp))

                CreateText(
                    text = stringResource(id = R.string.safewallet),
                    color = Color.Gray,
                    fontWeight = FontWeight.Normal,
                    textSize = 16.sp
                )
            }


            Spacer(modifier = Modifier.size(16.dp))

            SettingsRow()

            Spacer(modifier = Modifier.size(16.dp))

            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
            ) {
                CreateText(
                    text = stringResource(id = R.string.target),
                    color = Color.Gray,
                    fontWeight = FontWeight.Normal,
                    textSize = 16.sp
                )
            }
        }
    }
}

@Composable
private fun SettingsRow() {
    var spamprotectionSetting by remember{mutableStateOf(false)}

    Box(
        modifier = Modifier
            .background(color = Color.White, RoundedCornerShape(24.dp))
            .fillMaxWidth(),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(color = Color(0xFFf5f5f3), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_umbrella),
                    contentDescription = null,
                    modifier = Modifier
                        .size(16.dp),
                )
            }

            Spacer(modifier = Modifier.size(8.dp))

            Column() {
                CreateText(
                    text = stringResource(id = R.string.spamtokens),
                    color = Color.Black,
                    fontWeight = FontWeight.Normal,
                    textSize = 16.sp
                )

                CreateText(
                    text = stringResource(id = R.string.enableprotection),
                    color = Color.Gray,
                    fontWeight = FontWeight.Normal,
                    textSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Switch(
                checked = spamprotectionSetting,
                onCheckedChange = { spamprotectionSetting = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = Color(0xFFD4E157),
                    uncheckedBorderColor = Color.Transparent,
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color.LightGray
                )
            )
        }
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