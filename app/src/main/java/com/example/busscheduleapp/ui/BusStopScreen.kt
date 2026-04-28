package com.example.busscheduleapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.busscheduleapp.data.Schedule
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun BusStopScreen(
    stopName: String,
    viewModel: BusScheduleViewModel,
    modifier: Modifier = Modifier
) {
    val scheduleForStop = viewModel.retrieveSchedule(stopName).observeAsState(emptyList())

    LazyColumn(modifier = modifier) {
        items(scheduleForStop.value) { item: Schedule ->
            BusStopItem(
                schedule = item,
                onClick = {}
            )
        }
    }
}

@Composable
fun BusStopItem(
    schedule: Schedule,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = schedule.stopName,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Arrival time",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Text(
                text = formatArrivalTime(schedule.arrivalTime),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

fun formatArrivalTime(arrivalTime: Int): String {
    val date = Date(arrivalTime.toLong() * 1000)
    val formatter = SimpleDateFormat("h:mm a", Locale.getDefault())
    return formatter.format(date)
}