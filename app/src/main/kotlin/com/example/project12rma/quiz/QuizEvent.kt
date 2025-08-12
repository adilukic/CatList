package com.example.project12rma.quiz

sealed class QuizEvent {
    object StartQuiz : QuizEvent()
    data class SelectAnswer(val answer: String) : QuizEvent()
    object NextQuestion : QuizEvent()
    object CancelQuiz : QuizEvent()
    object ConfirmCancel : QuizEvent()
    object DismissCancel : QuizEvent()
    object TimeTick : QuizEvent()
    object FinishQuiz : QuizEvent()

}