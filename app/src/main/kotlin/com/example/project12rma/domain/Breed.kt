package com.example.project12rma.domain

data class Breed(
    val id: String,
    val name: String,
    val altNames: String?,
    val description: String,
    val temperament: List<String>,
    val lifeSpan: String,
    val isRare: Boolean,
    val wikipediaUrl: String?,

    val adaptability: Int,
    val affectionLevel: Int,
    val childFriendly: Int,
    val dogFriendly: Int,
    val energyLevel: Int,
    val grooming: Int,
    val healthIssues: Int,
    val intelligence: Int,
    val sheddingLevel: Int,
    val socialNeeds: Int,
    val strangerFriendly: Int,
    val vocalisation: Int
) {
    companion object{
        const val INVALID_ID = -1
    }
}