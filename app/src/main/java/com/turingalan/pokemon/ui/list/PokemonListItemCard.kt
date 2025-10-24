package com.turingalan.pokemon.ui.list

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage


@Composable
fun PokemonListItemCard(
    name: String,
    spriteId: Int
){
    Card (
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row (
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)

        ) {
            AsyncImage(
                model = TODO(),
                contentDescription = TODO(),
                imageLoader = TODO(),
                modifier = TODO(),
                placeholder = TODO(),
                error = TODO(),
                fallback = TODO(),
                onLoading = TODO(),
                onSuccess = TODO(),
                onError = TODO(),
                alignment = TODO(),
                contentScale = TODO(),
                alpha = TODO(),
                colorFilter = TODO(),
                filterQuality = TODO(),
                clipToBounds = TODO()
            )
            Text(
                text = name,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}