package com.pelinayceren.pilates.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class UserPreferencesRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {


    private object Keys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val USE_KG = booleanPreferencesKey("use_kg")
    }




    val onboardingCompleted: Flow<Boolean> = dataStore.data.map { prefs ->
        prefs[Keys.ONBOARDING_COMPLETED] ?: false
    }


    val useKg: Flow<Boolean> = dataStore.data.map { prefs ->
        prefs[Keys.USE_KG] ?: true
    }

    // ---- Yazma ----

    suspend fun setOnboardingCompleted(completed: Boolean) {
        dataStore.edit { prefs -> prefs[Keys.ONBOARDING_COMPLETED] = completed }
    }

    suspend fun setUseKg(useKg: Boolean) {
        dataStore.edit { prefs -> prefs[Keys.USE_KG] = useKg }
    }


    suspend fun clear() {
        dataStore.edit { prefs -> prefs.clear() }
    }
}