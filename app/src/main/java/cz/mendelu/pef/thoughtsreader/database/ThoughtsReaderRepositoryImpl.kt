package cz.mendelu.pef.thoughtsreader.database

import cz.mendelu.pef.thoughtsreader.model.Label
import kotlinx.coroutines.flow.Flow

class ThoughtsReaderRepositoryImpl(private val dao: ThoughtsReaderDao) : IThoughtsReaderRepository {
    override fun getAllLabels(): Flow<List<Label>> {
        return dao.getAllLabels()
    }
}
