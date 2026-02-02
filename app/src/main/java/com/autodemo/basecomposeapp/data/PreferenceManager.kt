package com.autodemo.basecomposeapp.data

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

object AppPreferences {

    const val PREF_NAME = "base_compose_app_pref"

    // Boolean
    const val KEY_IS_LOGGED_IN = "is_logged_in"
    const val KEY_FIRST_LAUNCH = "first_launch"

    // String
    const val KEY_USER_TOKEN = "user_token"
    const val KEY_USER_ID = "user_id"

    // Int
    const val KEY_APP_VERSION = "app_version"
}

@Singleton
class PreferenceManager @Inject constructor(
    @ApplicationContext context: Context
) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(
            AppPreferences.PREF_NAME,
            Context.MODE_PRIVATE
        )

    // -------------------------
    // BOOLEAN
    // -------------------------
    fun setBoolean(key: String, value: Boolean) {
        prefs.edit { putBoolean(key, value) }
    }

    fun getBoolean(key: String, default: Boolean = false): Boolean {
        return prefs.getBoolean(key, default)
    }

    // -------------------------
    // STRING
    // -------------------------
    fun setString(key: String, value: String?) {
        prefs.edit { putString(key, value) }
    }

    fun getString(key: String, default: String? = null): String? {
        return prefs.getString(key, default)
    }

    // -------------------------
    // INT
    // -------------------------
    fun setInt(key: String, value: Int) {
        prefs.edit { putInt(key, value) }
    }

    fun getInt(key: String, default: Int = 0): Int {
        return prefs.getInt(key, default)
    }

    // -------------------------
    // LONG
    // -------------------------
    fun setLong(key: String, value: Long) {
        prefs.edit { putLong(key, value) }
    }

    fun getLong(key: String, default: Long = 0L): Long {
        return prefs.getLong(key, default)
    }

    // -------------------------
    // CLEAR
    // -------------------------
    fun clearAll() {
        prefs.edit { clear() }
    }

    fun remove(key: String) {
        prefs.edit { remove(key) }
    }
}