package cz.mendelu.pef.thoughtsreader.communication

import cz.mendelu.pef.thoughtsreader.architecture.CommunicationResult
import cz.mendelu.pef.thoughtsreader.architecture.IBaseRemoteRepository
import cz.mendelu.pef.thoughtsreader.model.api.MyResponse

// https://maps.googleapis.com/maps/api/place/nearbysearch/json
// ?location=49.1951,16.6068&radius=2500&keyword=flower,garden&key=AIzaSyDEAPIcxeoyw46WsU7S4he4JYgETAn_UHo

//     suspend fun findByStatus(status: String): CommunicationResult<List<Pet>>

interface IRemoteRepository : IBaseRemoteRepository {

    suspend fun getNearbySearchByKeyword(latitude: Double, longitude: Double, keyword: String): CommunicationResult<MyResponse>

//    suspend fun getNearbySearchByKeywords(latitude: Double, longitude: Double, keyword: List<String>): CommunicationResult<MyResponse>

}