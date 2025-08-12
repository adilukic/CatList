package com.example.project12rma.quiz

import com.example.project12rma.domain.Breed

data class QuizQuestion(
    val imageUrl: String,
    val correctAnswer: String,
    val options: List<String>,
    val breed: Breed,
    val type: QuestionType,
    val text: String
)
