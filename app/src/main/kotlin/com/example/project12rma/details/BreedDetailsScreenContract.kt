package com.example.project12rma.details

import com.example.project12rma.domain.Breed

interface BreedDetailsScreenContract {
    data class UiState(
        val breedId: String,
        val loading: Boolean = true,
        val data: Breed? = null,
        val imageUrl: String? = null
    )

}