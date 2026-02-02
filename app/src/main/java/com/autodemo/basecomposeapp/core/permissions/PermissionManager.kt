package com.autodemo.basecomposeapp.core.permissions

import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class PermissionManager(
    private val context: Context
) {

    fun resolvePermissions(
        permissions: List<AppPermission>
    ): List<String> {
        return permissions
            .flatMap { PermissionMapper.map(it) }
            .distinct()
    }

    fun areGranted(permissionList: List<String>): Boolean {
        return permissionList.all {
            ContextCompat.checkSelfPermission(
                context,
                it
            ) == PackageManager.PERMISSION_GRANTED
        }
    }

    fun getPermissionResult(
        activity: Activity,
        result: Map<String, Boolean>
    ): PermissionResult {

        val denied = result.filterValues { !it }.keys.toList()

        val permanentlyDenied = denied.filter { permission ->
            !ActivityCompat.shouldShowRequestPermissionRationale(
                activity,
                permission
            )
        }

        return PermissionResult(
            granted = denied.isEmpty(),
            denied = denied,
            permanentlyDenied = permanentlyDenied
        )
    }
}

