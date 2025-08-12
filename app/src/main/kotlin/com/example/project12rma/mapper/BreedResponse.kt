package com.example.project12rma.mapper

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BreedResponse(
    val id: String,
    val name: String,
    @SerialName("alt_names") val altNames: String? = null,
    val description: String,
    val temperament: String,
    val life_span: String,
    val rare: Int,
    val wikipedia_url: String? = null,

    val adaptability: Int,
    val affection_level: Int,
    val child_friendly: Int,
    val dog_friendly: Int,
    val energy_level: Int,
    val grooming: Int,
    val health_issues: Int,
    val intelligence: Int,
    val shedding_level: Int,
    val social_needs: Int,
    val stranger_friendly: Int,
    val vocalisation: Int
)
