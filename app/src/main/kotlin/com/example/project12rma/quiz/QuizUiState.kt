package com.example.project12rma.quiz

data class QuizAnswer(
    val question: QuizQuestion,
    val selectedAnswer: String,
    val isCorrect: Boolean
)

data class QuizUiState(
    val quizStarted: Boolean = false,
    val quizFinished: Boolean = false,
    val quizCancelled: Boolean = false,
    val questions: List<QuizQuestion> = emptyList(),
    val answers: List<QuizAnswer> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val timeLeftSeconds: Int = 300
)