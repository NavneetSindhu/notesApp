package com.example.notes.ui.screens

import com.example.notes.utils.EmptyNotesAnimation
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notes.viewmodel.NotesViewModel

@Composable
fun NotesScreen(viewModel: NotesViewModel) {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        if (viewModel.notes.isEmpty()) {
            EmptyNotesAnimation()
        } else {
            LazyColumn(
                contentPadding = PaddingValues(8.dp)
            ) {
                items(viewModel.notes) { note ->
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp, horizontal = 8.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                        ) {
                            Text(
                                text = note.note,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier
                                    .padding(12.dp)
                            )
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,

            Spacer(modifier = Modifier.height(16.dp))

                                ) {

            Button(
                onClick = { note = "" },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Save")
            }
            Switch(
                checked = switched,
                onCheckedChange = { switched = it }
            )
            Demo()
                                Button(
                                    onClick = {},

                                    ) {
                                    Icon(
                                        Icons.Default.Create,
                                        contentDescription = null,
                                        Modifier
                                            .size(18.dp)
                                    )

                                }
                                Button(
                                    onClick = { viewModel.deleteNote(note) }
                                ) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = null,
                                        Modifier
                                            .size(18.dp)
                                    )

        }
    }
}
                                }


                            }
                        }
                    }
                }
            }
        }
    }
}