package com.example.busscheduleapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import com.example.busscheduleapp.BusScheduleApplication

class BusScheduleViewModel(application: Application) : AndroidViewModel(application) {

    private val scheduleDao =
        (application as BusScheduleApplication).database.scheduleDao()

    val fullSchedule = scheduleDao.getAll().asLiveData()

    fun retrieveSchedule(stopName: String) =
        scheduleDao.getByStopName(stopName).asLiveData()
}