package cz.mendelu.pef.examtemplate2023.communication.agify

import cz.mendelu.pef.examtemplate2023.model.Agify
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
//https://petstore.swagger.io/v2/ pet/findByStatus?status=sold
//https://api.agify. io/ ?name=text

//https://akela.mendelu.cz/~xlanda/va2_221/country.json
interface AgifyAPI {

    @GET("~xlanda/va2_221/age.json")
    suspend fun getAge() : Response<Agify>
//    suspend fun getAge(@Query("name") name: String) : Response<Agify>
}

