package com.example.project12rma.quiz

import com.example.project12rma.domain.Breed
import com.example.project12rma.domain.BreedsRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class QuizGenerator @Inject constructor(
    private val breedsRepo: BreedsRepo
){
    suspend fun generateQuizQuestions(): List<QuizQuestion> = withContext(Dispatchers.Default){

        val breeds = breedsRepo.getAllBreeds().shuffled().take(20)
        val questions = mutableListOf<QuizQuestion>()

        val usedImages = mutableSetOf<String>()
        for (breed in breeds){
            val imageUrl = breedsRepo.getBreedImageUrl(breed.id)
            if(imageUrl == null || usedImages.contains(imageUrl)) continue
            usedImages.add(imageUrl)

            val questionType = if ((0..1).random() == 0) QuestionType.GUESS_BREED else QuestionType.REMOVE_BREED

            when(questionType){
                QuestionType.GUESS_BREED -> {
                    val incorrectAns = breeds.filter { it.id != breed.id }.shuffled().take(3)
                    val options = (incorrectAns.map { it.name } + breed.name).shuffled()

                    questions.add(
                        QuizQuestion(
                            imageUrl = imageUrl,
                            correctAnswer = breed.name,
                            options = options,
                            breed = breed,
                            type = QuestionType.GUESS_BREED,
                            text = "Guess breed"
                        )
                    )
                }
                QuestionType.REMOVE_BREED -> {
                    val realTemps = breed.temperament.shuffled().take(3)
                    val allTemps = breeds.flatMap { it.temperament }.distinct().filterNot { it in breed.temperament }
                    if (realTemps.size < 3 || allTemps.isEmpty()) continue

                    val fakeTemp = allTemps.random()
                    val options = (realTemps + fakeTemp).shuffled()

                    questions.add(
                        QuizQuestion(
                            imageUrl = imageUrl,
                            correctAnswer = fakeTemp,
                            options = options,
                            breed = breed,
                            type = QuestionType.REMOVE_BREED,
                            text = "Remove breed"
                        )
                    )
                }
            }

            if (questions.size == 20) break
        }

        return@withContext questions
    }
}