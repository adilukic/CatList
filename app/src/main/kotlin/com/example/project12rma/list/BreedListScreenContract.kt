package com.example.project12rma.list

import com.example.project12rma.domain.Breed

interface BreedListScreenContract {

    data class UiState(
        val loading: Boolean = true,
        val data: List<Breed> = emptyList(),
        val error: Throwable? = null,
        val searchQuery: String = ""
    )

    sealed class UiEvent{
        data object RefreshData : UiEvent()
        data class SearchChanged(val query: String): UiEvent()
    }

    sealed class SideEffect{

    }
}