package com.example.mergeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.collections.get

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TherapyExperienceScreen() {
    var currentIndex by remember { mutableStateOf(0) }
    val currentQuestion = SurveyQuestionData.questions[currentIndex]
    val progressFactor = currentIndex.toFloat() / SurveyQuestionData.questions.size
    var selectedCard by remember {mutableStateOf(-1)}

    Scaffold(
        containerColor = Color(0xFF04000f),
        topBar = {
            TopAppBar(
                progressFactor = progressFactor,
                onSelectionChanged = { newSelectedCard ->
                    selectedCard = newSelectedCard
                    currentIndex = (currentIndex - 1).coerceIn(0, SurveyQuestionData.questions.size - 1)
                },
            )
        },
        bottomBar = {
            BottomBar(
                onSelectionChanged = { newSelectedCard ->
                    selectedCard = newSelectedCard
                    currentIndex = (currentIndex + 1).coerceIn(0, SurveyQuestionData.questions.size - 1)
                },
                selectedCard = selectedCard
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = SurveyQuestionData.questions[currentIndex].title,
                fontSize = 28.sp,
                lineHeight = 32.sp,
                fontWeight = FontWeight.Normal,
                color = Color.White,
            )

            Spacer(modifier = Modifier.padding(top = 36.dp))

            CreateButtons(
                currentIndex = currentIndex,
                selectedCard = selectedCard,
                onSelectionChanged = { newSelectedCard ->
                    selectedCard = newSelectedCard
                }
            )
        }
    }
}

@Composable
private fun BottomBar(
    onSelectionChanged: (Int) -> Unit,
    selectedCard: Int
) {
    Box(modifier = Modifier
        .padding(16.dp)
        .padding(bottom = 36.dp)
    ) {
        Button(
            onClick = {
                onSelectionChanged(-1)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            enabled = selectedCard != -1,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Black,
                disabledContainerColor = Color.Gray,
                disabledContentColor = Color.Black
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
                    colorFilter = ColorFilter.tint(Color.Black)
                )
            }
        }
    }
}

@Composable
private fun CreateButtons(
    currentIndex: Int,
    selectedCard: Int,
    onSelectionChanged: (Int) -> Unit
) {
    for (i in 0..<SurveyQuestionData.questions[currentIndex].answers.size) {
        ButtonSelection(
            title = SurveyQuestionData.questions[currentIndex].answers[i].header,
            subtitle = SurveyQuestionData.questions[currentIndex].answers[i].description,
            selectedCard = selectedCard,
            currentCard = i,
            onSelectionChanged = onSelectionChanged
        )

        Spacer(modifier = Modifier.padding(top = 16.dp))
    }
}

@Composable
private fun ButtonSelection(
    title: String,
    subtitle: String,
    selectedCard: Int,
    currentCard: Int,
    onSelectionChanged: (Int) -> Unit
){

    val isSelected = selectedCard == currentCard

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = isSelected,
                onClick = {onSelectionChanged(currentCard)}
            ),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2d2d2d),
        ),
        border = BorderStroke(
            width = 2.dp,
            color = if (isSelected) Color.Gray else Color.Transparent
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 18.sp,
                lineHeight = 20.sp,
                fontWeight = FontWeight.Normal,
                color = Color.White
            )

            Spacer(modifier = Modifier.padding(top = 6.dp))

            Text(
                text = subtitle,
                fontSize = 16.sp,
                lineHeight = 18.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopAppBar(
    progressFactor: Float,
    onSelectionChanged: (Int) -> Unit
){
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF04000f),
            titleContentColor = Color.White
        ),

        navigationIcon = {
            IconButton(onClick = {
                onSelectionChanged(-1)
            }) {
                Image(
                    painter = painterResource(id = R.drawable.baseline_arrow_back_24),
                    contentDescription = null,
                    modifier = Modifier
                        .size(35.dp),
                    colorFilter = ColorFilter.tint(Color.LightGray)
                )
            }
        },

        title = {
            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier
                    .width(300.dp)
                    .height(1.dp)
                    .background(Color.DarkGray)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progressFactor)
                        .fillMaxHeight()
                        .background(Color.LightGray),
                )
            }
        },

        actions = {
            Image(
                painter = painterResource(id = R.drawable.baseline_close_24),
                contentDescription = null,
                modifier = Modifier
                    .size(35.dp),
                colorFilter = ColorFilter.tint(Color.DarkGray)
            )
        }
    )
}