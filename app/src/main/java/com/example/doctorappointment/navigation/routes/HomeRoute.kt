package com.example.doctorappointment.navigation.routes

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.doctorappointment.core.ViewModel.MainViewModel
import com.example.doctorappointment.feature.home.MainScreen
import com.example.doctorappointment.navigation.Screen

fun NavGraphBuilder.homeRoute(
    vm: MainViewModel,
    nav: NavHostController
){
    composable(Screen.Home.route){
        val categories by vm.category.observeAsState(emptyList())

        LaunchedEffect(Unit) {
            if (categories.isEmpty()) vm.loadCategory()
        }

        MainScreen(viewModel = vm, nav = nav)
    }
}
