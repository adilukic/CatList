package com.example.project12rma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.project12rma.navigation.AppNavigation
import com.example.project12rma.ui.theme.Project12RMATheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Project12RMATheme {
                AppNavigation()
            }
        }
    }
}