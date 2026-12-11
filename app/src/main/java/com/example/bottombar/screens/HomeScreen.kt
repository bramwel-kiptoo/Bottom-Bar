package com.example.bottombar.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onMembersClick: () -> Unit,
    onFinanceClick: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to Dashboard")

    Spacer(modifier = Modifier.height(20.dp))

    Button(onClick = onMembersClick) {
        Text("Open Members")
    }
    Spacer(modifier = Modifier.height(20.dp))

    Button(onClick = onFinanceClick) {
        Text("Open Finance")
    }
    }
}