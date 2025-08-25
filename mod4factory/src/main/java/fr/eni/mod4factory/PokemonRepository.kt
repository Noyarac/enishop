package fr.eni.mod4factory

class PokemonRepository {
    private val _pokemons = listOf<String>("Bulbizarre", "Dracofeu", "Carapuce")

    fun findAll() : List<String> {
        return _pokemons
    }
}