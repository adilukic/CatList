//package com.example.project12rma.domain
//
//import kotlinx.coroutines.delay
//import javax.inject.Inject
//import kotlin.time.Duration.Companion.seconds
//
//class BreedRepoMock @Inject constructor(
//
//): BreedsRepo {
//    override suspend fun getAllBreeds(): List<Breed> {
//        delay(5.seconds)
//        return listOf(
////            Breed(id = "1", "jedan", "jedan","jedan",listOf("jedan") ) ,
////            Breed(id = "2", "dva", "dva","dva",listOf("dva") ),
////            Breed(id = "3", "tri", "tri","tri",listOf("tri") )
//        )
//    }
//
//    override suspend fun getBreed(breedId: String): Breed {
//        TODO("Not yet implemented")
//    }
//
//    override suspend fun getBreedImageUrl(id: String): String? {
//        TODO("Not yet implemented")
//    }
//
//
//}