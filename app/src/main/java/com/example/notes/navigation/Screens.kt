package com.example.notes.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screens(val route: String, val icon: ImageVector, val label: String) {
    object Home : Screens("home", Icons.Filled.Home, "Home")
    object Notes : Screens("notes", Icons.Filled.CheckCircle, "Notes")
    object Profile : Screens("profile", Icons.Filled.Person, "Profile")
}