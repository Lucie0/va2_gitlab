package cz.mendelu.pef.petstore.model

import com.squareup.moshi.JsonClass

//{
//        "id": 0,
//        "name": "string"
//    }

@JsonClass(generateAdapter = true)
data class Tag(
    var id: Long?,
    var name: String?
)
