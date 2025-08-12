package com.example.project12rma.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project12rma.domain.BreedsRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
//
@HiltViewModel
class QuizViewModel @Inject constructor(
    private val quizGenerator: QuizGenerator
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState

    private var timerJob: Job? = null

    fun onEvent(event: QuizEvent) {
        when (event) {
            is QuizEvent.StartQuiz -> startQuiz()
            is QuizEvent.SelectAnswer -> selectAnswer(event.answer)
            is QuizEvent.NextQuestion -> nextQuestion()
            is QuizEvent.CancelQuiz -> _uiState.update { it.copy(quizCancelled = true) }
            is QuizEvent.ConfirmCancel -> cancelConfirmed()
            is QuizEvent.DismissCancel -> _uiState.update { it.copy(quizCancelled = false) }
            is QuizEvent.TimeTick -> decrementTime()
            is QuizEvent.FinishQuiz -> finishQuiz()
        }
    }

    private fun startQuiz() {
        viewModelScope.launch {
            val questions = quizGenerator.generateQuizQuestions()
            _uiState.update {
                it.copy(
                    quizStarted = true,
                    quizFinished = false,
                    questions = questions,
                    answers = emptyList(),
                    currentQuestionIndex = 0,
                    score = 0,
                    timeLeftSeconds = 300
                )
            }
            startTimer()
        }
    }

    private fun selectAnswer(answer: String) {
        val state = _uiState.value
        if (state.quizFinished || !state.quizStarted) return

        val currentQuestion = state.questions[state.currentQuestionIndex]
        val isCorrect = currentQuestion.correctAnswer == answer
        val newScore = if (isCorrect) state.score + 1 else state.score

        val newAnswer = QuizAnswer(
            question = currentQuestion,
            selectedAnswer = answer,
            isCorrect = isCorrect
        )

        _uiState.update {
            it.copy(
                answers = it.answers + newAnswer,
                score = newScore
            )
        }
    }

    private fun nextQuestion() {
        val state = _uiState.value
        if (state.currentQuestionIndex < state.questions.lastIndex) {
            _uiState.update {
                it.copy(currentQuestionIndex = it.currentQuestionIndex + 1)
            }
        } else {
            finishQuiz()
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_uiState.value.timeLeftSeconds > 0 && !_uiState.value.quizFinished) {
                delay(1000)
                onEvent(QuizEvent.TimeTick)
            }
            if (!_uiState.value.quizFinished) {
                finishQuiz()
            }
        }
    }

    private fun decrementTime() {
        _uiState.update {
            it.copy(timeLeftSeconds = it.timeLeftSeconds - 1)
        }
    }

    private fun finishQuiz() {
        timerJob?.cancel()
        _uiState.update {
            it.copy(quizFinished = true, quizCancelled = false)
        }
    }

    private fun cancelConfirmed() {
        timerJob?.cancel()
        _uiState.update {
            QuizUiState(quizCancelled = false)
        }
    }
}
