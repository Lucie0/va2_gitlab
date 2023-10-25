package cz.mendelu.pef.petstore.communication.pets

import cz.mendelu.pef.petstore.model.Pet
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface PetsAPI {

    @GET("pet/findByStatus") // zbytek url cesty, ale bez parametru na konci
    suspend fun findByStatus(
        @Query("status") status: String
    ): Response<List<Pet>> // vraci seznam mazlicku

    @GET("pet/{id}")
    suspend fun getPetById(
        @Path("id")
        id: Long
    ): Response<Pet>

    @POST("pet")
    suspend fun addPet(
        @Body pet: Pet
    ): Response<Void>

    @DELETE("pet/{id}")
    suspend fun deletePet(
        @Path("id") id: Long
    ): Response<Void>
}