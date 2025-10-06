package com.alocredit.rickmorty.ui.screen.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.jlopez.rickandmortyapp.domain.usecase.SortCharactersUseCase
import com.jlopez.rickandmortyapp.ui.screen.CreateEditCharacterSheet
import com.jlopez.rickandmortyapp.ui.viewmodel.CharacterListViewModel

import com.jlopez.rickandmortyapp.domain.model.Character
@Composable
fun CharacterListScreen(
    vm: CharacterListViewModel = hiltViewModel()
) {
    val list by vm.characters.observeAsState(emptyList())
    var showSheet by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var orderMenuOpen by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { vm.syncNextPage() } // cargar primera página

    Scaffold(
        topBar = {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text("Rick & Morty", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = {
                            searchQuery = it
                            vm.onQueryChange(it)
                        },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Buscar por nombre / especie / género") }
                    )
                    Spacer(Modifier.width(8.dp))
                    Box {
                        OutlinedButton(onClick = { orderMenuOpen = true }) {
                            Text("Ordenar")
                        }
                        DropdownMenu(
                            expanded = orderMenuOpen,
                            onDismissRequest = { orderMenuOpen = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Fecha (recientes)") },
                                onClick = {
                                    vm.onSortChange(SortCharactersUseCase.Mode.BY_DATE_DESC)
                                    orderMenuOpen = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Nombre (A–Z)") },
                                onClick = {
                                    vm.onSortChange(SortCharactersUseCase.Mode.BY_NAME_ASC)
                                    orderMenuOpen = false
                                }
                            )
                        }
                    }
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showSheet = true }) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar")
            }
        }
    ) { padding ->
        LazyColumn(
            Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(list, key = { it.id }) { ch ->
                CharacterRow(
                    ch = ch,
                    onEdit = { vm.editName(ch.id, it) },
                    onDelete = { vm.delete(ch.id) }
                )
            }
            item {
                Spacer(Modifier.height(80.dp))
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    OutlinedButton(onClick = { vm.syncNextPage() }) {
                        Text("Cargar más")
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }

        if (showSheet) {
            CreateEditCharacterSheet(
                onDismiss = { showSheet = false },
                onSave = { name, species, gender, image, tags ->
                    vm.createLocal(name, species, gender, image, tags)
                    showSheet = false
                }
            )
        }
    }
}

@Composable
private fun CharacterRow(
    ch: Character,
    onEdit: (String) -> Unit,
    onDelete: () -> Unit
) {
    Card(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = ch.image,
                contentDescription = ch.name,
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                var editing by remember { mutableStateOf(false) }
                var value by remember { mutableStateOf(ch.name) }

                if (!editing) {
                    Text(ch.name, style = MaterialTheme.typography.titleMedium)
                } else {
                    OutlinedTextField(
                        value = value,
                        onValueChange = { value = it },
                        singleLine = true
                    )
                }

                Text(
                    "${ch.species} • ${ch.gender}",
                    style = MaterialTheme.typography.bodyMedium
                )

                val tagLine = ch.tags.takeIf { it.isNotEmpty() }?.joinToString("  •  ")
                if (tagLine != null) {
                    Text(tagLine, style = MaterialTheme.typography.labelMedium)
                }

                Spacer(Modifier.height(6.dp))
                Row {
                    if (!editing) {
                        IconButton(onClick = { editing = true }) {
                            Icon(Icons.Filled.Edit, contentDescription = "Editar nombre")
                        }
                    } else {
                        TextButton(onClick = { onEdit(value); editing = false }) {
                            Text("Guardar")
                        }
                        TextButton(onClick = { editing = false }) {
                            Text("Cancelar")
                        }
                    }
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Filled.Delete, contentDescription = "Eliminar")
                    }
                }
            }
        }
    }
}
