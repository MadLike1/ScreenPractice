package com.example.mergeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mergeapp.ui.theme.MergeappTheme

fun NavGraphBuilder.MovieDescription(navController: NavController) {
    composable("movieDescriptionHomeScreen") {
        DisplayHomeScreen(onMovieClick = { movie ->
            navController.navigate("detail/${movie.id}")
        })
    }

    composable(
        route = "detail/{movieId}",
        arguments = listOf(navArgument("movieId") { type = NavType.IntType })
    ) { backStackEntry ->
        val movieId = backStackEntry.arguments?.getInt("movieId")
        val selectedMovie = MovieRepository.movieSettings.find { it.id == movieId }

        if (selectedMovie != null) {
            DisplayMoviePage(
                movie = selectedMovie,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

fun NavGraphBuilder.CryptoProjects() {
    composable("transactionListCrypto") {
        TransactionListCrypto()
    }
    composable("cryptoBalance") {
        CryptoBalanceScreen()
    }

    composable("spamProtection") {
        SpamProtectionScreen()
    }

    composable("sourceOfFundsScreen") {
        SourceOfFundsScreen()
    }

    composable("accountSettingsScreen") {
        AccountSettingsScreen()
    }
}

fun NavGraphBuilder.MiscProjects() {
    composable("therapyExperienceScreen") {
        TherapyExperienceScreen()
    }
    composable("inviteAppScreen") {
        InviteAppScreen()
    }
    composable("capsuleChatScreen") {
        CapsuleChatScreen()
    }
    composable("interestsScreen") {
        InterestsScreen()
    }
    composable("loginScreen") {
        LoginScreen()
    }
    composable("notificationSettingsScreen") {
        NotificationSettingsScreen()
    }
    composable("appScreen") {
        AppScreen()
    }
}