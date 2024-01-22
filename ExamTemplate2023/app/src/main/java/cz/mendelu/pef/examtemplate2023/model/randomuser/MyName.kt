package cz.mendelu.pef.examtemplate2023.model.randomuser

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MyName(
    //"title":"Miss","first":"Alisa","last":"Kallio"}
    var title:String?,
    var first:String?,
    var last:String?,
)