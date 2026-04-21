package com.example.a212432_farid_drnazatulaini_lab4

import androidx.lifecycle.ViewModel
import com.example.a212432_farid_drnazatulaini_lab4.data.ApplicationData
import com.example.a212432_farid_drnazatulaini_lab4.data.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class JobViewModel : ViewModel(){
    private val _selectedJob = MutableStateFlow<Job?>(null)
    val selectedJob: StateFlow<Job?> = _selectedJob

    private val _applicationData = MutableStateFlow<ApplicationData?>(null)
    val applicationData: StateFlow<ApplicationData?> = _applicationData

    fun selectJob(job: Job) {
        _selectedJob.value = job
    }

    fun submitApplication(data: ApplicationData) {
        _applicationData.value = data
    }
}