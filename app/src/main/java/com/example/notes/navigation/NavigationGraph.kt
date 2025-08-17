package com.example.notes.navigation

import HomeScreen
import NotesScreen
import ProfileScreen
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController


@Composable
fun NavGraph(navController: NavHostController,modifier:Modifier = Modifier) {
    NavHost(
    modifier = modifier,
        navController = navController,
        startDestination = Screens.Notes.route
    ) {
        composable(Screens.Home.route) { HomeScreen() }
        composable(Screens.Notes.route) { NotesScreen() }
        composable(Screens.Profile.route) { ProfileScreen() }
    }
}
