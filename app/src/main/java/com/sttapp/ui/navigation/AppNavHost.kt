package com.sttapp.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sttapp.ui.components.PaperBackground
import com.sttapp.ui.home.HomeScreen
import com.sttapp.ui.session.SessionScreen
import com.sttapp.ui.sessions.SessionsScreen
import com.sttapp.ui.settings.SettingsScreen
import com.sttapp.ui.theme.WarmMotion

object Routes {
    const val HOME = "home"
    const val SESSIONS = "sessions"
    const val SESSION = "session/{sessionId}"
    const val SETTINGS = "settings"

    fun session(id: Long): String = "session/$id"
}

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
    PaperBackground(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.fillMaxSize(),
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it / 6 },
                    animationSpec = tween(WarmMotion.MEDIUM_MS, easing = WarmMotion.emphasizedEasing),
                ) + fadeIn(tween(WarmMotion.MEDIUM_MS))
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { -it / 8 },
                    animationSpec = tween(WarmMotion.MEDIUM_MS, easing = WarmMotion.emphasizedEasing),
                ) + fadeOut(tween(WarmMotion.SHORT_MS))
            },
            popEnterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -it / 8 },
                    animationSpec = tween(WarmMotion.MEDIUM_MS, easing = WarmMotion.emphasizedEasing),
                ) + fadeIn(tween(WarmMotion.MEDIUM_MS))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it / 6 },
                    animationSpec = tween(WarmMotion.MEDIUM_MS, easing = WarmMotion.emphasizedEasing),
                ) + fadeOut(tween(WarmMotion.SHORT_MS))
            },
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    onOpenSessions = { navController.navigate(Routes.SESSIONS) },
                    onOpenSettings = { navController.navigate(Routes.SETTINGS) },
                )
            }
            composable(Routes.SESSIONS) {
                SessionsScreen(
                    onOpenSession = { id -> navController.navigate(Routes.session(id)) },
                    onBack = { navController.popBackStack() },
                )
            }
            composable(
                route = Routes.SESSION,
                arguments = listOf(navArgument("sessionId") { type = NavType.LongType }),
            ) { entry ->
                val sessionId = entry.arguments?.getLong("sessionId") ?: 0L
                SessionScreen(
                    sessionId = sessionId,
                    onBack = { navController.popBackStack() },
                )
            }
            composable(Routes.SETTINGS) {
                SettingsScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
