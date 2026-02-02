package com.autodemo.basecomposeapp.core.permissions

data class PermissionResult(
    val granted: Boolean,
    val denied: List<String>,
    val permanentlyDenied: List<String>
)