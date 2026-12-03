package com.example.smartexpensetracker.presentation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smartexpensetracker.presentation.add_expense.AddExpenseScreen
import com.example.smartexpensetracker.presentation.home.ExpenseViewModel
import com.example.smartexpensetracker.presentation.home.HomeScreen

@Composable
fun AppNavigation(
    viewModel: ExpenseViewModel = hiltViewModel()
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToAdd = { navController.navigate("add_expense") }
            )
        }
        composable("add_expense") {
            AddExpenseScreen(
                onSaveExpense = { title, amount, category ->
                    viewModel.addExpense(title, amount, category)
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
