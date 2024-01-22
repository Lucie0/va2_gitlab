package cz.mendelu.pef.examtemplate2023.model.randomuser

import com.squareup.moshi.JsonClass
//{
////////    "number":2545,
////////    "name":"Suvantokatu"
////////          }
@JsonClass(generateAdapter = true)
data class Street(
    var number: Long?,
    var name: String?

)