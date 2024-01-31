package cz.mendelu.pef.thoughtsreader.fake

import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.mock.DatabaseMock
import cz.mendelu.pef.thoughtsreader.model.db.Label
import cz.mendelu.pef.thoughtsreader.model.db.Place
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FakeTRRepositoryImpl @Inject constructor() : IThoughtsReaderRepository {
    override fun getAllLabels(): Flow<List<Label>> {
        val db = DatabaseMock()
        return db.getAllLabels()
    }

    override fun getAllPlaces(): Flow<List<Place>> {
        TODO("Not yet implemented")
    }

    override suspend fun insertPlace(item: Place): Long {
        TODO("Not yet implemented")
    }

    override suspend fun deletePlace(item: Place) {
        TODO("Not yet implemented")
    }

}