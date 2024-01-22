package cz.mendelu.pef.examtemplate2023.model

import com.squareup.moshi.JsonClass
import java.io.Serializable

//{"count":28,"name":"text","age":47}
@JsonClass(generateAdapter = true)
data class Agify(
    var count: Int?,
//    @Json(name = "category")
    var name: String?,
    var age: Int?
): Serializable
