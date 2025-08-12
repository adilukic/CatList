package com.example.project12rma.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project12rma.details.BreedDetailsScreenContract.UiState
import com.example.project12rma.domain.BreedsRepo
import com.example.project12rma.list.BreedListScreenContract.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BreedDetailsViewModel @Inject constructor(
    private val breedsRepo: BreedsRepo,
    savedStateHandle: SavedStateHandle
) : ViewModel(){

    private val breedId: String = checkNotNull(savedStateHandle["breedId"])

    private val _state = MutableStateFlow(UiState(breedId = ""))
    val state = _state.asStateFlow()

    private fun setState(reducer: UiState.() -> UiState) = _state.update(reducer)

    init {
        loadBreed(breedId)
    }

    fun loadBreed(breedId: String) = viewModelScope.launch {
        setState { copy(breedId = breedId, loading = true) }

        val breed = breedsRepo.getAllBreeds().find { it.id == breedId }
        val imageUrl = breedsRepo.getBreedImageUrl(breedId)

        setState {
            copy(data = breed, imageUrl = imageUrl, loading = false)
        }
    }

}