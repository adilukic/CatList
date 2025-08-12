package com.example.project12rma.quiz

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter


@Composable
fun QuizScreen(
    viewModel: QuizViewModel = viewModel(),
    onQuizFinished: (Float) -> Unit,
    onQuizCancelled: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    // Blokira fizicki back dugme
    BackHandler(enabled = state.quizStarted && !state.quizFinished) {
        viewModel.onEvent(QuizEvent.CancelQuiz)
    }

    if (state.quizCancelled) {
        CancelDialog(
            onConfirm = { viewModel.onEvent(QuizEvent.ConfirmCancel); onQuizCancelled() },
            onDismiss = { viewModel.onEvent(QuizEvent.DismissCancel) }
        )
    }

    when {
        !state.quizStarted -> {
            StartQuizScreen(onStart = { viewModel.onEvent(QuizEvent.StartQuiz) })
        }
        state.quizFinished -> {
            QuizResultScreen(
                score = state.score,
                maxScore = state.questions.size,
                timeLeft = state.timeLeftSeconds,
                onSubmitScore = { onQuizFinished(it) }
            )
        }
        else -> {
            val current = state.questions.getOrNull(state.currentQuestionIndex)
            if (current != null) {
                QuizQuestionScreen(
                    question = current,
                    selectedAnswer = state.answers.find { it.question == current }?.selectedAnswer,
                    onAnswerSelected = { viewModel.onEvent(QuizEvent.SelectAnswer(it)) },
                    onNext = { viewModel.onEvent(QuizEvent.NextQuestion) },
                    timeLeft = state.timeLeftSeconds
                )
            }
        }
    }
}

@Composable
fun StartQuizScreen(onStart: () -> Unit) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Button(onClick = onStart) {
            Text("Start Quiz")
        }
    }
}

@Composable
fun QuizQuestionScreen(
    question: QuizQuestion,
    selectedAnswer: String?,
    onAnswerSelected: (String) -> Unit,
    onNext: () -> Unit,
    timeLeft: Int
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color(0xFFEAF2F8)),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Time left: ${timeLeft}s",
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(16.dp)
        )
        Image(
            painter = rememberAsyncImagePainter(question.imageUrl),
            contentDescription = "Cat image",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Text(
            text = question.text,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 8.dp)
        )
        Column(Modifier.fillMaxWidth()) {
            question.options.forEach { option ->
                val isSelected = selectedAnswer == option
                ElevatedButton(
                    onClick = { if (selectedAnswer == null) onAnswerSelected(option) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    enabled = selectedAnswer == null
                ) {
                    Text(option)
                }
            }
        }

        if (selectedAnswer != null) {
            Button(
                onClick = onNext,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Next")
            }
        }
    }
}

@Composable
fun QuizResultScreen(
    score: Int,
    maxScore: Int,
    timeLeft: Int,
    onSubmitScore: (Float) -> Unit
) {
    val result = remember(score, timeLeft) {
        val rawScore = score * 2.5f * (1 + (timeLeft + 120) / 300f)
        rawScore.coerceAtMost(100f)
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Quiz is finished!", style = MaterialTheme.typography.headlineMedium)
        Text("Correct answers: $score / $maxScore")
        Text("Result: ${"%.2f".format(result)}")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { onSubmitScore(result) }) {
            Text("Share result")
        }
    }
}

@Composable
fun CancelDialog(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Stop")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Continue")
            }
        },
        title = { Text("Stop Quiz") },
        text = { Text("Are you sure?") }
    )
}
