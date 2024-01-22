package cz.mendelu.pef.examtemplate2023.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MyPicture(
    var large: String?,
    var medium: String?,
    var thumbnail: String?,

)