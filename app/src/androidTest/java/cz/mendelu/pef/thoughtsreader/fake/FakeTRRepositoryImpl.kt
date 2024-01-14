package cz.mendelu.pef.thoughtsreader.fake

import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.mock.DatabaseMock
import cz.mendelu.pef.thoughtsreader.model.Label
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class FakeTRRepositoryImpl @Inject constructor() : IThoughtsReaderRepository {
    override fun getAllLabels(): Flow<List<Label>> {
        return flowOf(DatabaseMock.all)
    }

}