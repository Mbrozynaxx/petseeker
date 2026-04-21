package com.petseeker.streetcatlogger.ui.cats

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.petseeker.streetcatlogger.data.local.entity.CatEntity
import com.petseeker.streetcatlogger.data.remote.NetworkConfig
import com.petseeker.streetcatlogger.ui.theme.Neutral
import com.petseeker.streetcatlogger.ui.theme.Primary

/** Circular cat avatar: shows profile photo thumbnail or a paw icon placeholder */
@Composable
fun CatAvatar(
    catId: String,
    profilePhotoId: String?,
    size: Int = 56,
    modifier: Modifier = Modifier
) {
    if (profilePhotoId != null) {
        AsyncImage(
            model = "${NetworkConfig.BASE_URL}api/photos/$profilePhotoId/thumbnail",
            contentDescription = "Cat profile photo",
            contentScale = ContentScale.Crop,
            modifier = modifier
                .size(size.dp)
                .clip(CircleShape)
        )
    } else {
        Box(
            modifier = modifier
                .size(size.dp)
                .clip(CircleShape)
                .background(Neutral.copy(alpha = 0.3f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Pets,
                contentDescription = "No photo",
                tint = Primary,
                modifier = Modifier.size((size * 0.5f).dp)
            )
        }
    }
}

/** A card row for the cat list */
@Composable
fun CatCard(
    cat: CatEntity,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete cat?") },
            text = { Text("This will permanently delete ${cat.name ?: "this cat"} and all their encounters.") },
            confirmButton = {
                TextButton(onClick = { showDeleteDialog = false; onDelete() }) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
            }
        )
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CatAvatar(catId = cat.id, profilePhotoId = cat.profilePhotoId)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cat.name ?: "Unknown cat",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "ID: ${cat.id.take(8)}…",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = { showDeleteDialog = true }) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}

/** Empty state when no cats exist */
@Composable
fun EmptyCatsState(onAddCat: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            Icons.Default.Pets,
            contentDescription = null,
            modifier = Modifier.size(72.dp),
            tint = Neutral
        )
        Spacer(Modifier.height(16.dp))
        Text("No cats yet", style = MaterialTheme.typography.headlineSmall)
        Text("Log your first street cat!", style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(24.dp))
        Button(onClick = onAddCat) { Text("Add Cat") }
    }
}
