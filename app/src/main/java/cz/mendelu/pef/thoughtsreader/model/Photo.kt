package cz.mendelu.pef.thoughtsreader.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import java.io.Serializable

//{
    //               "height" : 2822,
//               "html_attributions" :
//               [
//                  "\u003ca href=\"https://maps.google.com/maps/contrib/111593073958626928879\"\u003eA Google User\u003c/a\u003e"
//               ],
//               "photo_reference" : "AWU5eFine_YQp2OSJaYw7g0DFea7NIt-_qk19coAAMguVLH_UxMmLnu-XSb_z283d94B1-ETJq-utkBLOURduHpQmi05Eaa3xkfqqV8VQgElLnqtEc6j256SGCWl7RSqLh9YWlf9q8rqkR2nOUpTYG3JOfIBJXUOqbhvz4J-I_ydRQfYJGGT",
//               "width" : 3763
//            }
@JsonClass(generateAdapter = true)
data class Photo(
    var height: Int?,

    @Json(name = "html_attributions")
    var htmlAttributions: ArrayList<String?>?,

    @Json(name = "photo_reference")
    var photoReference: String?,

    var width: Int?
): Serializable