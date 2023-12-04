package cz.mendelu.pef.hw2.communication

import cz.mendelu.pef.hw2.architecture.CommunicationResult
import cz.mendelu.pef.hw2.communication.API
import cz.mendelu.pef.hw2.communication.IRemoteRepository
import cz.mendelu.pef.hw2.database.Line
import cz.mendelu.pef.hw2.database.Restaurant
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RemoteRepositoryImpl
    @Inject constructor(private val api: API)
    : IRemoteRepository {

    override suspend fun getAllRestaurants(): CommunicationResult<List<Restaurant>> {
        return processResponse(
            withContext(Dispatchers.IO) { // zpracovani bude bezet na vlakne pro zbracovani veci na pozadi -- DB, ....
                api.getAllRestaurants()
            }
        )
    }

    override suspend fun getBounds(): CommunicationResult<List<Line>> {
        return processResponse(
            withContext(Dispatchers.IO) {
                api.getBounds()
            }
        )
    }

}