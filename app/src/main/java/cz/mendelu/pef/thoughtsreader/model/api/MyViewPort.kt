package cz.mendelu.pef.thoughtsreader.model.api

import com.squareup.moshi.JsonClass
import java.io.Serializable

//"viewport" :
//            {
//               "northeast" :
//               {
//                  "lat" : 49.19477977989272,
//                  "lng" : 16.61314462989272
//               },
//               "southwest" :
//               {
//                  "lat" : 49.19208012010727,
//                  "lng" : 16.61044497010727
//               }
//            }
@JsonClass(generateAdapter = true)
data class MyViewPort(
    var northeast: Location?,
    var southwest: Location?
): Serializable