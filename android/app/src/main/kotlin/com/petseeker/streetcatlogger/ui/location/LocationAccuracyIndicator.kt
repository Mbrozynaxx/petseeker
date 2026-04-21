package com.petseeker.streetcatlogger.ui.location

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.petseeker.streetcatlogger.ui.theme.Accent

@Composable
fun LocationAccuracyIndicator(accuracyMeters: Double, modifier: Modifier = Modifier) {
    val isPoor = accuracyMeters > 100.0
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (isPoor) {
            Icon(
                Icons.Default.Warning,
                contentDescription = "Poor accuracy",
                tint = Accent,
                modifier = Modifier.size(14.dp)
            )
        }
        Text(
            text = "±${"%.0f".format(accuracyMeters)}m accuracy${if (isPoor) " (imprecise)" else ""}",
            style = MaterialTheme.typography.bodySmall,
            color = if (isPoor) Accent else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
