package com.yongqiang.soulcompanion.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yongqiang.soulcompanion.presentation.ui.main.MainScreen
import com.yongqiang.soulcompanion.presentation.ui.main.MainViewModel
import com.yongqiang.soulcompanion.presentation.ui.settings.SettingsScreen
import com.yongqiang.soulcompanion.presentation.ui.settings.SettingsViewModel

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController, startDestination = "main") {
        composable("main") {
            MainScreen(
                viewModel = hiltViewModel<MainViewModel>(),
                onSettingsClick = { navController.navigate("settings") }
            )
        }
        composable("settings") {
            SettingsScreen(
                viewModel = hiltViewModel<SettingsViewModel>(),
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun RememberNavController(): NavHostController = rememberNavController()