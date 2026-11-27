package com.wisnu.kurniawan.composetodolist.features.splash.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.wisnu.kurniawan.composetodolist.foundation.viewmodel.HandleEffect
import com.wisnu.kurniawan.emmitetodolist.Runtime.navigation.AuthFlow
import com.wisnu.kurniawan.emmitetodolist.Runtime.navigation.HomeFlow
import com.wisnu.kurniawan.emmitetodolist.Runtime.navigation.MainFlow

@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: SplashViewModel
) {
    HandleEffect(viewModel) {
        when (it) {
            SplashEffect.NavigateToDashboard -> {
                navController.navigate(HomeFlow.Root.route) {
                    popUpTo(MainFlow.Root.route) {
                        inclusive = true
                    }
                }
            }
            SplashEffect.NavigateToLogin -> {
                navController.navigate(AuthFlow.Root.route) {
                    popUpTo(MainFlow.Root.route) {
                        inclusive = true
                    }
                }
            }
        }
    }
}
