package cz.mendelu.pef.thoughtsreader.datastore

import kotlinx.coroutines.flow.Flow

interface IDataStoreRepository {

    suspend fun setLabels(string: String)

    suspend fun getLabels(): Flow<String>

    suspend fun emptyLabels()
}
