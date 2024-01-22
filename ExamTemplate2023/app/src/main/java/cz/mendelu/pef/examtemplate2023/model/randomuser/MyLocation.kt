package cz.mendelu.pef.examtemplate2023.model.randomuser

import com.squareup.moshi.JsonClass

//{"street":{
//////    "number":2545,
//////    "name":"Suvantokatu"
//////          },

@JsonClass(generateAdapter = true)
data class MyLocation(
    var street: Street?
)