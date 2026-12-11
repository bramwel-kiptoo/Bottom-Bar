package com.example.bottombar.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import com.example.bottombar.keys.Finance
import com.example.bottombar.keys.Home
import com.example.bottombar.keys.Member
import com.example.bottombar.keys.Profile

@Composable
fun MainScreen() {
    var selectedScreen by remember { mutableStateOf<NavKey>(Home) }
//    this variable remembers which screen is selected



    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedScreen == Home, //this check whether home is currently selected
                    // == means comparison
                    onClick = { selectedScreen = Home },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = selectedScreen == Member,
                    onClick = { selectedScreen = Member },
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
                    selected = selectedScreen == Finance,
                    onClick = { selectedScreen = Finance },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.AccountBalance,
                            contentDescription = "Finance"
                        )
                    },
                    label = { Text("Finance") }
                )
                NavigationBarItem(
                    selected = selectedScreen == Profile,
                    onClick = { selectedScreen = Profile },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profile"
                        )
                    },
                    label = { Text("Profile") }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (selectedScreen) {
                Home -> HomeScreen(
                    onMembersClick = { selectedScreen = Member },
                    onFinanceClick = { selectedScreen = Finance }
                )
                Member -> MemberScreen(
                    onBackClick = { selectedScreen = Home}
                )
                Finance -> FinanceScreen()
                Profile -> ProfileScreen()
            }
        }
    }
}
