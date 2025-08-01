package com.example.imagegrayscalesdk

import android.graphics.Bitmap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.imagegrayscalesdk.ui.theme.ImageGrayScaleSDKTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImageConverterApp()
        }
    }
}

@Composable
fun ImageConverterApp() {
    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
    var grayBitmap by remember { mutableStateOf<Bitmap?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = {
            // Pick image logic (use ActivityResultLauncher)
        }) {
            Text("Pick Image")
        }

        bitmap?.let {
            Image(bitmap = it.asImageBitmap(), contentDescription = null)
        }
        grayBitmap?.let {
            Image(bitmap = it.asImageBitmap(), contentDescription = null)
        }

        Button(onClick = {
        }) {
            Text("Convert to Grayscale")
        }
    }
}
