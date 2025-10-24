package com.turingalan.pokemon.ui.list

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun PokemonListScreen(
    modifier: Modifier = Modifier,
    viewModel: PokemonListViewModel = hiltViewModel(),
){

    val uiState = viewModel.uiState.collectAsState()

    LazyColumn {
        items(
            items = uiState.list,
            key = {
                item ->
                    item.id
            }
        )
        {
            PokemonListItemCard(
                name = it.name,
                spriteId = it.spriteId
            )
        }
    }

    Text(modifier = modifier,
        text = "Lista de Pokemon")
}

@Composable
