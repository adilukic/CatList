package com.example.project12rma.list

import android.util.Log
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project12rma.domain.BreedsRepo
import com.example.project12rma.list.BreedListScreenContract.UiEvent
import com.example.project12rma.list.BreedListScreenContract.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.getAndUpdate
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.seconds

@HiltViewModel
class BreedListViewModel @Inject constructor(
    private val breedsRepo: BreedsRepo
) : ViewModel() {
    private val _state = MutableStateFlow(UiState())
    val state = _state.asStateFlow()
    private fun setState(reducer: UiState.() -> UiState) = _state.getAndUpdate(reducer)

    private val events = MutableSharedFlow<UiEvent>()
    fun setEvent(event: UiEvent) = viewModelScope.launch { events.emit(event) }

    init {
        observeEvents()
        loadBreeds()
        refreshData()
    }
    private fun observeEvents() {
        viewModelScope.launch {
            events.collect { event ->
                when (event) {
                    UiEvent.RefreshData -> refreshData()
                    is UiEvent.SearchChanged -> {
                        setState { copy(searchQuery = event.query) }
                    }
                }
            }
        }
    }

    private fun loadBreeds() = viewModelScope.launch {
        breedsRepo.observeAllBreeds().collect(){ breedList ->
            setState { copy(data = breedList, loading = false) }
        }
    }

    private fun refreshData() = viewModelScope.launch {
        setState { copy(loading = true) }
        try {
            breedsRepo.refreshBreedsFromApi()
        }catch (e: Exception){
            Log.e("BreedListViewModel", "Error refreshing data", e)
        }finally {
            setState { copy(loading = false) }
        }
        delay(5.seconds)
    }
}