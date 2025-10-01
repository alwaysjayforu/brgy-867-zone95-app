package com.your.brgyapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.your.brgyapp.ui.screens.home.HomeScreen
import com.your.brgyapp.ui.screens.announcements.AnnouncementsScreen
import com.your.brgyapp.ui.screens.reports.ReportsScreen
import com.your.brgyapp.ui.screens.directory.DirectoryScreen
import com.your.brgyapp.ui.screens.profile.ProfileScreen

@Composable
fun BrgyNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("announcements") {
            AnnouncementsScreen(navController = navController)
        }
        composable("reports") {
            ReportsScreen(navController = navController)
        }
        composable("directory") {
            DirectoryScreen(navController = navController)
        }
        composable("profile") {
            ProfileScreen(navController = navController)
        }
    }
}

