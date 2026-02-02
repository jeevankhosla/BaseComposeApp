package com.autodemo.basecomposeapp.core.permissions

object PermissionMapper {

    fun map(permission: AppPermission): List<String> {
        return when (permission) {

            AppPermission.CAMERA -> listOf(
                android.Manifest.permission.CAMERA
            )

            AppPermission.LOCATION -> listOf(
                android.Manifest.permission.ACCESS_FINE_LOCATION,
                android.Manifest.permission.ACCESS_COARSE_LOCATION
            )

            AppPermission.AUDIO -> listOf(
                android.Manifest.permission.RECORD_AUDIO
            )

            AppPermission.NOTIFICATION -> {
                if (android.os.Build.VERSION.SDK_INT >= 33)
                    listOf(android.Manifest.permission.POST_NOTIFICATIONS)
                else emptyList()
            }

            AppPermission.STORAGE -> {
                if (android.os.Build.VERSION.SDK_INT >= 33) {
                    listOf(
                        android.Manifest.permission.READ_MEDIA_IMAGES,
                        android.Manifest.permission.READ_MEDIA_VIDEO
                    )
                } else {
                    listOf(
                        android.Manifest.permission.READ_EXTERNAL_STORAGE
                    )
                }
            }
        }
    }
}
