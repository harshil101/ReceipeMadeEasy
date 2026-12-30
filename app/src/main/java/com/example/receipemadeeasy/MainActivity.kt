package com.example.receipemadeeasy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.receipemadeeasy.ui.RecipeViewModel
import com.example.receipemadeeasy.ui.adaptive.AdaptiveRecipeApp
import com.example.receipemadeeasy.ui.theme.ReceipeMadeEasyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReceipeMadeEasyTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val recipeViewModel: RecipeViewModel = viewModel()
                    AdaptiveRecipeApp(
                        viewModel = recipeViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(name = "Main Activity Phone", device = Devices.PHONE)
@Composable
fun MainActivityPhonePreview() {
    ReceipeMadeEasyTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            AdaptiveRecipeApp(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Preview(name = "Main Activity Tablet", device = Devices.TABLET)
@Composable
fun MainActivityTabletPreview() {
    ReceipeMadeEasyTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            AdaptiveRecipeApp(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
