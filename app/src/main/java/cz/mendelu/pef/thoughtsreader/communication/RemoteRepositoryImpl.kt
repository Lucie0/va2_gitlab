package cz.mendelu.pef.thoughtsreader.communication

import cz.mendelu.pef.thoughtsreader.architecture.CommunicationResult
import cz.mendelu.pef.thoughtsreader.model.MyResponse
import javax.inject.Inject

class RemoteRepositoryImpl
    @Inject constructor(private val api: API) : IRemoteRepository {
    override suspend fun getNearbySearchByKeyword(
        latitude: Double,
        longitude: Double,
        keyword: String
    ): CommunicationResult<MyResponse> {
        TODO("Not yet implemented")
    }

    override suspend fun getNearbySearchByKeywords(
        latitude: Double,
        longitude: Double,
        keyword: List<String>
    ): CommunicationResult<MyResponse> {
        TODO("Not yet implemented")
    }

}