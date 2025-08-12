package com.example.project12rma.details

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.project12rma.details.BreedDetailsViewModel
import com.example.project12rma.domain.Breed
import androidx.core.net.toUri

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BreedDetailsScreen(
    viewModel: BreedDetailsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    if (state.loading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val breed = state.data ?: return
    val context = LocalContext.current
    val imageUrl = state.imageUrl

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(breed.name) },
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFEAF2F8))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )

            Spacer(Modifier.height(8.dp))

            Text(breed.description, fontSize = 16.sp)

            Spacer(Modifier.height(8.dp))

            Text("Life Span: ${breed.lifeSpan}")

            Spacer(Modifier.height(8.dp))
            Text("Temperament: ${breed.temperament.joinToString(", ")}")

            Spacer(Modifier.height(16.dp))
            Text("Traits:", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            BreedTrait("Adaptability", breed.adaptability)
            BreedTrait("Affection Level", breed.affectionLevel)
            BreedTrait("Child Friendly", breed.childFriendly)
            BreedTrait("Dog Friendly", breed.dogFriendly)
            BreedTrait("Energy Level", breed.energyLevel)
            BreedTrait("Grooming", breed.grooming)
            BreedTrait("Intelligence", breed.intelligence)
            BreedTrait("Vocalisation", breed.vocalisation)

            if (breed.isRare) {
                Spacer(Modifier.height(8.dp))
                Text("Rare Breed", color = Color.Magenta, fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(16.dp))

            Button(onClick = {
                breed.wikipediaUrl?.let {
                    val intent = Intent(Intent.ACTION_VIEW, it.toUri())
                    context.startActivity(intent)
                }
            }) {
                Text("Open Wikipedia Page")
            }
        }
    }
}

@Composable
fun BreedTrait(name: String, value: Int) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(name)
        LinearProgressIndicator(
            progress = value / 5f,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
