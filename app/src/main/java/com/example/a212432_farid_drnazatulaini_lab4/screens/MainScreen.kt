package com.example.a212432_farid_drnazatulaini_lab4.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a212432_farid_drnazatulaini_lab4.R // Import your resources
import com.example.a212432_farid_drnazatulaini_lab4.data.Job
import com.example.a212432_farid_drnazatulaini_lab4.JobViewModel

@Composable
fun MainScreen(navController: NavController, viewModel: JobViewModel) {

    val jobList = listOf(
        Job("Software Developer", "Google", "Kuala Lumpur", "RM 8,000 - RM 12,000"),
        Job("Backend Developer", "Shopee", "Bangi", "RM 6,000 - RM 10,000"),
        Job("UI/UX Designer", "Grab", "Kuala Lumpur", "RM 5,000 - RM 9,000"),
        Job("Software Engineer", "AirAsia", "Sepang", "RM 7,000 - RM 11,000"),
        Job("Intern Developer", "Petronas", "KL", "RM 1,500"),
        Job("Clerk", "Klinik Far", "Semenyih", "RM 2,000"),
        Job("Delivery Driver", "FedEx", "Bangsar", "RM 3,000 - RM 4,500"),
        Job("Store Keeper", "MajuMart", "Bangi", "RM 2,200")
    )

    var searchText by remember { mutableStateOf("") }
    var locationText by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("") }
    var filteredJobs by remember { mutableStateOf(jobList) }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.jobture2),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Surface(
            color = MaterialTheme.colorScheme.background.copy(alpha = 0.10f),
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                Image(
                    painter = painterResource(id = R.drawable.jtlogo2),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(110.dp)
                        .padding(bottom = 1.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        label = { Text("Job title", fontFamily = FontFamily.Serif) },
                        modifier = Modifier.weight(1.2f)
                    )

                    OutlinedTextField(
                        value = locationText,
                        onValueChange = { locationText = it },
                        label = { Text("Location", fontFamily = FontFamily.Serif) },
                        modifier = Modifier.weight(0.8f)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        if (searchText.isBlank() || locationText.isBlank()) {
                            resultText = "Please enter job title and location"
                            filteredJobs = jobList
                        } else {
                            filteredJobs = jobList.filter {
                                it.title.contains(searchText, true) &&
                                        it.location.contains(locationText, true)
                            }
                            resultText = if (filteredJobs.isEmpty()) {
                                "No jobs found"
                            } else {
                                "${filteredJobs.size} job(s) found"
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Icon(Icons.Default.Search, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Find Jobs", fontFamily = FontFamily.Serif)
                }

                if (resultText.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(resultText, fontFamily = FontFamily.Serif)
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn {
                    items(filteredJobs) { job ->
                        JobCard(job) {
                            viewModel.selectJob(job)
                            navController.navigate("details")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun JobCard(job: Job, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                job.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontFamily = FontFamily.Serif
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                job.company,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontFamily = FontFamily.Serif
            )
            Text(
                job.location,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                fontFamily = FontFamily.Serif
            )
        }
    }
}