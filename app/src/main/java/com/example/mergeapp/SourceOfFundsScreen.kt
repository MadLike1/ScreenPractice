package com.example.mergeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SourceOfFundsScreen() {
    var selectedOption by remember { mutableStateOf("") }

    Scaffold(
        containerColor = Color(0xFFf5f5f3),
        topBar = {
            TopBarDisplay()
        }
    ) {innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxWidth()
                .padding(horizontal = 22.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            TitleSection()

            Spacer(modifier = Modifier.size(16.dp))

            OptionList(
                selectedOption = selectedOption,
                onSelect = {newOption ->
                    selectedOption = newOption
                }
            )

            Spacer(modifier = Modifier.size(32.dp))

            ContinueButton(selectedOption != "")
        }

    }
}


@Composable
private fun TitleSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CreateText(
                text = stringResource(id = R.string.sourceoffunds),
                color = Color.Black,
                fontWeight = FontWeight.Normal,
                textSize = 36.sp
            )

            CreateText(
                text = stringResource(id = R.string.selectsource),
                color = Color.Gray,
                fontWeight = FontWeight.Normal,
                textSize = 16.sp
            )
        }
    }
}

@Composable
private fun OptionList(
    onSelect: (String) -> Unit,
    selectedOption: String
) {
    val options = listOf(
        stringResource(id = R.string.salary),
        stringResource(id = R.string.businessincome),
        stringResource(id = R.string.personalsavings),
        stringResource(id = R.string.pension),
        stringResource(id = R.string.socialwelfare),
        stringResource(id = R.string.employmentinsurance),
        stringResource(id = R.string.loans),
        stringResource(id = R.string.interestanddividends),
        stringResource(id = R.string.inheritance),
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.White, shape = RoundedCornerShape(16.dp)),
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .padding(vertical = 24.dp),
        ) {
            options.forEach { option ->
                CreateOption(
                    title = option,
                    isSelected = (option == selectedOption),
                    onSelect = { onSelect(option) }
                )
            }
        }
    }
}

@Composable
private fun CreateOption(
    title: String,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .padding(vertical = 12.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        CreateText(
            text = title,
            color = Color.Black,
            fontWeight = FontWeight.Normal,
            textSize = 18.sp
        )
        if (isSelected) {
            Image(
                painter = painterResource(id = R.drawable.ic_check),
                contentDescription = null,
                modifier = Modifier
                    .size(16.dp),
                colorFilter = ColorFilter.tint(Color.DarkGray)
            )
        }
    }
}

@Composable
private fun ContinueButton(
    Selected: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {}
            .background(
                color = if (Selected) Color(0xFFd4e429) else Color(0xFF9BA81E),
                shape = RoundedCornerShape(48.dp)
            ),
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(vertical = 24.dp)
                .fillMaxWidth()
        ) {
            CreateText(
                text = stringResource(id = R.string.continue1),
                color = Color.Black,
                fontWeight = FontWeight.Medium,
                textSize = 18.sp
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