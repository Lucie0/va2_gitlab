package cz.mendelu.pef.hw2.communication

import cz.mendelu.pef.hw2.architecture.CommunicationResult
import cz.mendelu.pef.hw2.architecture.IBaseRemoteRepository
import cz.mendelu.pef.hw2.database.Line
import cz.mendelu.pef.hw2.database.Restaurant

interface IRemoteRepository : IBaseRemoteRepository {
    suspend fun getAllRestaurants(): CommunicationResult<List<Restaurant>>
    suspend fun getBounds(): CommunicationResult<List<Line>>
}
