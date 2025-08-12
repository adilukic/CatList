package com.example.project12rma.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.project12rma.details.BreedDetailsScreen
import com.example.project12rma.details.BreedDetailsViewModel
import com.example.project12rma.list.BreedListViewModel
import com.example.project12rma.list.BreedsListScreen
import com.example.project12rma.quiz.QuizScreen
import com.example.project12rma.quiz.QuizViewModel
import com.example.project12rma.user.UserDetailsScreen
import com.example.project12rma.user.UserProfileViewModel
import com.example.project12rma.user.UserRegistrationScreen


private fun NavController.navigateToSearch(){
    this.navigate(route = "search")
}
private fun NavController.navigateToDetails(breedId: String){
    this.navigate(route = "details/${breedId}")
}

@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun AppNavigation(){

    val navController = rememberNavController()
    val userViewModel = hiltViewModel<UserProfileViewModel>()

    if (userViewModel.state.value.userProfile == null && !userViewModel.state.value.isProfileCreated){
        NavHost(
            navController = navController,
            startDestination = "registration"
        ){
            registrationScreen("registration", navController)

            breedList(route = "breedList", navController = navController)

            breedDetails(
                route = "details/{breedId}",
                navController = navController
                )
            accountScreen("account", navController)
            quizScreen(route = "quiz", navController = navController)

        }
    }
    else{
        NavHost(
            navController = navController,
            startDestination = "breedList"
        ){

            breedList(route = "breedList", navController = navController)
            registrationScreen("registration", navController)
            breedDetails(
                route = "details/{breedId}",
                navController = navController
            )
            accountScreen("account", navController)
            quizScreen(route = "quiz", navController = navController)


        }
    }
}



private fun NavGraphBuilder.breedList(
    route: String,
    navController: NavController,
) = composable(route = route) {
    val viewModel = hiltViewModel<BreedListViewModel>()
    BreedsListScreen(
        viewModel = viewModel,
        onBreedListClick = { breedId ->
            navController.navigateToDetails(breedId = breedId)
        },
        onSearchClick = {
            navController.navigateToSearch()
        },
        onUserClick = {
            navController.navigate("account")
        },
        onQuizClick = {
            navController.navigate("quiz")
        }
    )
}
private fun NavGraphBuilder.breedDetails(
    route: String,
    navController: NavController
) = composable(route = route) {
    val viewModel = hiltViewModel<BreedDetailsViewModel>()

    BreedDetailsScreen(
        viewModel = viewModel
    )
}
private fun NavGraphBuilder.registrationScreen(
    route: String,
    navController: NavController
) = composable(route = route) {
    val viewModel = hiltViewModel<UserProfileViewModel>()
    UserRegistrationScreen(
        viewModel = viewModel,
        onProfileCreated = {
            navController.navigate("breedList") {
                popUpTo("registration") { inclusive = true }
            }
        }
    )
}
private fun NavGraphBuilder.accountScreen(
    route: String,
    navController: NavController
) = composable(route = route) {
    val viewModel = hiltViewModel<UserProfileViewModel>()

    UserDetailsScreen(
        viewModel = viewModel,
        onLogout = {
            navController.navigate("registration") {
                popUpTo("breedList") { inclusive = true }
            }
        }
    )
}
private fun NavGraphBuilder.quizScreen(
    route: String,
    navController: NavController
) = composable(route = route) {
    val viewModel = hiltViewModel<QuizViewModel>()
    QuizScreen(
        viewModel = viewModel,
        onQuizFinished = { score ->
            navController.navigate("account") {
                popUpTo("quiz") { inclusive = true }
            }
        },
        onQuizCancelled = {
            navController.popBackStack()
        }
    )
}