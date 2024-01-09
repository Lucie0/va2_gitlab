package cz.mendelu.pef.thoughtsreader.communication

import cz.mendelu.pef.thoughtsreader.architecture.CommunicationResult
import cz.mendelu.pef.thoughtsreader.model.MyResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RemoteRepositoryImpl
    @Inject constructor(private val api: API) : IRemoteRepository {
    override suspend fun getNearbySearchByKeyword(
        latitude: Double,
        longitude: Double,
        keyword: String
    ): CommunicationResult<MyResponse> {
        return processResponse(
            withContext(Dispatchers.IO) {
                api.getNearbySearchByKeyword(
                    location = fromLatLngToLoc(latitude, longitude),
                    keyword = keyword
                )
            }
        )
    }

    override suspend fun getNearbySearchByKeywords(
        latitude: Double,
        longitude: Double,
        keyword: List<String>
    ): CommunicationResult<MyResponse> {
        TODO("Not yet implemented")
    }

    private fun fromLatLngToLoc(latitude: Double, longitude: Double): String {
        return "$latitude,$longitude"
    }


}