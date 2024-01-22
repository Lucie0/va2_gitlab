package cz.mendelu.pef.examtemplate2023.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MyId(
    var name: String?,
    var value: String?,
)