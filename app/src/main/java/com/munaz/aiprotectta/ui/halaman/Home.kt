package com.munaz.aiprotectta.ui.halaman

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.munaz.aiprotectta.R
import com.munaz.aiprotectta.navigasi.Nav
import com.munaz.aiprotectta.ui.theme.Typography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(navController: NavController) {
    Scaffold (
        topBar = {
        TopAppBar(title = {
            Text(text  = stringResource(R.string.app_name)) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primary,  // Background color
                titleContentColor = MaterialTheme.colorScheme.secondary // Text color
            ))
        }
    ){paddingValues ->
        Column(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            button("Mulai", Nav.About.route, navController)
            button("About", Nav.About.route, navController)
        }
    }
}

@Composable
fun button(Text: String = "About", route: String, navController: NavController) {
    Button(
        onClick = {
            navController.navigate(route)
        },
        modifier = Modifier
            .padding(16.dp)
            .width(200.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(), // Make the Row fill the button width
            horizontalArrangement = Arrangement.SpaceBetween, // Space between text and icon
            verticalAlignment = Alignment.CenterVertically // Center text and icon vertically
        ) {
            Text(text = Text) // Text at the start
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward, // Arrow icon at the end
                contentDescription = "Arrow",
                tint = MaterialTheme.colorScheme.onPrimary // Icon color matching theme
            )
        }
    }
}


