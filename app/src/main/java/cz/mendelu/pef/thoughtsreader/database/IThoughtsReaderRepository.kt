package cz.mendelu.pef.thoughtsreader.database

import cz.mendelu.pef.thoughtsreader.model.db.Label
import cz.mendelu.pef.thoughtsreader.model.db.Place
import kotlinx.coroutines.flow.Flow

interface IThoughtsReaderRepository {
    fun getAllLabels(): Flow<List<Label>>

    fun getAllPlaces(): Flow<List<Place>>
    suspend fun insertPlace(item: Place): Long
    suspend fun deletePlace(item: Place)
    suspend fun findPlace(item: Place): Place?
}
