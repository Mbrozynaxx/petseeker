package com.petseeker.streetcatlogger.ui.photos

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun UploadProgressIndicator(
    isUploading: Boolean,
    uploadedCount: Int = 0,
    totalCount: Int = 0,
    modifier: Modifier = Modifier
) {
    if (!isUploading) return
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
        Text(
            text = if (totalCount > 0) "Uploading $uploadedCount/$totalCount photos…"
                   else "Uploading…",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun RetryUploadButton(onRetry: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(onClick = onRetry, modifier = modifier) {
        Text("Retry Upload")
    }
}
