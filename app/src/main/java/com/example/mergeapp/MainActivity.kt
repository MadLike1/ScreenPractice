package com.example.mergeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mergeapp.ui.theme.MergeappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MergeappTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "navScreen"
    ) {
        composable("navScreen") {
            NavScreen(
                onNavigateMovieDescription = { navController.navigate("movieDescriptionHomeScreen") },
                onNavigateTransactionListCrypto = { navController.navigate("transactionListCrypto") },
                onNavigateCryptoBalance = { navController.navigate("cryptoBalance") },
                onNavigateSpamProtection = { navController.navigate("spamProtection")},
                onNavigateSourceOfFundsScreen = { navController.navigate("sourceOfFundsScreen")},
                onNavigateAccountSettingsScreen = { navController.navigate("accountSettingsScreen")},
                onNavigateTherapyExperienceScreen = { navController.navigate("therapyExperienceScreen")},
                onNavigateInviteAppScreen = { navController.navigate("inviteAppScreen")},
                onNavigateCapsuleChatScreen = { navController.navigate("capsuleChatScreen")},
                onNavigateInterestsScreen = { navController.navigate("interestsScreen")},
                onNavigateLoginScreen = { navController.navigate("loginScreen")},
                onNavigateNotificationSettingsScreen = { navController.navigate("notificationSettingsScreen")},
                onNavigateAppScreen = { navController.navigate("appScreen")},
            )
        }

        MovieDescription(navController)

        CryptoProjects()

        MiscProjects()
    }
}

@Composable
public fun NavScreen(
    onNavigateMovieDescription: () -> Unit,
    onNavigateTransactionListCrypto: () -> Unit,
    onNavigateCryptoBalance: () -> Unit,
    onNavigateSpamProtection: () -> Unit,
    onNavigateSourceOfFundsScreen: () -> Unit,
    onNavigateAccountSettingsScreen: () -> Unit,
    onNavigateTherapyExperienceScreen: () -> Unit,
    onNavigateInviteAppScreen: () -> Unit,
    onNavigateCapsuleChatScreen: () -> Unit,
    onNavigateInterestsScreen: () -> Unit,
    onNavigateLoginScreen: () -> Unit,
    onNavigateNotificationSettingsScreen: () -> Unit,
    onNavigateAppScreen: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start,
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
    ) {
        CreateButtonRow(
            textLeft = stringResource(id = R.string.movieDescScreen),
            textRight = stringResource(id = R.string.transactionCryptoList),
            onNavigateLeft = onNavigateMovieDescription,
            onNavigateRight = onNavigateTransactionListCrypto
        )

        CreateButtonRow(
            textLeft = stringResource(id = R.string.cryptoBalanceScreen),
            textRight = stringResource(id = R.string.spamProtectionScreen),
            onNavigateLeft = onNavigateCryptoBalance,
            onNavigateRight = onNavigateSpamProtection
        )

        CreateButtonRow(
            textLeft = stringResource(id = R.string.sourceOfFundsScreen),
            textRight = stringResource(id = R.string.accountSettingsScreen),
            onNavigateLeft = onNavigateSourceOfFundsScreen,
            onNavigateRight = onNavigateAccountSettingsScreen
        )

        CreateButtonRow(
            textLeft = stringResource(id = R.string.therapyExperienceScreen),
            textRight = stringResource(id = R.string.InviteAppScreen),
            onNavigateLeft = onNavigateTherapyExperienceScreen,
            onNavigateRight = onNavigateInviteAppScreen
        )

        CreateButtonRow(
            textLeft = stringResource(id = R.string.capsuleChatScreen),
            textRight = stringResource(id = R.string.interestsScreen),
            onNavigateLeft = onNavigateCapsuleChatScreen,
            onNavigateRight = onNavigateInterestsScreen
        )

        CreateButtonRow(
            textLeft = stringResource(id = R.string.loginScreen),
            textRight = stringResource(id = R.string.notificationSettingsScreen),
            onNavigateLeft = onNavigateLoginScreen,
            onNavigateRight = onNavigateNotificationSettingsScreen
        )

        CreateButtonRow(
            textLeft = stringResource(id = R.string.appScreen),
            textRight = stringResource(id = R.string.notificationSettingsScreen),
            onNavigateLeft = onNavigateAppScreen,
            onNavigateRight = onNavigateNotificationSettingsScreen
        )
    }
}

@Composable
private fun CreateButtonRow(
    textLeft: String,
    textRight: String,
    onNavigateLeft: () -> Unit,
    onNavigateRight: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
    ) {
        CreateButton(
            text = textLeft,
            onNavigate = onNavigateLeft
        )

        CreateButton(
            text = textRight,
            onNavigate = onNavigateRight
        )
    }
}

@Composable
private fun CreateButton(
    text: String,
    onNavigate: () -> Unit
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .width(148.dp)
            .height(56.dp)
            .background(
                color = Color.Gray,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable{
                onNavigate()
            }
    ) {
        CreateText(
            text = text,
            textSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun GreetingPreview() {
    MergeappTheme {
        AppNavigation()
    }
}