package com.example.bottombar.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

@Composable
fun MainScreen() {
    val navController = rememberNavController()

    var selectedScreen by remember { mutableStateOf("home") }
//    this variable remembers which screen is selected

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedScreen == "home", //this check whether home is currently selected
                    // == means comparison
                    onClick = { selectedScreen = "home" },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = selectedScreen == "member",
                    onClick = { selectedScreen = "member"},
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Group,
                            contentDescription = "Members"
                        )
                    },
                    label = {
                        Text("Member")
                    }
                )
                NavigationBarItem(
                    selected = selectedScreen == "finance",
                    onClick = { selectedScreen = "finance" },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.AccountBalance,
                            contentDescription = "Finance"
                        )
                    }
                )
                NavigationBarItem(
                    selected = selectedScreen == "profile",
                    onClick = { selectedScreen = "profile" },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profile"
                        )
                    }
                )


            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)

        ){
            when(selectedScreen){
                "home" -> HomeScreen()
                "member" -> MemberScreen()
                "finance" -> FinanceScreen()
                "profile" -> ProfileScreen()
            }
        }
    }
}



