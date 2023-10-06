package cz.mendelu.pef.petstore.communication.user

import cz.mendelu.pef.petstore.model.LoginResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface LoginResponsesAPI {

    @GET("user/login")
    suspend fun login(
        @Query("username") username: String,
        @Query("password") password: String
    ): Response<LoginResponse>

}


//interface PetsAPI {
//
//    @GET("pet/findByStatus") // zbytek url cesty, ale bez parametru na konci
//    suspend fun findByStatus(
//        @Query("status") status: String
//    ): Response<List<Pet>> // vraci seznam mazlicku
//
//}