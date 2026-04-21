package com.petseeker.streetcatlogger.ui.encounters

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.petseeker.streetcatlogger.data.local.entity.EncounterEntity

@Composable
fun EncounterCard(
    encounter: EncounterEntity,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = encounter.timestamp.take(10),
                    style = MaterialTheme.typography.titleSmall
                )
                if (!encounter.notes.isNullOrBlank()) {
                    Text(
                        text = encounter.notes,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (encounter.locationLat != null) {
                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = "Has location",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
