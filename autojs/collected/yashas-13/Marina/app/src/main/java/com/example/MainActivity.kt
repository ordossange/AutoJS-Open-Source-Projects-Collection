package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.data.local.MarinaDatabase
import com.example.data.local.MarinaRepository
import com.example.ui.MarinaViewModel
import com.example.ui.MarinaViewModelFactory
import com.example.ui.screens.MarinaMainScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MarinaViewModel by viewModels {
        val database = MarinaDatabase.getDatabase(applicationContext)
        val repository = MarinaRepository(database.projectDao())
        MarinaViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MarinaMainScreen(viewModel = viewModel)
            }
        }
    }
}
