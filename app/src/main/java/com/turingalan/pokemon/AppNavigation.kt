package com.turingalan.pokemon

object Routes {
    const val POKEMON_LIST = "pokemons"
    const val POKEMON_DETAIL = "pokemonDetail/{pokemonNombre}"

    fun createPokemonDetailRoute(pokemonNombre: String) = "pokemonDetail/$pokemonNombre"
}
