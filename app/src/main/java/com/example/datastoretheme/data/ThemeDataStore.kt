package com.example.datastoretheme.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore("theme_prefs")
class ThemeDataStore(private val context: Context) {
    companion object {
        val THEME_KEY = stringPreferencesKey("theme_color")
    }

    // Lưu màu đã chọn
    suspend fun saveTheme(color: String) {
        context.dataStore.edit { prefs ->
            prefs[THEME_KEY] = color
        }
    }

    // Đọc màu đã lưu
    val getTheme: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[THEME_KEY]
    }
}