package com.appruloft.gaanfy_kotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.appruloft.gaanfy_kotlin.ui.GaanfyApp
import com.appruloft.gaanfy_kotlin.ui.MainViewModel
import com.appruloft.gaanfy_kotlin.ui.theme.GaanfyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            GaanfyTheme(darkTheme = viewModel.darkMode) {
                GaanfyApp(viewModel = viewModel)
            }
        }
    }
}
