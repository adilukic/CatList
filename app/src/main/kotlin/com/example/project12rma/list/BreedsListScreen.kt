package com.example.project12rma.list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person3
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.project12rma.domain.Breed
import com.example.project12rma.topBar.BreedsListTopBar
import com.example.project12rma.topBar.LoadingIndicator
import com.example.project12rma.topBar.NoDataContent
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.project12rma.quiz.QuizEvent
import com.example.project12rma.topBar.BottomBar


@Composable
fun BreedsListScreen(
    viewModel: BreedListViewModel,
    onSearchClick: ()-> Unit,
    onBreedListClick: (id: String)-> Unit,
    onUserClick: () -> Unit,
    onQuizClick: () -> Unit
) {
    val uiState = viewModel.state.collectAsState()

    BreedsListScreen(
        state = uiState.value,
        eventPublisher = { viewModel.setEvent(it) },
        onSearchClick = { onSearchClick },
        onBreedListClick = onBreedListClick,
        onUserClick = onUserClick ,
        onStartQuizClick = onQuizClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BreedsListScreen(
    state: BreedListScreenContract.UiState,
    eventPublisher: (BreedListScreenContract.UiEvent) -> Unit,
    onSearchClick: () -> Unit,
    onBreedListClick: (id: String) -> Unit,
    onUserClick: () -> Unit,
    onStartQuizClick: () -> Unit
) {
            var isSearching by remember { mutableStateOf(false) }
            var query by remember { mutableStateOf("") }
    Scaffold(
        bottomBar = {
            BottomBar(
                onUserClick = onUserClick,
                onQuizClick = onStartQuizClick
            )
        },
        topBar = {
            BreedsListTopBar(
                text = "Breeds List",
                actionIcon = Icons.Default.Search,
                actionOnClick = {
                    if(isSearching) isSearching= false
                    else isSearching = true
                },
                isSearching = isSearching,
                searchQuery = query,
                onSearchQueryChange = { query = it }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFEAF2F8))
                .padding(padding)
        ) {
        if (state.loading) {
            LoadingIndicator()
        } else if (state.error != null) {
            NoDataContent(
                text = "Error = ${state.error.message}"
            )
        } else if (state.data.isEmpty()) {
            NoDataContent(
                text = "There is no breed"
            )
        } else {
            val filteredData = state.data.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.altNames?.contains(query, ignoreCase = true) == true
            }

            BreedListColumn(
                modifier = Modifier
                    .verticalScroll(state = rememberScrollState())
                    .padding(padding),
                data = filteredData,
                onBreedListClick = onBreedListClick
            )
        }
    }
    }
}

@Composable
private fun BreedListColumn(
    modifier: Modifier,
    data: List<Breed>,
    onBreedListClick: (String) -> Unit,
){
    Column(
        modifier = modifier
    ){
        data.forEach { model ->
            BreedListItem(
            data = model,
            onBreedClick = { onBreedListClick(model.id) }
            )
        }
    }
}

@Composable
private fun BreedListItem(
    data: Breed,
    onBreedClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = onBreedClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = data.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            if (!data.altNames.isNullOrBlank()) {
                Text(
                    text = "Also known as: ${data.altNames}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Text(
                text = data.description.take(250) + if (data.description.length > 250) "..." else "",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )

            val temperamentList = data.temperament.take(5).joinToString(", ")
            Text(
                text = "Temperament: $temperamentList",
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}





