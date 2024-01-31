package cz.mendelu.pef.thoughtsreader.model.api

import com.squareup.moshi.JsonClass
import java.io.Serializable


//{
////               "lat" : 49.1934367,
////               "lng" : 16.6118221
////            }
@JsonClass(generateAdapter = true)
data class Location(
    var lat: Double?,
    var lng: Double?
): Serializable