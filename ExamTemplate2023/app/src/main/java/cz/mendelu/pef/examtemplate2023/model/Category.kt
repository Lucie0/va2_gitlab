package cz.mendelu.pef.examtemplate2023.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Category(
//    var id: Long?,
    var category: String?
)
