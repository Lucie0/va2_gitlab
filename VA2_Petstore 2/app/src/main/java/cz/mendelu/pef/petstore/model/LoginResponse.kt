package cz.mendelu.pef.petstore.model

import com.squareup.moshi.JsonClass


/*
{
  "code": 200,
  "type": "unknown",
  "message": "logged in user session:1696406660601"
}
 */
@JsonClass(generateAdapter = true)
data class LoginResponse (
    var code: Int?,
    var type: String?,
    var message: String?
)
