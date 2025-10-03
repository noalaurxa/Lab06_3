package com.example.lab06_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.lab06_3.screens.*
import com.example.lab06_3.ui.theme.Lab06_3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab06_3Theme {
                MyApp()
            }
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()

    Scaffold(
        topBar = { CustomTopBar(navController) },
        bottomBar = { CustomBottomBar(navController) },
        floatingActionButton = { CustomFAB() }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "build",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("build") { BuildScreen() }
            composable("menu") { MenuScreen() }
            composable("favorite") { FavoriteScreen() }
            composable("delete") { DeleteScreen() }
            composable("profile") { ProfileScreen() }
        }
    }
}

@Composable
fun CustomFAB() {
    FloatingActionButton(
        onClick = { /* Acción al presionar el FAB */ }
    ) {
        Text(
            fontSize = 24.sp,
            text = "+"
        )
    }
}

@Composable
fun CustomBottomBar(navController: NavHostController) {
    BottomAppBar {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            BottomBarItem(Icons.Filled.Build, "Build", "build", navController)
            BottomBarItem(Icons.Filled.Menu, "Menu", "menu", navController)
            BottomBarItem(Icons.Filled.Favorite, "Favorite", "favorite", navController)
            BottomBarItem(Icons.Filled.Delete, "Delete", "delete", navController)
        }
    }
}

@Composable
fun BottomBarItem(icon: ImageVector, description: String, route: String, navController: NavHostController) {
    IconButton(onClick = {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id)
            launchSingleTop = true
        }
    }) {
        Icon(icon, contentDescription = description)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(navController: NavController) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = { /* Acción del menú */ }) {
                Icon(Icons.Filled.Menu, contentDescription = "Menú")
            }
        },
        title = { Text(text = "TopBar") },
        actions = {
            IconButton(onClick = { /* Acción de búsqueda */ }) {
                Icon(Icons.Filled.Search, contentDescription = "Buscar")
            }
            IconButton(onClick = { navController.navigate("profile") }) {
                Icon(Icons.Filled.AccountCircle, contentDescription = "Perfil")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab06_3Theme {
        MyApp()
    }
}
