package com.example.navigationpractice

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen(
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(modifier = modifier) { paddings ->
        Column(modifier = Modifier.padding(paddings)) {
            Text( text = "It's Profile Screen!")

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onBackClicked
            ) {
                Text(
                    text = "Back to Main Screen"
                )
            }
        }
    }
}