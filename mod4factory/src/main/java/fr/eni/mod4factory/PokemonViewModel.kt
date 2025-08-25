package fr.eni.mod4factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class PokemonViewModel(
    private val pokemonRepository: PokemonRepository
) : ViewModel() {
    private val _pokemons = MutableStateFlow<List<String>>(emptyList<String>())
    val pokemons = _pokemons.asStateFlow()

    init {
        _pokemons.value = pokemonRepository.findAll()
    }

    companion object {
        val Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override  fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ) : T {
                val application = checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])

                return PokemonViewModel (
                    PokemonRepository()
                ) as T
            }
        }
    }
}