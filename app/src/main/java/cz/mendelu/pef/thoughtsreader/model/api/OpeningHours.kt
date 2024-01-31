package cz.mendelu.pef.thoughtsreader.model.api

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import java.io.Serializable

// //         "opening_hours" :
////         {
////            "open_now" : true
////         }


@JsonClass(generateAdapter = true)
data class OpeningHours(
    @Json(name = "opening_hours")
    var openNow: Boolean
): Serializable