package com.jlopez.rickandmortyapp.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alocredit.rickmorty.ui.screen.list.CharacterListScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "list") {
        composable("list") { CharacterListScreen() }
    }
}