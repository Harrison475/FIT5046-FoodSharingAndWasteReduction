package com.example.foodsharingandwastereduction

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.foodsharingandwastereduction.ui.theme.FoodSharingAndWasteReductionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodSharingAndWasteReductionTheme(dynamicColor = false) {
                FoodWastePrototypeApp()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FoodWastePrototypePreview() {
    FoodSharingAndWasteReductionTheme(dynamicColor = false) {
        FoodWastePrototypeApp()
    }
}
