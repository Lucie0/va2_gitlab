package cz.mendelu.pef.examtemplate2023.model.randomuser

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MyCoordinate(
    var latitude: Double?,
    var longitude: Double?,
)