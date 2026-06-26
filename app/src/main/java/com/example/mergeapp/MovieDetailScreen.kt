package com.example.mergeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MovieDetailScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Composable
fun DisplayMoviePage(movie: Movie, onBackClick: () -> Unit) {
    Scaffold(
        containerColor = Color(0xFF191931),
        topBar = {
            TopBarDisplay(onBackClick = onBackClick)
        }
    ) { innerPadding ->
        MoviePage(innerPadding, movie)
    }
}

@Composable
fun MoviePage(innerPadding: PaddingValues, movie: Movie) {
    val scrollState = rememberScrollState()

    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
            .padding(horizontal = 32.dp, vertical = 16.dp)
            .verticalScroll(scrollState)
    ) {
        Image(
            painter = painterResource(id = movie.posterRes),
            contentDescription = null,
            modifier = Modifier
                .size(width = 225.dp, height = 350.dp)
                .clip(androidx.compose.foundation.shape.RoundedCornerShape(48.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.size(20.dp))

        CreateText(
            text = movie.movieName,
            textSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.size(8.dp))

        MovieRating(movie)

        CreateDivider()

        CreateText(
            text = movie.quote,
            textSize = 22.sp,
            color = Color.LightGray
        )

        CreateDivider()

        CreateText(
            text = movie.description,
            textSize = 18.sp,
            color = Color.LightGray
        )

        CreateDivider()
    }
}

@Composable
public fun CreateDivider() {
    HorizontalDivider(
        modifier = Modifier
            .padding(horizontal = 28.dp, vertical = 16.dp),
        thickness = 1.dp,
        color = Color.DarkGray
    )
}
@Composable
private fun MovieRating(movie: Movie) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val textSize = 20.sp

        CreateText(
            text = movie.releaseYear,
            textSize = textSize,
            fontWeight = FontWeight.Bold
        )

        CreateText(
            text = stringResource(id = R.string.slash),
            textSize = textSize,
            fontWeight = FontWeight.Bold
        )

        CreateText(
            text = movie.genre,
            textSize = textSize,
            fontWeight = FontWeight.Bold
        )

        CreateText(
            text = stringResource(id = R.string.slash),
            textSize = textSize,
            fontWeight = FontWeight.Bold
        )

        CreateText(
            text = movie.rating.toString(),
            textSize = textSize,
            fontWeight = FontWeight.Bold
        )

        Icon(
            painter = painterResource(id = R.drawable.ic_star),
            contentDescription = null,
            modifier = Modifier
                .size(16.dp),
            tint = Color.White
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBarDisplay(onBackClick: () -> Unit) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            titleContentColor = Color.White
        ),

        navigationIcon = {
            IconButton(
                onClick = { onBackClick() },
                modifier = Modifier
                    .padding(8.dp)
                    .size(40.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_arrow_back_24),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp),
                    tint = Color.White
                )
            }
        },

        title = {
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                CreateText(
                    text = stringResource(id = R.string.movie_detail)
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
                    painter = painterResource(id = R.drawable.ic_heart),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp),
                    tint = Color.White
                )
            }
        }
    )
}

@Composable
public fun CreateText(
    text: String,
    textSize: TextUnit = 24.sp,
    lineHeight: TextUnit = textSize * 1.2,
    fontWeight: FontWeight = FontWeight.Medium,
    color: Color = Color.White,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Center
) {
    Text(
        text = text,
        fontSize = textSize,
        lineHeight = lineHeight,
        fontWeight = fontWeight,
        color = color,
        textAlign = textAlign,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun GreetingPreview() {
    //DisplayMoviePage(MovieRepository.movieSettings[3])
}