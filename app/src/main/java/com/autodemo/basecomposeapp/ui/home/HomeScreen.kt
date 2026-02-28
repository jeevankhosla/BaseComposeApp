package com.autodemo.basecomposeapp.ui.home

import android.app.Activity
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.autodemo.basecomposeapp.core.components.BaseAppBar
import com.autodemo.basecomposeapp.core.permissions.AppPermission
import com.autodemo.basecomposeapp.core.permissions.rememberPermissionState
import com.autodemo.basecomposeapp.core.ui.UiState
import com.autodemo.basecomposeapp.domain.model.Item
import com.autodemo.basecomposeapp.ui.theme.LocalAppDimensions
import com.autodemo.basecomposeapp.utils.AppConstants.RETRY_BUTTON_TEXT
import com.autodemo.basecomposeapp.utils.openAppSettings

@Composable
fun HomeRoute(
    viewModel: HomeViewModel = hiltViewModel(),
    onItemClick: (Int) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val permissionState = rememberPermissionState(
        permissions = listOf(
            AppPermission.CAMERA,
            AppPermission.STORAGE
        )
    ) { result ->
        when {
            result.granted -> {
                Log.d("Permission", "Granted")
            }

            result.permanentlyDenied.isNotEmpty() -> {
                Log.d("Permission", "Granted")
                (context as Activity).openAppSettings()
            }

            else -> {
                Log.d("Permission", "Denied")
            }
        }
    }

    LaunchedEffect(Unit) {
        if (permissionState.shouldRequest) {
            permissionState.launch()
        }
    }

    HomeScreen(
        state = state,
        onEvent = { event ->
            when (event) {
                is HomeEvent.OnItemClick -> onItemClick(event.itemId)
                else -> viewModel.onEvent(event)
            }
        }
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    state: HomeState,
    onEvent: (HomeEvent) -> Unit
) {
    val dimens = LocalAppDimensions.current
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(
                    text = "Home",
                    style = MaterialTheme.typography.labelLarge,
                )
            })
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (state.uiState) {
                is UiState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        /*Text(
                            text = (state.uiState as UiState.Error).message,
                            color = MaterialTheme.colorScheme.error
                        )*/
                        Text(
                            text = state.uiState.message,
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.padding(dimens.medium1)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { onEvent(HomeEvent.Retry) }) {
                            Text(RETRY_BUTTON_TEXT)
                        }
                    }
                }

                UiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                UiState.Success -> {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.items) { item ->
                            ItemCard(
                                item = item,
                                onClick = { onEvent(HomeEvent.OnItemClick(item.id)) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ItemCard(
    item: Item,
    onClick: () -> Unit
) {
    val dimens = LocalAppDimensions.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(dimens.small1)
            )
            /*Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium
            )*/
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.description,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(dimens.small1)
            )
            /*Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium
            )*/
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
@PreviewLightDark
@PreviewScreenSizes
fun HomeScreenPreview() {
    val dimens = LocalAppDimensions.current
    val list = Item(0, "bjjbuov", "ogugobobu", "")
    val data = listOf(list, list, list, list, list, list, list, list, list, list, list, list)
    val state: HomeState = HomeState(uiState = UiState.Success, data)
    Scaffold(
        topBar = {
            BaseAppBar("Home")
            /*TopAppBar(title = {
                Text(
                    text = "Home",
                    style = MaterialTheme.typography.displaySmall,
                    modifier = Modifier.padding(dimens.small1)
                )
            })*/
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        )
        {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.items) { item ->
                    ItemCard(item = item, onClick = { })
                }
            }
        }
    }
}