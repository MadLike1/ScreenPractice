package com.example.mergeapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InterestsScreen() {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopBarDisplay()
        }
    ) {innerPadding ->
        val selectedInterests = remember { mutableStateListOf<String>() }
        val interestsData = mapOf(
            stringResource(R.string.android) to listOf(stringResource(R.string.jetpackcompose), stringResource(R.string.kotlinAndroid), stringResource(R.string.jetpack)),
            stringResource(R.string.programming) to listOf(stringResource(R.string.kotlinProgramming), stringResource(R.string.declarative), stringResource(R.string.java)),
            stringResource(R.string.technology) to listOf(stringResource(R.string.pixel), stringResource(R.string.google))
        )

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .fillMaxSize()
        ) {
            interestsData.forEach { (category, items) ->
                stickyHeader {
                    CreateCategoryHeader(category)
                }

                items(items) { item ->
                    CreateChecklistItem(
                        label = item,
                        isSelected = selectedInterests.contains(item),
                        onToggle = { isChecked ->
                            if (isChecked) selectedInterests.add(item)
                            else selectedInterests.remove(item)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CreateCategoryHeader(
    title: String
) {
    Column(
        modifier = Modifier
            .padding(vertical = 12.dp)
    ) {
        CreateText(
            text = title,
            textSize = 18.sp,
            color = Color.DarkGray
        )
    }

}

@Composable
fun CreateChecklistItem(
    label: String,
    isSelected: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Column() {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {onToggle(!isSelected)}
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.LightGray, shape = RoundedCornerShape(4.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_interest),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp)
                )
            }

            Spacer(modifier = Modifier.size(16.dp))

            CreateText(
                text = label,
                textSize = 18.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.weight(1f))

            Checkbox(
                checked = isSelected,
                onCheckedChange = null
            )
        }

        Spacer(modifier = Modifier.size(4.dp))

        Box(
            modifier = Modifier
                .padding(start = 68.dp)
                .height(1.dp)
                .fillMaxWidth()
                .background(Color.LightGray)
        )

        Spacer(modifier = Modifier.size(4.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBarDisplay() {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFFdd0e3c),
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
            actionIconContentColor = Color.White
        ),
        navigationIcon = {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(start = 8.dp, end = 16.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_terminal_prompt),
                    contentDescription = null,
                    modifier = Modifier
                        .size(30.dp)
                )
            }

        },
        title = {
            CreateText(
                text = stringResource(id = R.string.interests),
                textSize = 22.sp,
            )
        }
    )
}