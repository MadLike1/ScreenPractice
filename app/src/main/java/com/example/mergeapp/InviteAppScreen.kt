package com.example.mergeapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InviteAppScreen() {
    var showSheet by remember {mutableStateOf(false)}
    val sentInvitations = remember {mutableStateListOf<String>()}
    val maxInvites by remember {mutableStateOf(15)}
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    Image(
        painter = painterResource(id = R.drawable.background_photo),
        modifier = Modifier
            .fillMaxSize()
            .blur(12.dp),
        contentDescription = null,
        contentScale = ContentScale.Crop
    )

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp)
            ) {
                TopBarDisplay(
                    onSelectionChanged = { newSheetStatus ->
                        showSheet = newSheetStatus
                    },
                )
            }
        },
        bottomBar = {
            BottomBar()
        }
    ) { innerPadding ->
        GreetingText(innerPadding)
    }

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            containerColor = Color(0xFF121212),
            scrimColor = Color.Transparent,
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
            sheetState = sheetState,
        ) {
            InviteMenu(
                onInviteAdded = { newEmail ->
                    if (sentInvitations.count() < maxInvites) {
                        sentInvitations.add(newEmail)
                    }
                },
                sentInvitations = sentInvitations,
                maxInvites = maxInvites
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBarDisplay(
    onSelectionChanged: (Boolean) -> Unit,
) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
        ),

        title = {
            DaysOfTheWeek()
        },
        navigationIcon = {
            ProfileIcon()
        },
        actions = {
            ScaffoldActions(onSelectionChanged)
        }
    )
}

@Composable
private fun DaysOfTheWeek() {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(top = 32.dp)
        ) {
            CreateDayOfTheWeekLabel("S")
            CreateDayOfTheWeekLabel("M")
            CreateDayOfTheWeekLabel("T")
            CreateDayOfTheWeekLabel("W")
            CreateDayOfTheWeekLabel("T")
            CreateDayOfTheWeekLabel("F")
            CreateDayOfTheWeekLabel("S")
        }
    }
}

@Composable
private fun ProfileIcon() {
    Box(
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_white_circle),
            modifier = Modifier
                .size(50.dp),
            contentDescription = null,
            colorFilter = ColorFilter.tint(Color.LightGray)
        )

        Text(
            text = stringResource(R.string.usernameInviteScreen),
            fontSize = 18.sp,
            lineHeight = 18.sp,
            color = Color(0xFFA6A6A6),
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun ScaffoldActions(
    onSelectionChanged: (Boolean) -> Unit,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier

    ) {
        InviteIcon(onSelectionChanged)
        SettingsIcon()
    }
}

@Composable
private fun InviteIcon(
    onSelectionChanged: (Boolean) -> Unit,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .clickable{
                onSelectionChanged(true)
            }
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_paper_plane),
            modifier = Modifier
                .size(30.dp)
                .scale(scaleX = 1.2f, scaleY = 1.0f)
                .rotate(-45f),
            contentDescription = null,
            colorFilter = ColorFilter.tint(Color.LightGray)
        )

        Image(
            painter = painterResource(id = R.drawable.ic_white_circle),
            modifier = Modifier
                .size(15.dp)
                .offset(x = 10.dp, y = (-10).dp),
            contentDescription = null,
            colorFilter = ColorFilter.tint(Color(0xFF8C9CD3))
        )
    }
}

@Composable
private fun SettingsIcon() {
    Image(
        painter = painterResource(id = R.drawable.ic_settings_gear),
        modifier = Modifier
            .size(30.dp),
        contentDescription = null,
        colorFilter = ColorFilter.tint(Color.LightGray)
    )
}

@Composable
private fun CreateDayOfTheWeekLabel(
    textLabel: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .alpha(0.3f)
                .background(
                    color = Color.LightGray,
                    shape = RoundedCornerShape(1.dp)
                )
        )

        Text(
            text = textLabel,
            fontSize = 16.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.LightGray,
            modifier = Modifier
                .alpha(0.3f)
        )
    }
}

@Composable
private fun GreetingText(
    innerPadding: PaddingValues
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = stringResource(R.string.welcome),
                fontSize = 28.sp,
                lineHeight = 28.sp,
                color = Color(0xFFE8E8E8),
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(R.string.welcome_desc),
                fontSize = 14.sp,
                lineHeight = 16.sp,
                color = Color(0xFFD7D7D7),
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }

}

