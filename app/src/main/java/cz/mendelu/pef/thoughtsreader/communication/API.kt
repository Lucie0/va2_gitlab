package cz.mendelu.pef.thoughtsreader.communication

import cz.mendelu.pef.thoughtsreader.model.api.MyResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

// @GET("pet/findByStatus") // zbytek url cesty, ale bez parametru na konci
//    suspend fun findByStatus(
//        @Query("status") status: String
//    ): Response<List<Pet>> // vraci seznam mazlicku

interface API {

    @GET("json") //?location=49.1951,16.6068&radius=2500&keyword=flower,garden&key=AIzaSyDEAPIcxeoyw46WsU7S4he4JYgETAn_UHo")
    suspend fun getNearbySearchByKeyword(
        @Query("location") location: String,
        @Query("radius") radius: Int = 2500,
        @Query("keyword") keyword: String,
        @Query("key") key: String = "AIzaSyDEAPIcxeoyw46WsU7S4he4JYgETAn_UHo"):
            Response<MyResponse>

}