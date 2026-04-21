package com.example.a212432_farid_drnazatulaini_lab4.screens

import androidx.compose.foundation.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a212432_farid_drnazatulaini_lab4.R
import com.example.a212432_farid_drnazatulaini_lab4.JobViewModel

@Composable
fun SuccessScreen(navController: NavController, viewModel: JobViewModel) {

    val data = viewModel.applicationData.collectAsState().value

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
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Application Submitted!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            fontFamily = FontFamily.Serif
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text("Name: ${data?.name}", fontFamily = FontFamily.Serif)
                        Text("Email: ${data?.email}", fontFamily = FontFamily.Serif)
                        Text("Role: ${data?.jobTitle}", fontFamily = FontFamily.Serif)

                        Spacer(modifier = Modifier.height(24.dp))

                        // Back to Home Button
                        Button(
                            onClick = {
                                // Navigate back to "main" and clear the navigation stack
                                navController.navigate("main") {
                                    popUpTo("main") { inclusive = true }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Text("Back to Home", fontFamily = FontFamily.Serif)
                        }
                    }
                }
            }
        }
    }
}