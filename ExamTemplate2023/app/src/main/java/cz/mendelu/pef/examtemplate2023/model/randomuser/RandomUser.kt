package cz.mendelu.pef.examtemplate2023.model.randomuser

import com.squareup.moshi.JsonClass

//{
// "results":
//  [
//      {"gender":"female",
//        "name": {"title":"Miss","first":"Alisa","last":"Kallio"},
//        "location":{"street":{
//                  "number":2545,
//                      "name":"Suvantokatu" },
//          "city":"Tyrnävä",
//           "state":"Tavastia Proper",
//           "country":"Finland",
//       "postcode":52404,
//      "coordinates":{
//       "latitude":"-22.9980","longitude":"12.0681"
//                  },
//       "timezone":{
//      "offset":"+3:30","description":"Tehran"
//       }
//      },

// todo odtud
//"email":"alisa.kallio@example.com",
//"login":{
//    "uuid":"03494dee-7789-41f5-a1ed-4766820fa290",
//    "username":"ticklishfish501",
//    "password":"turkey50",
//    "salt":"CILf0uig",
//    "md5":"7c47eaf23086d34b8231c88e3523bbde",
//    "sha1":"3034c34a15b0c8b6992df24a6d9d76d8d305d8bd",
//    "sha256":"d3ace9979473f60a24ddad6d1f31f4429992e7e34ad80c4b7b2583f1216e6b43"
//        },"dob":{
//    "date":"1968-09-27T02:07:47.756Z","age":55
//                },"registered":{
//    "date":"2010-07-31T02:43:05.405Z","age":13
//                               },
//"phone":"03-096-150","cell":"041-504-61-38",
//"id":{
//    "name":"HETU","value":"NaNNA752undefined"
//     },
//"picture":{
//    "large":"https://randomuser.me/api/portraits/women/48.jpg",
//    "medium":"https://randomuser.me/api/portraits/med/women/48.jpg",
//    "thumbnail":"https://randomuser.me/api/portraits/thumb/women/48.jpg"
//          },"nat":"FI"
//}
//],
//"info":{
//    "seed":"d47e6f50b8c929de","results":1,"page":1,"version":"1.4"
//}
//}
@JsonClass(generateAdapter = true)
data class RandomUser(
    var results: List<MyResult>
)