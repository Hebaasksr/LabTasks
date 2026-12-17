package edu.iau.cshj.csc402.lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import edu.iau.cshj.csc402.lab2.ui.theme.CSC402Lab2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // The lab colours are fixed light colours, so the light scheme is used on every device.
            CSC402Lab2Theme(darkTheme = false, dynamicColor = false) {
                Lab2App()
            }
        }
    }
}
