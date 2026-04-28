package com.example.busscheduleapp.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.busscheduleapp.data.Schedule

@Composable
fun BusScheduleScreen(
    viewModel: BusScheduleViewModel,
    onScheduleClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val scheduleList = viewModel.fullSchedule.observeAsState(emptyList())

    if (scheduleList.value.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "No bus schedule rows loaded")
        }
    } else {
        LazyColumn(modifier = modifier) {
            items(scheduleList.value) { item: Schedule ->
                BusStopItem(
                    schedule = item,
                    onClick = { onScheduleClick(item.stopName) }
                )
            }
        }
    }
}