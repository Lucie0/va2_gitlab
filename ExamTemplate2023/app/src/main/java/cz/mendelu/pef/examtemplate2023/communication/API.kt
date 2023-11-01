package cz.mendelu.pef.examtemplate2023.communication

import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.model.Category
import cz.mendelu.pef.examtemplate2023.model.Joke
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface API {

    // zikani seznamu kategorii
    @GET("categories")
    suspend fun categories() : Response<Array<Category>>

    // ziskani vtipu na zaklade kategorie
    @GET("random")
    suspend fun randomWithCategory(
        @Query("category") category: String
    ) : Response<Joke>

}