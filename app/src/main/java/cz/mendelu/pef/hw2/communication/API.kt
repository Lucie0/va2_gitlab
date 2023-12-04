package cz.mendelu.pef.hw2.communication

import cz.mendelu.pef.hw2.database.Line
import cz.mendelu.pef.hw2.database.Restaurant
import retrofit2.Response
import retrofit2.http.GET

interface API {

    @GET("restaurants") // zbytek url cesty, ale bez parametru na konci
    suspend fun getAllRestaurants(): Response<List<Restaurant>>

    @GET("brno")
    suspend fun getBounds(): Response<List<Line>>

}