package cz.mendelu.pef.examtemplate2023.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import java.io.Serializable

//  {"country_id":"CH","probability":0.071},
@JsonClass(generateAdapter = true)
data class Country(
    @Json(name = "country_id")
    var countryId: String?,
    var probability: Float?
): Serializable