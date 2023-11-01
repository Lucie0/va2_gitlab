package cz.mendelu.pef.examtemplate2023.model

import com.squareup.moshi.Json

data class Joke(
    var categories: Array<String>?,
    //List<Category>?,

    @Json(name = "created_at")
    var createdAt: String?,

    @Json(name = "icon_url")
    var iconUrl: String?,

    var id: String?,

    @Json(name = "updated_at")
    var updatedAt: String?,
    var url: String?,
    var value: String?

)