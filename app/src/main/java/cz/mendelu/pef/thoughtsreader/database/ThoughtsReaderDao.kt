package cz.mendelu.pef.thoughtsreader.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import cz.mendelu.pef.thoughtsreader.model.db.Label
import cz.mendelu.pef.thoughtsreader.model.db.Place
import kotlinx.coroutines.flow.Flow

@Dao
interface ThoughtsReaderDao {
    @Query("SELECT * FROM labels ORDER BY name")
    fun getAllLabels(): Flow<List<Label>>

    @Query("SELECT * FROM places ORDER BY name")
    fun getAllPlaces(): Flow<List<Place>>

    @Insert
    suspend fun insertPlace(item: Place): Long

    @Delete
    suspend fun deletePlace(item: Place)

    @Query("SELECT * FROM places WHERE name = :name AND vicinity = :vicinity LIMIT 1")
    suspend fun findPlace(name: String, vicinity: String): Place?

}
