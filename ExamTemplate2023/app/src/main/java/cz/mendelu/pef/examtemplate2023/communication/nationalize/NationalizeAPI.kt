package cz.mendelu.pef.examtemplate2023.communication.nationalize

import cz.mendelu.pef.examtemplate2023.model.Agify
import cz.mendelu.pef.examtemplate2023.model.Nationalize
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query


//https://akela.mendelu.cz/~xlanda/va2_221/country.json
interface NationalizeAPI {
    @GET("~xlanda/va2_221/country.json")
    suspend fun getNationality() : Response<Nationalize>
//    suspend fun getNationality(@Query("name") name: String) : Response<Nationalize>
}

//@GET("json") //?location=49.1951,16.6068&radius=2500&keyword=flower,garden&key=AIzaSyDEAPIcxeoyw46WsU7S4he4JYgETAn_UHo")
//    suspend fun getNearbySearchByKeyword(
//        @Query("location") location: String,
//        @Query("radius") radius: Int = 2500,
//        @Query("keyword") keyword: String,
//        @Query("key") key: String = "AIzaSyDEAPIcxeoyw46WsU7S4he4JYgETAn_UHo"):
//            Response<MyResponse>
//
//}