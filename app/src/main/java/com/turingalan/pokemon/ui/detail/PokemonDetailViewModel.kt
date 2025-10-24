package com.turingalan.pokemon.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.turingalan.pokemon.data.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import okhttp3.Route
import javax.inject.Inject

data class DetailUiSate(
    val name:String = "",
    val artwork:Int? = null,
)
@HiltViewModel
class PokemonDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val pokemonRepository: PokemonRepository

): ViewModel() {

    private val _uiState: MutableStateFlow<DetailUiSate> =
        MutableStateFlow(DetailUiSate())
    val viState: StateFlow<DetailUiSate>
        get() = _uiState.asStateFlow()
    init {
        val route = savedStateHandle.toRoute<Route>()
        val pokemonId = route.id
        val pokemon = pokemonRepository.readOne(pokemonId)

        pokemon?.let {

        }
    }

}