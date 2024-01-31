package cz.mendelu.pef.thoughtsreader.database

import cz.mendelu.pef.thoughtsreader.model.db.Label
import cz.mendelu.pef.thoughtsreader.model.db.Place
import kotlinx.coroutines.flow.Flow

class ThoughtsReaderRepositoryImpl(private val dao: ThoughtsReaderDao) : IThoughtsReaderRepository {
    override fun getAllLabels(): Flow<List<Label>> {
        return dao.getAllLabels()
    }

    override fun getAllPlaces(): Flow<List<Place>> {
        return dao.getAllPlaces()
    }

    override suspend fun insertPlace(item: Place): Long {
        return dao.insertPlace(item)
    }

    override suspend fun deletePlace(item: Place) {
        return dao.deletePlace(item)
    }

    override suspend fun findPlace(item: Place): Place? {
        return dao.findPlace(item.name, item.vicinity)
    }
}
