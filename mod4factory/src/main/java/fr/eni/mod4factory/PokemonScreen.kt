package fr.eni.mod4factory

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PokemonScreen(
    modifier : Modifier = Modifier,
    pokemonViewModel: PokemonViewModel = viewModel(factory = PokemonViewModel.Factory)
) {
    val pokemons by pokemonViewModel.pokemons.collectAsState()

    LazyColumn(modifier = modifier) {
        items(pokemons) {
            Text(it)
        }
    }
}