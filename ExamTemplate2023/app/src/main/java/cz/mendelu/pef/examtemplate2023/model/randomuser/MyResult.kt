package cz.mendelu.pef.examtemplate2023.model.randomuser

import com.squareup.moshi.JsonClass
import cz.mendelu.pef.examtemplate2023.model.MyDob
import cz.mendelu.pef.examtemplate2023.model.MyId
import cz.mendelu.pef.examtemplate2023.model.MyLogin
import cz.mendelu.pef.examtemplate2023.model.MyPicture


@JsonClass(generateAdapter = true)
data class MyResult(
    var gender: String?,
    var name: MyName?,
    var location: MyLocation?,
    var city: String?,
    var state: String?,
    var country: String?,
    var postcode: Long?,
    var coordinates: MyCoordinate?,
    var timezone: MyTImeZone?,
    var email: String?,
    var login: MyLogin?,

    var dob: MyDob?,
    var registered: MyDob?,
    var phone: String?,
    var id: MyId?,
    var picture: MyPicture?,
    var nat: String?

    )



////"picture":{
////    "large":"https://randomuser.me/api/portraits/women/48.jpg",
////    "medium":"https://randomuser.me/api/portraits/med/women/48.jpg",
////    "thumbnail":"https://randomuser.me/api/portraits/thumb/women/48.jpg"
////          },"nat":"FI"
////}