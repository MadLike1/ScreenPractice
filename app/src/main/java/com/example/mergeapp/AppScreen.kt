package com.example.mergeapp

import android.graphics.Paint
import android.media.Image
import android.os.Bundle
import android.view.RoundedCorner
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorProducer
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AppScreen() {
    Scaffold(
        containerColor = Color(0xFF1b1b1b),
        topBar = {
            TopBarDisplay()
        }
    ) {innerPadding ->
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.size(32.dp))

            WifiIcon()

            Spacer(modifier = Modifier.size(16.dp))

            ConnectionRequiredText()

            Spacer(modifier = Modifier.size(24.dp))

            NoInternetConnectionAlert()

            Spacer(modifier = Modifier.size(24.dp))

            ConnectionRequiredForText()

            Spacer(modifier = Modifier.size(132.dp))

            RetryConnectionButton()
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
        title = {},
        navigationIcon = {
            Icon(
                painter = painterResource(id = R.drawable.baseline_close_24),
                contentDescription = null,
                modifier = Modifier
                    .size(36.dp)
                    .offset(y = 8.dp),
                tint = Color.White
            )
        }
    )
}

@Composable
private fun WifiIcon() {
    Image(
        painter = painterResource(id = R.drawable.wifi_icon),
        contentDescription = null,
        modifier = Modifier
            .size(124.dp)
    )
}

@Composable
private fun ConnectionRequiredText() {
    CreateText(
        text = stringResource(id = R.string.connectionrequired),
        textSize = 24.sp,
        fontWeight = FontWeight.Medium
    )

    Spacer(modifier = Modifier.size(16.dp))

    CreateText(
        text = stringResource(id = R.string.walletapp),
        textSize = 14.sp,
        color = Color.Gray,
        lineHeight = 24.sp,
        fontWeight = FontWeight.Normal,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun NoInternetConnectionAlert() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFF29211f),
                shape = RoundedCornerShape(24.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFF925459),
                shape = RoundedCornerShape(24.dp)
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            NoWifiIcon()

            CreateText(
                text = stringResource(id = R.string.nointernet),
                textSize = 16.sp,
                color = Color(0xFF925459),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun ConnectionRequiredForText() {
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start,
        modifier = Modifier
            .fillMaxWidth()
    ) {
        CreateText(
            text = stringResource(id = R.string.connectionrequiredfor),
            textSize = 18.sp,
            color = Color.White,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.size(18.dp))

        CreateText(
            text = stringResource(id = R.string.realtime),
            textSize = 14.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.size(12.dp))

        CreateText(
            text = stringResource(id = R.string.transactionprocessing),
            textSize = 14.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.size(12.dp))

        CreateText(
            text = stringResource(id = R.string.appconnetivity),
            textSize = 14.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.size(12.dp))

        CreateText(
            text = stringResource(id = R.string.livemarketdata),
            textSize = 14.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun NoWifiIcon() {
    Box(
        modifier = Modifier
            .size(42.dp)
            .background(
                color = Color(0xFF352724),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_wifi),
            contentDescription = null,
            modifier = Modifier
                .size(16.dp),
            colorFilter = ColorFilter.tint(Color(0xFF925459))
        )
    }
}

@Composable
private fun RetryConnectionButton() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFFd5e52c),
                shape = RoundedCornerShape(32.dp)
            )
            .padding(vertical = 18.dp),
        contentAlignment = Alignment.Center
    ) {
        CreateText(
            text = stringResource(id = R.string.retryconnection),
            textSize = 16.sp,
            color = Color.Black,
            fontWeight = FontWeight.Medium
        )
    }
}