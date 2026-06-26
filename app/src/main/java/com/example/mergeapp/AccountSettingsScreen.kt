package com.example.mergeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AccountSettingsScreen() {
    Scaffold(
        containerColor = Color(0xFF04000f),
        topBar = {
            DisplayTopBar()
        }
    ) { innerPadding ->
        val scrollState = rememberScrollState()

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            UserProfile()

            MainSettings()

            ExtraSettings()

            ExtrasField()

            DeleteAccount()

            SignOutLabel()
        }
    }
}

@Composable
private fun SignOutLabel() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        CreateText(
            text = stringResource(id = R.string.signout),
            textSize = 20.sp,
            color = Color(0xFFFF5858)
        )
    }
}

@Composable
private fun UserProfile() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF151515))
    ) {
        CreateOptionRow(
            mainText = stringResource(id = R.string.usernameAccountSettings),
            subText = stringResource(id = R.string.email),
            imageId = null,
            imageText = stringResource(id = R.string.imageUsername),
            displayArrow = false,
            extraRightText = null
        )
    }
}

@Composable
private fun MainSettings() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF151515))
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            CreateOptionRow(
                mainText = stringResource(id = R.string.personalisation),
                subText = stringResource(id = R.string.createusername),
                imageId = R.drawable.ic_person_profile_sharp,
                imageText = stringResource(id = R.string.imageUsername),
                displayArrow = true,
                extraRightText = null
            )

            CreateOptionRow(
                mainText = stringResource(id = R.string.accountrecovery),
                subText = stringResource(id = R.string.recoveraccountdesc),
                imageId = R.drawable.ic_cog_settings_sharp,
                imageText = stringResource(id = R.string.imageUsername),
                displayArrow = true,
                extraRightText = null

            )

            CreateOptionRow(
                mainText = stringResource(id = R.string.securityandprivacy),
                subText = stringResource(id = R.string.securitykeys),
                imageId = R.drawable.ic_shield_security_sharp,
                imageText = stringResource(id = R.string.imageUsername),
                displayArrow = true,
                extraRightText = null
            )

            CreateOptionRow(
                mainText = stringResource(id = R.string.notificationsettings),
                subText = stringResource(id = R.string.pushnotifications),
                imageId = R.drawable.ic_bell_notification_sharp,
                imageText = stringResource(id = R.string.imageUsername),
                displayArrow = true,
                extraRightText = null
            )

            CreateOptionRow(
                mainText = stringResource(id = R.string.connectedapps),
                subText = null,
                imageId = R.drawable.ic_smartphone_sharp,
                imageText = stringResource(id = R.string.imageUsername),
                displayArrow = true,
                extraRightText = "2"
            )
        }


    }
}

@Composable
private fun ExtraSettings() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF151515))
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            CreateOptionRow(
                mainText = stringResource(id = R.string.controlcenter),
                subText = stringResource(id = R.string.verificationstatus),
                imageId = R.drawable.ic_kyc_verification_sharp,
                imageText = stringResource(id = R.string.imageUsername),
                displayArrow = true,
                extraRightText = null
            )

            CreateOptionRow(
                mainText = stringResource(id = R.string.accountrecovery),
                subText = stringResource(id = R.string.recoveraccountdesc),
                imageId = R.drawable.ic_cog_settings_sharp,
                imageText = stringResource(id = R.string.imageUsername),
                displayArrow = true,
                extraRightText = null

            )

            CreateOptionRow(
                mainText = stringResource(id = R.string.bankaccounts),
                subText = stringResource(id = R.string.managebank),
                imageId = R.drawable.ic_bank_accounts_sharp,
                imageText = stringResource(id = R.string.imageUsername),
                displayArrow = true,
                extraRightText = null
            )
        }


    }
}

@Composable
private fun ExtrasField() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF151515))
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            CreateOptionRow(
                mainText = stringResource(id = R.string.support),
                subText = null,
                imageId = null,
                imageText = null,
                displayArrow = true,
                extraRightText = null
            )

            CreateOptionRow(
                mainText = stringResource(id = R.string.about),
                subText = null,
                imageId = null,
                imageText = null,
                displayArrow = true,
                extraRightText = null
            )

            CreateOptionRow(
                mainText = stringResource(id = R.string.appversion),
                subText = null,
                imageId = null,
                imageText = null,
                displayArrow = false,
                extraRightText = "0.2",
            )
        }
    }

}

@Composable
private fun DeleteAccount() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF151515))
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            CreateOptionRow(
                mainText = stringResource(id = R.string.deleteaccount),
                subText = null,
                imageId = R.drawable.ic_trashcan_sharp,
                imageText = null,
                displayArrow = true,
                extraRightText = null,
                redText = true
            )
        }
    }
}

@Composable
private fun CreateOptionRow(
    mainText: String,
    subText: String?,
    imageId: Int?,
    imageText: String?,
    displayArrow: Boolean = true,
    extraRightText: String?,
    redText: Boolean = false
) {
    Row(
        modifier = Modifier
            .padding(16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (imageId != null || imageText != null) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color(0xFF303030), shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                if (imageId != null) {
                    Image(
                        painter = painterResource(id = imageId),
                        modifier = Modifier
                            .size(20.dp),
                        colorFilter = if (redText) ColorFilter.tint(Color(0xFFFF5858)) else ColorFilter.tint(Color.White),
                        contentDescription = null
                    )
                } else if(imageText != null) {
                    CreateText(
                        text = imageText,
                        textSize = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.size(8.dp))
        }

        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.Start
        ) {
            CreateText(
                text = mainText,
                textSize = 18.sp,
                color = if (redText) Color(0xFFFF5858) else Color.White
            )

            if (subText != null) {
                CreateText(
                    text = subText,
                    textSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        if (extraRightText != null) {
            CreateText(
                text = extraRightText,
                textSize = 16.sp,
                color = if (displayArrow) Color.White else Color.Gray,
            )

            Spacer(modifier = Modifier.size(16.dp))
        }

        if (displayArrow) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_right),
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = Color.Gray
            )
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun DisplayTopBar() {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            titleContentColor = Color.White
        ),

        title = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CreateText(
                    text = stringResource(id = R.string.settings),
                )
            }
        },
        navigationIcon = {
            IconButton(
                onClick = {},
                modifier = Modifier
                    .padding(8.dp)
                    .size(40.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_left),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp),
                    tint = Color.White
                )
            }
        }
    )
}