package com.quote.vault.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.quote.vault.ui.screens.LoginScreen
import com.quote.vault.ui.screens.PasswordResetScreen
import com.quote.vault.ui.screens.SignUpScreen

object AuthDestinations {
    const val LOGIN_ROUTE = "login"
    const val SIGN_UP_ROUTE = "signup"
    const val PASSWORD_RESET_ROUTE = "password_reset"
}

@Composable
fun AuthNavigation() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = AuthDestinations.LOGIN_ROUTE) {
        composable(AuthDestinations.LOGIN_ROUTE) {
            LoginScreen(
                onNavigateToSignUp = { navController.navigate(AuthDestinations.SIGN_UP_ROUTE) },
                onNavigateToPasswordReset = { navController.navigate(AuthDestinations.PASSWORD_RESET_ROUTE) }
            )
        }
        
        composable(AuthDestinations.SIGN_UP_ROUTE) {
            SignUpScreen(
                onNavigateToLogin = { navController.popBackStack() }
            )
        }
        
        composable(AuthDestinations.PASSWORD_RESET_ROUTE) {
            PasswordResetScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
