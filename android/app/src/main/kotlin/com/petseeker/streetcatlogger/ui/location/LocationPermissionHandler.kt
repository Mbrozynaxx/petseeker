package com.petseeker.streetcatlogger.ui.location

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun LocationPermissionHandler(
    onPermissionGranted: () -> Unit,
    onPermissionDenied: () -> Unit,
    content: @Composable (requestPermission: () -> Unit) -> Unit
) {
    val context = LocalContext.current
    var showRationale by remember { mutableStateOf(false) }
    var showSettingsPrompt by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) onPermissionGranted()
        else showSettingsPrompt = true
    }

    if (showRationale) {
        AlertDialog(
            onDismissRequest = { showRationale = false; onPermissionDenied() },
            title = { Text("Location needed") },
            text = { Text("Street Cat Logger uses your location to record where you spotted each cat. This helps map cat territories over time.") },
            confirmButton = {
                TextButton(onClick = {
                    showRationale = false
                    launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                }) { Text("Allow") }
            },
            dismissButton = {
                TextButton(onClick = { showRationale = false; onPermissionDenied() }) { Text("Skip") }
            }
        )
    }

    if (showSettingsPrompt) {
        AlertDialog(
            onDismissRequest = { showSettingsPrompt = false; onPermissionDenied() },
            title = { Text("Location permission denied") },
            text = { Text("To enable location, go to Settings → Apps → Street Cat Logger → Permissions → Location.") },
            confirmButton = {
                TextButton(onClick = {
                    showSettingsPrompt = false
                    context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.fromParts("package", context.packageName, null)
                    })
                }) { Text("Open Settings") }
            },
            dismissButton = {
                TextButton(onClick = { showSettingsPrompt = false; onPermissionDenied() }) { Text("Skip") }
            }
        )
    }

    content { showRationale = true }
}
