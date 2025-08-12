package com.example.project12rma.mapper

import com.example.project12rma.db.BreedDto
import com.example.project12rma.db.BreedEntity
import com.example.project12rma.domain.Breed

fun BreedResponse.toDomain(): Breed{
    return Breed(
        id = id,
        name = name,
        altNames = altNames,
        description = description,
        temperament = temperament.split(",").map { it.trim() },
        lifeSpan = life_span,
        isRare = rare == 1,
        wikipediaUrl = wikipedia_url,
        adaptability = adaptability,
        affectionLevel = affection_level,
        childFriendly = child_friendly,
        dogFriendly = dog_friendly,
        energyLevel = energy_level,
        grooming = grooming,
        healthIssues = health_issues,
        intelligence = intelligence,
        sheddingLevel = shedding_level,
        socialNeeds = social_needs,
        strangerFriendly = stranger_friendly,
        vocalisation = vocalisation
    )
}

fun BreedDto.toDomain(): Breed = Breed(
    id, name, altNames, description,
    temperament = temperament.split(",").map { it.trim() },
    lifeSpan, isRare == 1, wikipediaUrl,
    adaptability, affectionLevel, childFriendly, dogFriendly,
    energyLevel, grooming, healthIssues, intelligence,
    sheddingLevel, socialNeeds, strangerFriendly, vocalisation
)

fun Breed.toEntity(): BreedEntity = BreedEntity(
    id, name, altNames, description,
    temperament = temperament.joinToString(", "),
    lifeSpan, isRare, wikipediaUrl,
    adaptability, affectionLevel, childFriendly, dogFriendly,
    energyLevel, grooming, healthIssues, intelligence,
    sheddingLevel, socialNeeds, strangerFriendly, vocalisation
)

fun BreedEntity.toDomain(): Breed = Breed(
    id, name, altNames, description,
    temperament = temperament.split(",").map { it.trim() },
    lifeSpan, isRare, wikipediaUrl,
    adaptability, affectionLevel, childFriendly, dogFriendly,
    energyLevel, grooming, healthIssues, intelligence,
    sheddingLevel, socialNeeds, strangerFriendly, vocalisation
)
