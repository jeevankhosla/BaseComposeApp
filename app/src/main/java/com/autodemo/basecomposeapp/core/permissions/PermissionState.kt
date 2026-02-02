package com.autodemo.basecomposeapp.core.permissions

import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.compose.runtime.Stable

@Stable
class PermissionState(
    private val permissions: List<String>,
    private val permissionManager: PermissionManager,
    private val launcher: ManagedActivityResultLauncher<Array<String>, Map<String, Boolean>>
) {

    val isGranted: Boolean
        get() = permissionManager.areGranted(permissions)

    val shouldRequest: Boolean
        get() = !isGranted

    fun launch() {
        launcher.launch(permissions.toTypedArray())
    }
}
