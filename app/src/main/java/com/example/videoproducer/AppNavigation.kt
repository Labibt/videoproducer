package com.example.videoproducer

import android.util.Base64
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.videoproducer.ui.screens.MainScreen
import com.example.videoproducer.ui.screens.ResultScreen

object Routes {
    const val MAIN = "main"
    const val RESULT = "result/{videoUrl}"

    private const val FLAGS = Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING

    // URL-safe Base64 keeps the value to [A-Za-z0-9-_], so it survives Navigation's
    // internal Uri decoding without any escaping/double-decoding issues.
    fun result(videoUrl: String): String {
        val encoded = Base64.encodeToString(videoUrl.toByteArray(Charsets.UTF_8), FLAGS)
        return "result/$encoded"
    }

    fun decode(encoded: String): String {
        return String(Base64.decode(encoded, FLAGS), Charsets.UTF_8)
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.MAIN) {
        composable(Routes.MAIN) {
            MainScreen(
                onProduced = { url ->
                    navController.navigate(Routes.result(url))
                }
            )
        }
        composable(
            route = Routes.RESULT,
            arguments = listOf(navArgument("videoUrl") { type = NavType.StringType })
        ) { backStackEntry ->
            val encoded = backStackEntry.arguments?.getString("videoUrl").orEmpty()
            val url = Routes.decode(encoded)
            ResultScreen(
                videoUrl = url,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
