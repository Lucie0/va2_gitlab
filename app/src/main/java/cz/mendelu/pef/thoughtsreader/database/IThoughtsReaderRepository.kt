package cz.mendelu.pef.thoughtsreader.database

import cz.mendelu.pef.thoughtsreader.model.Label
import kotlinx.coroutines.flow.Flow

interface IThoughtsReaderRepository {
    fun getAllLabels(): Flow<List<Label>>
}
