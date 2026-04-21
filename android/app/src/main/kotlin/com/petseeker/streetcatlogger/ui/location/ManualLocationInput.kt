package com.petseeker.streetcatlogger.ui.location

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun ManualLocationInput(
    onLocationConfirmed: (lat: Double, lng: Double) -> Unit,
    onDismiss: () -> Unit
) {
    var latText by remember { mutableStateOf("") }
    var lngText by remember { mutableStateOf("") }
    var latError by remember { mutableStateOf<String?>(null) }
    var lngError by remember { mutableStateOf<String?>(null) }

    fun validate(): Boolean {
        val lat = latText.toDoubleOrNull()
        val lng = lngText.toDoubleOrNull()
        latError = when {
            lat == null -> "Enter a number"
            lat < -90 || lat > 90 -> "Must be -90 to 90"
            else -> null
        }
        lngError = when {
            lng == null -> "Enter a number"
            lng < -180 || lng > 180 -> "Must be -180 to 180"
            else -> null
        }
        return latError == null && lngError == null
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Enter location manually") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = latText,
                    onValueChange = { latText = it; latError = null },
                    label = { Text("Latitude (-90 to 90)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    isError = latError != null,
                    supportingText = latError?.let { { Text(it) } },
                    singleLine = true
                )
                OutlinedTextField(
                    value = lngText,
                    onValueChange = { lngText = it; lngError = null },
                    label = { Text("Longitude (-180 to 180)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    isError = lngError != null,
                    supportingText = lngError?.let { { Text(it) } },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (validate()) {
                    onLocationConfirmed(latText.toDouble(), lngText.toDouble())
                }
            }) { Text("Confirm") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
