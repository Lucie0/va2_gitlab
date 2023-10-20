package cz.mendelu.pef.petstore.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import java.io.Serializable

//{
//    "id": 9223372036854594000,
//    "category": {
//      "id": 0,
//      "name": "string"
//    },
//    "name": "fish",
//    "photoUrls": [
//      "string"
//    ],
//    "tags": [
//      {
//        "id": 0,
//        "name": "string"
//      }
//    ],
//    "status": "available" //, "pending", "sold"
//  }

@JsonClass(generateAdapter = true) // ze se bude tato trida serializovat
data class Pet(
    var id: Long?, // null kvuli nejistote a neznalosti api -- nedostatecna dokumentace
    @Json(name = "category")
    var category: Category?,
    var name: String?,
    var photoUrls: List<String>?,
    var tags: List<Tag>?,
    var status: String?
) : Serializable