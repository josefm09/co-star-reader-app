package com.costar.reader.ui

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.costar.reader.capture.ScreenCaptureManager
import com.costar.reader.ocr.OcrManager
import com.costar.reader.logic.CoStarParser
import com.costar.reader.api.RetrofitInstance
import kotlinx.coroutines.launch

@Composable
fun MainScreen() {
    val context = LocalContext.current
    val activity = context as Activity
    val scope = rememberCoroutineScope()
    var readingText by remember { mutableStateOf("Pulsa para capturar y analizar...") }
    var loading by remember { mutableStateOf(false) }
    var screenCaptureManager: ScreenCaptureManager? by remember { mutableStateOf(null) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            screenCaptureManager?.onActivityResult(result.resultCode, result.data)
        }
    }

    fun startCapture() {
        screenCaptureManager = ScreenCaptureManager(activity) { bitmap ->
            loading = true
            OcrManager().recognizeText(bitmap, onResult = { visionText ->
                val reading = CoStarParser.parse(visionText)
                scope.launch {
                    try {
                        val response = RetrofitInstance.api.interpretReading(reading)
                        readingText = response.message
                    } catch (e: Exception) {
                        readingText = "Error al comunicarse con la API: ${e.message}"
                    }
                    loading = false
                }
            }, onError = { e ->
                readingText = "Error OCR: ${e.message}"
                loading = false
            })
        }
        screenCaptureManager?.requestScreenCapture()
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Co-Star Reader") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(readingText)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { startCapture() }, enabled = !loading) {
                Text("Capturar y Analizar")
            }
            if (loading) {
                CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
            }
        }
    }
}