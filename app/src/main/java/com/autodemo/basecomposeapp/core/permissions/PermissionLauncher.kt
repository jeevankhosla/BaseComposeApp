package com.autodemo.basecomposeapp.core.permissions

import android.app.Activity
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
fun rememberPermissionState(
    permissions: List<AppPermission>,
    onResult: (PermissionResult) -> Unit = {}
): PermissionState {

    val context = LocalContext.current
    val activity = context as Activity

    val permissionManager = remember {
        PermissionManager(context)
    }

    val resolvedPermissions = remember {
        permissionManager.resolvePermissions(permissions)
    }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        onResult(
            permissionManager.getPermissionResult(activity, result)
        )
    }

    return remember {
        PermissionState(
            permissions = resolvedPermissions,
            permissionManager = permissionManager,
            launcher = launcher
        )
    }
}

