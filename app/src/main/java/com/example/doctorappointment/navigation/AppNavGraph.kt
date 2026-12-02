package com.example.doctorappointment.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.doctorappointment.core.ViewModel.MainViewModel
import com.example.doctorappointment.navigation.routes.homeRoute
import com.example.doctorappointment.navigation.routes.introRoute

@Composable
fun AppNavGraph(
    nav: NavHostController,
    vm: MainViewModel
){
    NavHost(navController = nav, startDestination = Screen.Intro.route){
        introRoute (
            onStart = {
                nav.navigate(Screen.Home.route){
                    popUpTo(Screen.Intro.route){inclusive=true}
                }
            }
        )
        homeRoute(vm = vm, nav = nav)

        composable(Screen.TopDoctor.route) {
            Text(text = "Top Doctors Screen")
        }

        composable(Screen.Details.route) {
            Text(text = "Doctor Details Screen")
        }
    }
}
