package com.example.mergeapp

import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.Alignment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen() {
    Scaffold(
        topBar = {},
        bottomBar = {
            BottomBarDisplay()
        }
    ) { innerPadding ->
        MainScreenLogin(innerPadding)
    }
}

@Composable
private fun MainScreenLogin(innerPadding: PaddingValues) {
    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.size(40.dp))

        LoginText()

        RegisterAccountNote()

        Spacer(modifier = Modifier.size(30.dp))

        TextBox(
            TextLabelId = R.string.usernameLoginScreen,
            IsInputHiddenByDefault = false
        )

        Spacer(modifier = Modifier.size(20.dp))

        TextBox(
            TextLabelId = R.string.password,
            IsInputHiddenByDefault = true
        )

        Spacer(modifier = Modifier.size(20.dp))

        ForgotPasswordText()
    }
}

@Composable
private fun LoginText() {
    Text(
        text = stringResource(id = R.string.login),
        fontSize = 28.sp,
        lineHeight = 32.sp,
        fontWeight = FontWeight.Medium
    )
}

@Composable
private fun RegisterAccountNote() {
    val fullText = stringResource(id = R.string.noaccount)
    val linkText = stringResource(id = R.string.noaccountlink)
    val startIndex = fullText.indexOf(linkText)
    val endIndex = startIndex + linkText.length

    val annotatedString = buildAnnotatedString {
        append(fullText)

        addLink(
            url = LinkAnnotation.Url("https://google.com"),
            start = startIndex,
            end = endIndex
        )

        addStyle(
            style = SpanStyle(
                color = Color(0xFF3F51B5),
                textDecoration = TextDecoration.Underline
            ),
            start = startIndex,
            end = endIndex
        )
    }

    Text(
        text = annotatedString,
        fontSize = 16.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal
    )
}

@Composable
private fun TextBox(
    TextLabelId: Int,
    IsInputHiddenByDefault: Boolean
) {
    var inputText by rememberSaveable { mutableStateOf("") }
    var IsInputHidden by rememberSaveable { mutableStateOf(IsInputHiddenByDefault) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(
            text = stringResource(id = TextLabelId),
            style = TextStyle(
                fontWeight = FontWeight.Normal,
                fontSize = 18.sp
            ),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,

            visualTransformation = if (IsInputHidden) PasswordVisualTransformation() else VisualTransformation.None,

            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color.Transparent,
                unfocusedBorderColor = Color.LightGray
            ),

            trailingIcon = {
                if (IsInputHiddenByDefault) {
                    IconButton(onClick = { IsInputHidden = !IsInputHidden }) {
                        Icon(
                            painter = if (IsInputHidden)
                                painterResource(id = R.drawable.baseline_visibility_off_24)
                            else painterResource(id = R.drawable.baseline_visibility_on_24),
                            contentDescription = null
                        )
                    }
                }
            }
        )
    }
}

@Composable
private fun ForgotPasswordText() {
    val fullText = stringResource(id = R.string.forgotpassword)
    val startIndex = fullText.indexOf(fullText)
    val endIndex = startIndex + fullText.length

    val annotatedString = buildAnnotatedString {
        append(fullText)

        addLink(
            url = LinkAnnotation.Url("https://google.com"),
            start = startIndex,
            end = endIndex
        )

        addStyle(
            style = SpanStyle(
                color = Color(0xFF3F51B5),
                textDecoration = TextDecoration.Underline
            ),
            start = startIndex,
            end = endIndex
        )
    }

    Text(
        text = annotatedString,
        fontSize = 16.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal
    )
}

@Composable
private fun TermsAndConditionsText() {
    val fullText = stringResource(id = R.string.termsandconditionsfull)
    val linkText1 = stringResource(id = R.string.termsandconditionslink)
    val linkText2 = stringResource(id = R.string.privacypolicy)

    val startIndex1 = fullText.indexOf(linkText1)
    val endIndex1 = startIndex1 + linkText1.length

    val startIndex2 = fullText.indexOf(linkText2)
    val endIndex2 = startIndex2 + linkText2.length

    val annotatedString = buildAnnotatedString {
        append(fullText)

        addLink(
            url = LinkAnnotation.Url("https://google.com"),
            start = startIndex1,
            end = endIndex1
        )

        addLink(
            url = LinkAnnotation.Url("https://google.com"),
            start = startIndex2,
            end = endIndex2
        )

        addStyle(
            style = SpanStyle(
                color = Color(0xFF3F51B5),
                textDecoration = TextDecoration.Underline
            ),
            start = startIndex1,
            end = endIndex1
        )

        addStyle(
            style = SpanStyle(
                color = Color(0xFF3F51B5),
                textDecoration = TextDecoration.Underline
            ),
            start = startIndex2,
            end = endIndex2
        )
    }

    Text(
        text = annotatedString,
        fontSize = 16.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal
    )
}

@Composable
private fun BottomBarDisplay() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LoginButton()

        Spacer(modifier = Modifier.size(10.dp))

        TermsAndConditionsText()
    }
}

@Composable
private fun LoginButton() {
    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF3F51B5),
            contentColor = Color.White
        )
    ) {
        Text(
            text = "Log in",
            fontSize = 16.sp,
            lineHeight = 16.sp,

            )
    }
}