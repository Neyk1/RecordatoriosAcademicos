package com.example.academicreminderapp.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.academicreminderapp.data.repository.MainRepository
import com.example.academicreminderapp.ui.theme.screens.agregarRecordatorio.AddTaskScreen
import com.example.academicreminderapp.ui.theme.screens.calendario.CalendarScreen
import com.example.academicreminderapp.ui.theme.screens.detail.DetailScreen
import com.example.academicreminderapp.ui.theme.screens.home.HomeScreen
import com.example.academicreminderapp.ui.theme.screens.settings.SettingsScreen
import com.example.academicreminderapp.ui.theme.screens.splash.SplashScreen
import com.example.academicreminderapp.ui.theme.viewmodel.ViewModelFactory
import com.example.academicreminderapp.util.TaskScheduler

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Agregar : Screen("agregar")
    object Detail : Screen("detail/{taskId}") {
        fun createRoute(taskId: Int) = "detail/$taskId"
    }
    object Calendar : Screen("calendar")
    object Settings : Screen("settings")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    repository: MainRepository,
    scheduler: TaskScheduler
) {
    val factory = ViewModelFactory(repository, scheduler)

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(onNext = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }

        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel(factory = factory),
                onNavigateToAgregar = {
                    navController.navigate(Screen.Agregar.route)
                },
                onNavigateToDetail = { taskId ->
                    navController.navigate(Screen.Detail.createRoute(taskId))
                },
                onNavigateToCalendar = {
                    navController.navigate(Screen.Calendar.route)
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(Screen.Agregar.route) {
            AddTaskScreen(
                viewModel = viewModel(factory = factory),
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId") ?: 0
            DetailScreen(
                taskId = taskId,
                viewModel = viewModel(factory = factory),
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Calendar.route) {
            CalendarScreen(
                viewModel = viewModel(factory = factory),
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                viewModel = viewModel(factory = factory),
                onBack = {
                    navController.popBackStack()
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onNavigateToCalendar = {
                    navController.navigate(Screen.Calendar.route)
                }
            )
        }
    }
}