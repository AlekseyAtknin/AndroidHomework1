package com.example.navigationpractice

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navigationpractice.ui.theme.NavigationPracticeTheme

@Composable
fun MainScreen(
    onClickButton: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(modifier = modifier) { paddings ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddings)
        ) {
            Text(
                text = "Hello from Main Screen!"
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onClickButton
            ) {
                Text(
                    text = "Click me!"
                )
            }
        }
    }
}

@Preview
@Composable
fun Show() {
    NavigationPracticeTheme() {
        MainScreen(
            onClickButton = {}
        )
    }
}