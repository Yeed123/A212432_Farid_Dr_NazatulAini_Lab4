package com.example.a212432_farid_drnazatulaini_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.a212432_farid_drnazatulaini_lab4.ui.theme.A212432_Farid_DrNazatulAini_Lab3Theme
import com.example.a212432_farid_drnazatulaini_lab4.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            A212432_Farid_DrNazatulAini_Lab3Theme {

                val navController = rememberNavController()
                val viewModel: JobViewModel = viewModel()

                NavHost(navController, startDestination = "main") {

                    composable("main") {
                        MainScreen(navController, viewModel)
                    }

                    composable("details") {
                        DetailScreen(navController, viewModel)
                    }

                    composable("apply") {
                        ApplyScreen(navController, viewModel)
                    }

                    composable("success") {
                        SuccessScreen(navController, viewModel)
                    }
                }
            }
        }
    }
}