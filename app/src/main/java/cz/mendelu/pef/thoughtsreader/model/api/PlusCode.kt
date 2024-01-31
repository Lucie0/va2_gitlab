package cz.mendelu.pef.thoughtsreader.model.api

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import java.io.Serializable

//"plus_code" :
//         {
//            "compound_code" : "5JV6+9P Brno-střed",
//            "global_code" : "8FXR5JV6+9P"
//         }

@JsonClass(generateAdapter = true)
data class PlusCode(
    @Json(name = "compound_code")
    var compoundCode: String?,

    @Json(name = "global_code")
    var globalCode: String?
): Serializable