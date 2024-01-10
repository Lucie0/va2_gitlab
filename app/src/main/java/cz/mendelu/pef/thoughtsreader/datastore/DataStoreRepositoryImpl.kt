package cz.mendelu.pef.thoughtsreader.datastore

import android.content.Context
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import dagger.Provides
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class DataStoreRepositoryImpl @Inject constructor(
    private val context: Context
) : IDataStoreRepository {

    override suspend fun setLabels(string: String) {
        val preferencesKey = stringPreferencesKey(DataStoreConstants.LABELS)
        context.dataStore.edit { preferences ->
            preferences[preferencesKey] = string
        }
    }

    override suspend fun getLabels(): Flow<String> {
        val preferencesKey = stringPreferencesKey(DataStoreConstants.LABELS)
        return context.dataStore.data.map {preferences ->
            preferences[preferencesKey] ?: ""
        }
    }

    override suspend fun emptyLabels() {
        val preferencesKey = stringPreferencesKey(DataStoreConstants.LABELS)
        context.dataStore.edit { preferences ->
            preferences[preferencesKey] = ""
        }
    }


}
