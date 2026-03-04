package org.delcom.pam_p4_ifs18005.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_p4_ifs18005.helper.ConstHelper
import org.delcom.pam_p4_ifs18005.ui.components.CustomSnackbar
import org.delcom.pam_p4_ifs18005.ui.screens.*
import org.delcom.pam_p4_ifs18005.ui.viewmodels.PlantViewModel
import org.delcom.pam_p4_ifs18005.ui.viewmodels.SwordViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
    plantViewModel: PlantViewModel,
    swordViewModel: SwordViewModel
) {

    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState) { snackbarData ->
                CustomSnackbar(
                    snackbarData,
                    onDismiss = { snackbarHostState.currentSnackbarData?.dismiss() }
                )
            }
        },
    ) { _ ->

        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))
        ) {

            // Home
            composable(ConstHelper.RouteNames.Home.path) {
                HomeScreen(navController = navController)
            }

            // Profile
            composable(ConstHelper.RouteNames.Profile.path) {
                ProfileScreen(
                    navController = navController,
                    plantViewModel = plantViewModel
                )
            }

            // ======================
            // PLANTS
            // ======================

            composable(ConstHelper.RouteNames.Plants.path) {
                PlantsScreen(
                    navController = navController,
                    plantViewModel = plantViewModel
                )
            }

            composable(ConstHelper.RouteNames.PlantsAdd.path) {
                PlantsAddScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    plantViewModel = plantViewModel
                )
            }

            composable(
                route = ConstHelper.RouteNames.PlantsDetail.path,
                arguments = listOf(
                    navArgument("plantId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val plantId = backStackEntry.arguments?.getString("plantId") ?: ""

                PlantsDetailScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    plantViewModel = plantViewModel,
                    plantId = plantId
                )
            }

            composable(
                route = ConstHelper.RouteNames.PlantsEdit.path,
                arguments = listOf(
                    navArgument("plantId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val plantId = backStackEntry.arguments?.getString("plantId") ?: ""

                PlantsEditScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    plantViewModel = plantViewModel,
                    plantId = plantId
                )
            }

            // ======================
            // SWORDS (dulu Malwares)
            // ======================

            composable(ConstHelper.RouteNames.Swords.path) {
                SwordScreen(
                    navController = navController,
                    swordViewModel = swordViewModel
                )
            }

            composable(ConstHelper.RouteNames.SwordsAdd.path) {
                SwordAddScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    swordViewModel = swordViewModel
                )
            }

            composable(
                route = ConstHelper.RouteNames.SwordsDetail.path,
                arguments = listOf(
                    navArgument("swordId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val swordId = backStackEntry.arguments?.getString("swordId") ?: ""

                SwordDetailScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    swordViewModel = swordViewModel,
                    swordId = swordId
                )
            }

            composable(
                route = ConstHelper.RouteNames.SwordsEdit.path,
                arguments = listOf(
                    navArgument("swordId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val swordId = backStackEntry.arguments?.getString("swordId") ?: ""

                SwordEditScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    swordViewModel = swordViewModel,
                    swordId = swordId
                )
            }
        }
    }
}