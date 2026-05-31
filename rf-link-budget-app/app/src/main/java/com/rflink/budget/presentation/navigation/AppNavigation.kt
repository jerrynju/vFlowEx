package com.rflink.budget.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rflink.budget.presentation.calculator.CalculatorScreen
import com.rflink.budget.presentation.project.ProjectDetailScreen
import com.rflink.budget.presentation.project.ProjectListScreen
import com.rflink.budget.presentation.settings.SettingsScreen
import com.rflink.budget.presentation.visualization.ChartScreen

sealed class Screen(
    val route: String,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    data object Projects : Screen("projects", "Projects", Icons.Filled.Folder, Icons.Outlined.Folder)
    data object Calculator : Screen("calculator", "Calculator", Icons.Filled.Calculate, Icons.Outlined.Calculate)
    data object Charts : Screen("charts", "Charts", Icons.Filled.ShowChart, Icons.Outlined.ShowChart)
    data object Settings : Screen("settings", "Settings", Icons.Filled.Settings, Icons.Outlined.Settings)
    data object ProjectDetail : Screen("project/{projectId}", "Project", Icons.Filled.Folder, Icons.Outlined.Folder)
}

val bottomNavItems = listOf(
    Screen.Projects,
    Screen.Calculator,
    Screen.Charts,
    Screen.Settings
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                bottomNavItems.forEach { screen ->
                    val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = if (selected) screen.selectedIcon else screen.unselectedIcon,
                                contentDescription = screen.title
                            )
                        },
                        label = { Text(screen.title) },
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Projects.route,
            modifier = modifier.padding(innerPadding)
        ) {
            composable(Screen.Projects.route) {
                ProjectListScreen(
                    onProjectClick = { projectId ->
                        navController.navigate("project/$projectId")
                    },
                    onNewProject = { projectId ->
                        navController.navigate("project/$projectId")
                    }
                )
            }

            composable(Screen.Calculator.route) {
                CalculatorScreen()
            }

            composable(Screen.Charts.route) {
                ChartScreen()
            }

            composable(Screen.Settings.route) {
                SettingsScreen()
            }

            composable(
                route = Screen.ProjectDetail.route,
                arguments = listOf(navArgument("projectId") { type = NavType.StringType })
            ) { backStackEntry ->
                val projectId = backStackEntry.arguments?.getString("projectId") ?: ""
                ProjectDetailScreen(
                    projectId = projectId,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
