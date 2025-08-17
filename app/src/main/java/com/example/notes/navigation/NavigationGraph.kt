package com.example.notes.navigation

import HomeScreen
import ProfileScreen
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import com.example.notes.ui.screens.NotesScreen
import com.example.notes.viewmodel.NotesViewModel


@Composable
fun NavGraph(navController: NavHostController,viewModel: NotesViewModel,modifier:Modifier = Modifier) {
    NavHost(
    modifier = modifier,
        navController = navController,
        startDestination = Screens.Home.route
    ) {
        composable(Screens.Home.route) { HomeScreen(viewModel) }
        composable(Screens.Notes.route) { NotesScreen(viewModel) }
        composable(Screens.Profile.route) { ProfileScreen() }
    }
}
