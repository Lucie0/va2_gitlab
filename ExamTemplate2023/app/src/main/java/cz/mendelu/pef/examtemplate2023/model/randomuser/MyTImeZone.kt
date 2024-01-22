package cz.mendelu.pef.examtemplate2023.model.randomuser

import com.squareup.moshi.JsonClass
//"offset":"+3:30","description":"Tehran"
@JsonClass(generateAdapter = true)
data class MyTImeZone(
    var offset: String?,
    var description: String?
)