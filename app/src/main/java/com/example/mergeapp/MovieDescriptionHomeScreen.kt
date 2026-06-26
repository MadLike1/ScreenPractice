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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DisplayHomeScreen(onMovieClick: (Movie) -> Unit) {
    Scaffold(
        containerColor = Color(0xFF191931),
        topBar = {
            TopBarDisplay()
        },
        bottomBar = {
            BottomBarDisplay()
        }
    ) { innerPadding ->
        DisplayMovieList(innerPadding, onMovieClick)
    }
}

@Composable
fun DisplayMovieList(innerPadding: PaddingValues, onMovieClick: (Movie) -> Unit) {
    val movies = MovieRepository.movieSettings

    LazyColumn(
        modifier = Modifier
            .padding(innerPadding),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(movies) { movie ->
            CreateMovieItem(
                movie = movie,
                onClick = {onMovieClick(movie)}
            )
        }
    }
}

@Composable
private fun CreateMovieItem(
    movie: Movie,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable{
                onClick()
            },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF24243c),
            contentColor = Color.White
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = movie.posterRes),
                contentDescription = null,
                modifier = Modifier
                    .size(width = 150.dp, height = 225.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            ) {
                CreateText(
                    text = movie.movieName,
                    textSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                )

                Spacer(modifier = Modifier.size(12.dp))

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(width = 100.dp, height = 30.dp)
                        .background(
                            color = Color(0xFF0cb2e2),
                            shape = RoundedCornerShape(16.dp)
                        )
                ) {
                    CreateText(
                        text = "TMDB ${movie.rating}",
                        textSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.size(12.dp))

                CreateText(
                    text = "${movie.dayMonth} ${movie.releaseYear}",
                    textSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    }
}

@Composable
private fun BottomBarDisplay() {
    BottomAppBar(
        modifier = Modifier
            .height(80.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
        containerColor = Color(0xFF34354a),
        contentColor = Color.White,
        actions = {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .clickable(onClick = {}),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_home),
                        contentDescription = null,
                        modifier = Modifier
                            .size(35.dp)
                    )

                    CreateText(
                        text = stringResource(id = R.string.trending),
                        textSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                    )
                }

                Column(
                    modifier = Modifier
                        .clickable(onClick = {}),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_heart),
                        contentDescription = null,
                        modifier = Modifier
                            .size(35.dp)
                    )
                }
            }
        },
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBarDisplay() {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            titleContentColor = Color.White
        ),

        title = {
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                CreateText(
                    text = stringResource(id = R.string.trending_movies)
                )
            }
        },

        actions = {
            IconButton(
                onClick = {},
                modifier = Modifier
                    .padding(8.dp)
                    .size(40.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_mode_toggle),
                    contentDescription = null,
                    modifier = Modifier
                        .size(30.dp),
                    tint = Color.White
                )
            }
        }
    )
}