package cz.mendelu.pef.examtemplate2023.model

import com.squareup.moshi.JsonClass
import java.io.Serializable

@JsonClass(generateAdapter = true) // ze se bude tato trida serializovat
data class Nationalize(
    var count: Int?,
//    @Json(name = "category")
    var name: String?,
    var country: List<Country>?
): Serializable
//{
// "count":6636,
// "name":"test",
// "country":
// [
//  {"country_id":"CH","probability":0.071},
//  {"country_id":"BE","probability":0.054},
//  {"country_id":"AT","probability":0.053},
//  {"country_id":"RU","probability":0.052},
//  {"country_id":"NL","probability":0.048}
//  ]
//}