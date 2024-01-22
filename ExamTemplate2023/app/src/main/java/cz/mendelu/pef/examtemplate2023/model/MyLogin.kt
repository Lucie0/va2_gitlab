package cz.mendelu.pef.examtemplate2023.model

import com.squareup.moshi.JsonClass


//"login":{
    ////    "uuid":"03494dee-7789-41f5-a1ed-4766820fa290",
////    "username":"ticklishfish501",
////    "password":"turkey50",
////    "salt":"CILf0uig",
////    "md5":"7c47eaf23086d34b8231c88e3523bbde",
////    "sha1":"3034c34a15b0c8b6992df24a6d9d76d8d305d8bd",
////    "sha256":"d3ace9979473f60a24ddad6d1f31f4429992e7e34ad80c4b7b2583f1216e6b43"
////        }
@JsonClass(generateAdapter = true)
data class MyLogin(
    var uuid: String?,
    var username: String?,
    var password: String?,
    var salt: String?,
    var md5: String?,
    var sha1: String?,
    var sha256: String?,

)