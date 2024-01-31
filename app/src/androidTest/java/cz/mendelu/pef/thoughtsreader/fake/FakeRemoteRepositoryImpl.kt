package cz.mendelu.pef.thoughtsreader.fake

import cz.mendelu.pef.thoughtsreader.architecture.CommunicationResult
import cz.mendelu.pef.thoughtsreader.communication.IRemoteRepository
import cz.mendelu.pef.thoughtsreader.mock.ServerMock
import cz.mendelu.pef.thoughtsreader.model.api.MyResponse
import javax.inject.Inject

class FakeRemoteRepositoryImpl @Inject constructor() : IRemoteRepository {

    override suspend fun getNearbySearchByKeyword(
        latitude: Double,
        longitude: Double,
        keyword: String
    ): CommunicationResult<MyResponse> {
        return CommunicationResult.Success(
            ServerMock.response
        )
    }
}