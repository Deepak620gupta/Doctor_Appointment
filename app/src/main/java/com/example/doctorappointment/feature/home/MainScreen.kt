package com.example.doctorappointment.feature.home

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.doctorappointment.core.ViewModel.MainViewModel
import com.example.doctorappointment.navigation.Screen

@Composable
fun MainScreen(
    viewModel: MainViewModel,
    nav: NavHostController
) {
    val categories by viewModel.category.observeAsState(emptyList())
    val doctors by viewModel.doctors.observeAsState(emptyList())

    LaunchedEffect(Unit) {
        if (categories.isEmpty()) viewModel.loadCategory()
        if (doctors.isEmpty()) viewModel.loadDoctors()
    }

    var selectedBottom by remember { mutableStateOf(0) }

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            HomeBottomBar(
                selected = selectedBottom,
                onSelect = { selectedBottom = it }
            )
        }
    ) { inner ->

        LazyColumn(contentPadding = inner) {
            item { HomeHeader() }
            item { Banner() }
            item {
                SectionHeader(
                    title = "Doctor Speciality",
                    onSeeAll = { nav.navigate(Screen.TopDoctor.route) }
                )
            }
            item { CategoryRow(items = categories) }
            item {
                SectionHeader(
                    title = "Top Doctors",
                    onSeeAll = { nav.navigate(Screen.TopDoctor.route) }
                )
            }
            item {
                DoctorRow(
                    items = doctors,
                    onClick = { doctor ->
                        nav.navigate(Screen.Details.route)
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun MainScreenPreview() {
    val viewModel: MainViewModel = viewModel()
    val navController = rememberNavController()
    MainScreen(viewModel = viewModel, nav = navController)
}
