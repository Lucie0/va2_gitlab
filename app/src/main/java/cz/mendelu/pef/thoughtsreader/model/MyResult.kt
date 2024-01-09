package cz.mendelu.pef.thoughtsreader.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import java.io.Serializable

@JsonClass(generateAdapter = true)
data class MyResult(

    @Json(name = "business_status")
    var businessStatus: String?,

    var geometry: Geometry?,
    var icon: String?,
    @Json(name = "icon_background_color")
    var iconBackGroundColor: String?,

    @Json(name = "icon_mask_base_uri")
    var iconMaskBaseUri: String?,

    var name: String?,
    var openingHours: OpeningHours?,
    var photos: ArrayList<Photo?>?,

    @Json(name = "place_id")
    var placeId: String?,

    @Json(name = "plus_code")
    var plusCode: PlusCode?,

    var rating: Float?,
    var reference: String?,
    var scope: String?,
    var types: ArrayList<String?>?,

    @Json(name = "user_ratings_total")
    var userRatingsTotal: Int?,

    var vicinity: String?



): Serializable

//   [
//      {
//         "business_status" : "OPERATIONAL",
//         "geometry" :
//         {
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
//         "icon" : "https://maps.gstatic.com/mapfiles/place_api/icons/v1/png_71/shopping-71.png",
//         "icon_background_color" : "#4B96F3",
//         "icon_mask_base_uri" : "https://maps.gstatic.com/mapfiles/place_api/icons/v2/shopping_pinlet",
//         "name" : "Květinářství GALERIE Brno",
//         "opening_hours" :
//         {
//            "open_now" : true
//         },
//         "photos" :
//         [
//            {
//               "height" : 2822,
//               "html_attributions" :
//               [
//                  "\u003ca href=\"https://maps.google.com/maps/contrib/111593073958626928879\"\u003eA Google User\u003c/a\u003e"
//               ],
//               "photo_reference" : "AWU5eFine_YQp2OSJaYw7g0DFea7NIt-_qk19coAAMguVLH_UxMmLnu-XSb_z283d94B1-ETJq-utkBLOURduHpQmi05Eaa3xkfqqV8VQgElLnqtEc6j256SGCWl7RSqLh9YWlf9q8rqkR2nOUpTYG3JOfIBJXUOqbhvz4J-I_ydRQfYJGGT",
//               "width" : 3763
//            }
//         ],

//         "place_id" : "ChIJ7w4U3mOVEkcRT1ltgWlmK-k",
//         "plus_code" :
//         {
//            "compound_code" : "5JV6+9P Brno-střed",
//            "global_code" : "8FXR5JV6+9P"
//         },
//         "rating" : 4.7,
//         "reference" : "ChIJ7w4U3mOVEkcRT1ltgWlmK-k",
//         "scope" : "GOOGLE",
//         "types" :
//         [
//            "florist",
//            "store",
//            "point_of_interest",
//            "establishment"
//         ],
//         "user_ratings_total" : 187,
//         "vicinity" : "Josefská 516/1, Brno-střed"
//      }
//   ]