package com.example.a4_scaffoldnavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a4_scaffoldnavigation.ui.screens.ScaffoldApp
import com.example.a4_scaffoldnavigation.ui.theme._4_ScaffoldNavigationTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _4_ScaffoldNavigationTheme {
                /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                  NavigationExampleApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }*/
                ScaffoldApp()
            }
        }
    }
}
/*
@Composable
fun NavigationExampleApp(modifier: Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable(route = "home") {
            HomeScreen(navController,modifier)
        }

        composable(route = "second/{parameter}",
            arguments = listOf(
                navArgument("parameter") {
                    type = NavType.StringType
                }
            )
        ) {
            SecondScreen(navController, modifier, it.arguments?.getString("parameter")
            )
        }
    }
}

@Composable
fun HomeScreen(navController: NavController, modifier: Modifier) {
    var text by remember { mutableStateOf("") }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(
            modifier = modifier,
            text = "This is home screen"
        )
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
        )

        Button(
            onClick = { navController.navigate("second/$text")},
            enabled = text.isNotEmpty()
        ) {
            Text("To second")
        }
    }
}

@Composable
fun SecondScreen(navController: NavController, modifier: Modifier, parameter: String?) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(
            modifier = modifier,
            text = "This is second screen"
        )

        Text(
            text = "Parameter from home is $parameter"
        )

        Button(
            onClick = { navController.navigate("home") }
        ) {
            Text("Back to home")
        }
    }
}
*/
