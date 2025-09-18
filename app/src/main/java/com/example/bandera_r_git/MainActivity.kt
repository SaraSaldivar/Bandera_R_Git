package com.example.bandera_r_git

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.bandera_r_git.screens.BanderaInsana
import com.example.bandera_r_git.screens.ButtonText
import com.example.bandera_r_git.ui.theme.Bandera_R_GitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Bandera_R_GitTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ){
                        BanderaInsana(
                            modifier = Modifier
                                .fillMaxWidth(0.9f)
                        )
                    }
                }
                ButtonText()
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun BanderaRusiaPreview() {
    Bandera_R_GitTheme {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            BanderaInsana(
                modifier = Modifier.fillMaxWidth(0.9f)
            )
        }
    }
}

