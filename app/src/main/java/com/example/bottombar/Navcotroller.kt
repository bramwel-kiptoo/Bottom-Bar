package com.example.bottombar

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.bottombar.keys.Finance
import com.example.bottombar.keys.Home
import com.example.bottombar.keys.Member
import com.example.bottombar.screens.FinanceScreen
import com.example.bottombar.screens.HomeScreen
import com.example.bottombar.screens.MemberScreen

@Composable
fun AppNavigation(){
    val backStack = rememberNavBackStack(Home) //this creates the navigation back stack with Home as the initial destination

    NavDisplay(  //this display the  current destination represented by the back stack entry
        backStack = backStack,//it display the current destination on the back stack
        onBack = {backStack.removeLastOrNull()},
        entryProvider = entryProvider{   // it tells NavDisplay how to create the UI for each destination e.g Home display HomeScreen()
            entry<Home> {
                HomeScreen(
                    onMembersClick = {
                        backStack.add(Member)
                    },
                    onFinanceClick = {
                        backStack.add(Finance)
                    }
                )
            }
            entry<Member> {
                MemberScreen(
                    onBackClick = {
                        if (backStack.size > 1){//this checks if there is more than one destination to prevent the back stack from becoming empty
                            backStack.removeLastOrNull()
                        }
                    }
                )
            }
            entry<Finance> {
                FinanceScreen()
            }
        }
    )
}









