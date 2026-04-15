package com.dma.studentapplication

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.dma.studentapplication.data.DataSource
import com.dma.studentapplication.data.history.QuizDatabase
import com.dma.studentapplication.ui.HomeScreen
import com.dma.studentapplication.ui.QuizRoute
import com.dma.studentapplication.ui.QuizViewModel
import com.dma.studentapplication.ui.SummaryScreen
import com.dma.studentapplication.ui.history.HistoryDetailScreen
import com.dma.studentapplication.ui.history.HistoryScreen
import com.dma.studentapplication.ui.history.HistoryViewModel

enum class StudentAppScreen(@StringRes val title: Int) {
    Home(title = R.string.app_name),
    Question(title = R.string.question),
    Summary(title = R.string.summary),
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentApplicationBar(
    currentScreen: StudentAppScreen,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Text(text = stringResource(currentScreen.title))
        },
        modifier = modifier
    )
}

@Composable
fun StudentApplication() {

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route

    val currentScreen = when {
        currentRoute == StudentAppScreen.Home.name -> StudentAppScreen.Home
        currentRoute?.startsWith(StudentAppScreen.Question.name) == true -> StudentAppScreen.Question
        currentRoute == StudentAppScreen.Summary.name -> StudentAppScreen.Summary
        currentRoute == "history" -> StudentAppScreen.Home
        currentRoute?.startsWith("historyDetail") == true -> StudentAppScreen.Home
        else -> StudentAppScreen.Home
    }

    val context = androidx.compose.ui.platform.LocalContext.current
    val database = QuizDatabase.getInstance(context)
    val historyDao = database.historyDao()

    val quizViewModel: QuizViewModel = viewModel(
        factory = QuizViewModelFactory(historyDao)
    )

    val historyViewModel: HistoryViewModel = viewModel(
        factory = HistoryViewModelFactory(historyDao)
    )

    Scaffold { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = StudentAppScreen.Home.name,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(StudentAppScreen.Home.name) {
                HomeScreen(
                    topics = DataSource.topics,
                    onTopicsSelected = { topic ->
                        navController.navigate("${StudentAppScreen.Question.name}/$topic")
                    },
                    onHistoryClicked = {
                        navController.navigate("history")
                    }
                )
            }

            composable("${StudentAppScreen.Question.name}/{topic}") { backStack ->
                val topic = backStack.arguments?.getString("topic")!!
                QuizRoute(
                    selectedTopic = topic,
                    navController = navController,
                    viewModel = quizViewModel
                )
            }

            composable(StudentAppScreen.Summary.name) {
                val uiState by quizViewModel.uiState.collectAsState()

                SummaryScreen(
                    score = uiState.score,
                    questions = uiState.questions,
                    userAnswers = uiState.userAnswers,
                    onRestart = {
                        quizViewModel.resetQuiz()
                        navController.popBackStack(
                            StudentAppScreen.Home.name,
                            inclusive = false
                        )
                    }
                )
            }

            composable("history") {
                HistoryScreen(
                    viewModel = historyViewModel,
                    onHistorySelected = { historyId ->
                        navController.navigate("historyDetail/$historyId")
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable("historyDetail/{historyId}") { backStack ->
                val id = backStack.arguments?.getString("historyId")?.toLong() ?: 0L
                HistoryDetailScreen(
                    viewModel = historyViewModel,
                    historyId = id,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
