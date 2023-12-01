package cz.mendelu.pef.thoughtsreader.database

import androidx.room.Dao
import androidx.room.Query
import cz.mendelu.pef.thoughtsreader.model.Label
import kotlinx.coroutines.flow.Flow

@Dao
interface ThoughtsReaderDao {
    @Query("SELECT * FROM labels")
    fun getAllLabels(): Flow<List<Label>>
}
