package com.petseeker.streetcatlogger.ui.cats

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatListScreen(
    onCatClick: (String) -> Unit,
    onAddCat: () -> Unit,
    viewModel: CatViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) { viewModel.refresh() }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Street Cats") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddCat) {
                Icon(Icons.Default.Add, contentDescription = "Add cat")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Search bar
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = viewModel::onSearchQueryChange,
                placeholder = { Text("Search cats…") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                singleLine = true
            )

            uiState.error?.let { err ->
                Text(err, color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 16.dp))
            }

            PullToRefreshBox(
                isRefreshing = uiState.isLoading,
                onRefresh = viewModel::refresh
            ) {
                if (uiState.cats.isEmpty() && !uiState.isLoading) {
                    EmptyCatsState(onAddCat = onAddCat)
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(uiState.cats, key = { it.id }) { cat ->
                            CatCard(
                                cat = cat,
                                onClick = { onCatClick(cat.id) },
                                onDelete = { viewModel.deleteCat(cat.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}
