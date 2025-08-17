package com.example.notes

import HomeScreen
import NotesViewModelFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.notes.model.NotesRepository
import com.example.notes.navigation.NavGraph
import com.example.notes.navigation.Screens
import com.example.notes.ui.theme.NotesTheme
import com.example.notes.viewmodel.NotesViewModel
import kotlinx.coroutines.CoroutineScope


class MainActivity : ComponentActivity() {

    private val noteDao by lazy {
        NoteDatabase.getDatabase(application).notesDao()
    }

    private val repository by lazy {
        NotesRepository(noteDao)
    }

    private val factory by lazy {
        NotesViewModelFactory(repository)
    }

    private val notesViewModel: NotesViewModel by viewModels { factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NotesTheme {
                val navController = rememberNavController()
                NotesApp(navController,notesViewModel)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesApp(navController: NavHostController,viewModel: NotesViewModel) {
    val bottomNavItems = listOf(Screens.Home, Screens.Notes, Screens.Profile)
    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = { Text("Notes App") },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.primary
                    )
                )
                HorizontalDivider(
                    thickness = 1.dp,
                    color = Color.Black
                )
            }

        },
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route ?: Screens.Home.route

            NavigationBar {
                bottomNavItems.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route)
                        },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        },
        floatingActionButton = {
            NotesAppFab(navController)
        }
    ) { innerPadding ->
        NavGraph(navController = navController,viewModel,Modifier.padding(innerPadding))
    }
}


@Composable
fun NotesAppFab(navController: NavController){
    var isExpanded by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.End
    ) {
        AnimatedVisibility(
            visible = isExpanded,
            enter = fadeIn(animationSpec = tween(durationMillis = 300)),
            exit = fadeOut(animationSpec = tween(durationMillis = 300))
        ) {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FloatingActionButton(
                    onClick = {
                        navController.navigate(Screens.Home.route)
                        isExpanded = false
                    },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(Icons.Filled.Create, contentDescription = "notes_page")
                }
                FloatingActionButton(
                    onClick = {
                        navController.navigate(Screens.Notes.route)
                        isExpanded = false
                    },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = "profile_page")
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        FloatingActionButton(
            onClick = {isExpanded = !isExpanded}
        ) {
            Icon(
                imageVector = if (isExpanded) Icons.Default.Close else Icons.Filled.Add,
                contentDescription = null
            )
        }
    }
}

