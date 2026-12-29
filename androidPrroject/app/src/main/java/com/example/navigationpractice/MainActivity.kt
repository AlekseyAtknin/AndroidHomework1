package com.example.navigationpractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigationpractice.ui.theme.NavigationPracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationApp()
        }
    }
}

@Composable
fun NavigationApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavigationScreens.Main.name,
//        modifier = Modifier.fillMaxSize()
    ) {

        composable(route = NavigationScreens.Main.name) {
            MainScreen(
                onClickButton = {navController.navigate(NavigationScreens.Profile.name)}
            )
        }

        composable( route = NavigationScreens.Profile.name) {
            ProfileScreen(
                onBackClicked = {navController.popBackStack(NavigationScreens.Main.name, false)}
            )
        }
    }
}


@Preview
@Composable
fun ShowApp() {
    NavigationPracticeTheme() {
        NavigationApp()
    }
}