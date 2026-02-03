package com.shammah.smartsavesacco.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.shammah.smartsavesacco.ui.screens.DepositScreen
import com.shammah.smartsavesacco.ui.screens.HomeScreen
import com.shammah.smartsavesacco.ui.screens.LoanScreen
import com.shammah.smartsavesacco.ui.screens.LoginScreen
import com.shammah.smartsavesacco.ui.screens.ProfileScreen
import com.shammah.smartsavesacco.ui.screens.RegisterScreen
import com.shammah.smartsavesacco.ui.screens.SplashScreen
import com.shammah.smartsavesacco.ui.screens.TransactionsScreen
import com.shammah.smartsavesacco.ui.screens.WithdrawalScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shammah.smartsavesacco.viewmodel.LoanViewModel


@Composable
fun AppNavHost(modifier: Modifier = Modifier, navController: NavHostController = rememberNavController(),
               startDestination: String = LOGIN_URL){
    NavHost(navController = navController, modifier = modifier, startDestination = SPLASH_SCREEN_URL){
        composable(LOGIN_URL) {
            LoginScreen(navController)
        }

        composable(REGISTER_URL){
            RegisterScreen(navController)
        }

        composable(HOME_SCREEN_URL){
            HomeScreen(navController)
        }

        composable(SPLASH_SCREEN_URL){
            SplashScreen(navController)
        }
        composable("$TRANSACTIONS_URL/{memberNo}") { backStackEntry ->
            val memberNo = backStackEntry.arguments?.getString("memberNo") ?: ""
            TransactionsScreen(memberNo)
        }

        composable("$DEPOSIT_URL/{memberNo}") { backStackEntry ->
            val memberNo = backStackEntry.arguments?.getString("memberNo") ?: ""
            DepositScreen(navController, memberNo)
        }

        composable("$WITHDRAWAL_URL/{memberNo}") { backStackEntry ->
            val memberNo = backStackEntry.arguments?.getString("memberNo") ?: ""
            WithdrawalScreen(navController, memberNo)
        }

        composable("$PROFILE_URL/{memberNo}") { backStackEntry ->
            val memberNo = backStackEntry.arguments?.getString("memberNo") ?: ""
            ProfileScreen(
                navController = navController,
                memberNo = memberNo
            )

        }

        composable("$LOAN_URL/{memberNo}") { backStackEntry ->
            val memberNo = backStackEntry.arguments?.getString("memberNo") ?: ""
            LoanScreen(
                viewModel =  viewModel<LoanViewModel>(), // or provide your ViewModel manually
                navController = navController,
                memberNo = memberNo
            )
        }

















    }
}