@Composable
private fun BottomBar() {
    Box(modifier = Modifier
        .padding(16.dp)
        .padding(bottom = 36.dp)
    ) {
        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            enabled = true,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE5E5E5),
                contentColor = Color.DarkGray,
            )
        ) {
            Row() {
                Text(
                    text = "Next",
                    fontSize = 18.sp,
                    lineHeight = 18.sp,
                )

                Spacer(modifier = Modifier.padding(horizontal = 4.dp))

                Image(
                    painter = painterResource(id = R.drawable.outline_line_end_arrow_notch_24),
                    contentDescription = null,
                    modifier = Modifier
                        .size(25.dp),
                    colorFilter = ColorFilter.tint(Color.DarkGray)
                )
            }
        }
    }
}

@Composable
private fun InviteMenu(
    onInviteAdded: (String) -> Unit,
    sentInvitations: SnapshotStateList<String>,
    maxInvites: Int
) {
    val invitesLeft = maxInvites - sentInvitations.count()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .navigationBarsPadding()
    ) {
        InvitesWarningText(invitesLeft)

        Spacer(modifier = Modifier.height(12.dp))

        EmailInputWindow(onInviteAdded)

        Spacer(modifier = Modifier.height(8.dp))

        InvitationsSent(sentInvitations)
    }
}

@Composable
private fun InvitesWarningText(
    invitesLeft: Int
) {
    Text(
        text = stringResource(id = R.string.invites_left, invitesLeft),
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White
    )
    Spacer(modifier = Modifier.height(12.dp))
    Text(
        text = stringResource(id = R.string.invites_menu_desc),
        color = Color.LightGray,
        fontSize = 14.sp
    )
}

@Composable
private fun EmailInputWindow(
    onInviteAdded: (String) -> Unit
) {
    var emailText by remember { mutableStateOf("") }

    Text(
        text = stringResource(id = R.string.invite),
        color = Color.Gray,
        fontSize = 14.sp
    )



    TextField(
        value = emailText,
        onValueChange = {emailText = it},
        placeholder = {
            Text("Email address", color = Color.Gray)
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color(0xFF1E1E1E),
            unfocusedContainerColor = Color(0xFF1E1E1E),
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent,
            cursorColor = Color.White,
            focusedTextColor = Color.White
        ),
        trailingIcon = {
            InviteButton(
                onInviteAdded = onInviteAdded,
                onButtonClick = {emailText = ""},
                emailText = emailText
            )
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        singleLine = true
    )
}

@Composable()
private fun InviteButton(
    onInviteAdded: (String) -> Unit,
    onButtonClick: () -> Unit,
    emailText: String
) {
    Box(modifier = Modifier
        .padding(8.dp)
    ) {
        Button(
            onClick = {
                if (emailText.isNotBlank()) {
                    onInviteAdded(emailText)
                    onButtonClick()
                }
            },
            modifier = Modifier
                .width(76.dp)
                .height(28.dp),

            enabled = true,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.DarkGray,
            ),
            contentPadding = PaddingValues(0.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = stringResource(id = R.string.invite),
                    fontSize = 14.sp,
                    lineHeight = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    softWrap = false,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.padding(horizontal = 2.dp))

                Image(
                    painter = painterResource(id = R.drawable.ic_plus),
                    contentDescription = null,
                    modifier = Modifier
                        .size(18.dp),
                    colorFilter = ColorFilter.tint(Color.Black)
                )
            }
        }
    }
}

@Composable()
private fun InvitationsSent(
    sentInvitations: SnapshotStateList<String>,
) {
    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp.dp

    if (sentInvitations.count() > 0) {
        Column() {
            Text(
                text = stringResource(id = R.string.invitations_sent),
                color = Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 0.dp, max = screenHeight * 0.3f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(sentInvitations) { email ->
                    CreateInvitedPersonLabel(email)
                }
            }
        }
    }
}

@Composable
private fun CreateInvitedPersonLabel(
    email: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = email,
            color = Color.White,
            fontSize = 16.sp,
            lineHeight = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )

        InvitedTag()
    }
}

//

@Composable()
private fun InvitedTag() {
    Box(
        modifier = Modifier
            .padding(end = 4.dp)
            .width(84.dp)
            .height(28.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(id = R.string.invited),
                fontSize = 14.sp,
                lineHeight = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                softWrap = false,
                maxLines = 1
            )

            Spacer(modifier = Modifier.padding(horizontal = 2.dp))

            Image(
                painter = painterResource(id = R.drawable.ic_check_white),
                contentDescription = null,
                modifier = Modifier
                    .size(18.dp),
                colorFilter = ColorFilter.tint(Color.Black)
            )
        }
    }
}