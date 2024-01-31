package cz.mendelu.pef.thoughtsreader.model.api

import com.squareup.moshi.JsonClass
import java.io.Serializable


@JsonClass(generateAdapter = true)
data class Geometry(
    var location: Location?,
    var viewPort: MyViewPort?
): Serializable

//{
//            "location" :
//            {
//               "lat" : 49.1934367,
//               "lng" : 16.6118221
//            },
//            "viewport" :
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
//         },