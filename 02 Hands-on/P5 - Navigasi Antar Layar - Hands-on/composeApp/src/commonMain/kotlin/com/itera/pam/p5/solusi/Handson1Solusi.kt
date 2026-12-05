package com.itera.pam.p5.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Hands-on 1: NavHost & NavController Dasar
// Dua layar ("home" dan "detail") yang dihubungkan dengan NavHost + NavController.
// Dari Home tombol membuka Detail, dari Detail tombol kembali lewat back stack.

@Composable
fun Handson1ScreenSolusi() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("detail") { DetailScreen(navController) }
    }
}

@Composable
private fun HomeScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Home Screen")
        Button(onClick = { navController.navigate("detail") }) {
            Text("Buka Detail")
        }
    }
}

@Composable
private fun DetailScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Screen")
        Button(onClick = { navController.popBackStack() }) {
            Text("< Kembali")
        }
    }
}
