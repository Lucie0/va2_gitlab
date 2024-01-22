package cz.mendelu.pef.examtemplate2023.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MyDob(
    var date: String?,
    var age: String?
)
//"date":"1968-09-27T02:07:47.756Z","age":55