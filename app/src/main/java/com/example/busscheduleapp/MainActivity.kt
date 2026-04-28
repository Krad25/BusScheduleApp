package com.example.busscheduleapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.busscheduleapp.ui.BusScheduleScreen
import com.example.busscheduleapp.ui.BusScheduleViewModel
import com.example.busscheduleapp.ui.theme.BusScheduleAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BusScheduleAppTheme {

                val viewModel: BusScheduleViewModel = viewModel()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    BusScheduleScreen(
                        viewModel = viewModel,
                        onScheduleClick = {}, // we’ll hook navigation later
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}