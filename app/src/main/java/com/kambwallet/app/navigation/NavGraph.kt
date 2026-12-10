package com.kambwallet.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kambwallet.app.ui.accountdetail.AccountDetailScreen
import com.kambwallet.app.ui.dashboard.DashboardScreen
import com.kambwallet.app.ui.deposit.NewDepositScreen
import com.kambwallet.app.ui.expense.AddExpenseScreen
import com.kambwallet.app.ui.history.HistoryScreen
import com.kambwallet.app.ui.settings.SettingsScreen
import com.kambwallet.app.viewmodel.WalletViewModel

@Composable
fun KambWalletNavGraph(viewModel: WalletViewModel) {
    val navController: NavHostController = rememberNavController()

    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            DashboardScreen(
                viewModel = viewModel,
                onAccountClick = { id -> navController.navigate("account/$id") },
                onNewDeposit = { navController.navigate("new_deposit") },
                onHistory = { navController.navigate("history") },
                onSettings = { navController.navigate("settings") }
            )
        }
        composable(
            "account/{accountId}",
            arguments = listOf(navArgument("accountId") { type = NavType.LongType })
        ) { backStackEntry ->
            val accountId = backStackEntry.arguments?.getLong("accountId") ?: 0L
            AccountDetailScreen(
                viewModel = viewModel,
                accountId = accountId,
                onBack = { navController.popBackStack() },
                onAddExpense = { navController.navigate("add_expense/$accountId") }
            )
        }
        composable("new_deposit") {
            NewDepositScreen(viewModel = viewModel, onDone = { navController.popBackStack() })
        }
        composable(
            "add_expense/{accountId}",
            arguments = listOf(navArgument("accountId") { type = NavType.LongType })
        ) { backStackEntry ->
            val accountId = backStackEntry.arguments?.getLong("accountId") ?: 0L
            AddExpenseScreen(
                viewModel = viewModel,
                accountId = accountId,
                onDone = { navController.popBackStack() }
            )
        }
        composable("history") {
            HistoryScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
        }
        composable("settings") {
            SettingsScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
        }
    }
}
