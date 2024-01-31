package cz.mendelu.pef.thoughtsreader.mock

import cz.mendelu.pef.thoughtsreader.communication.API
import cz.mendelu.pef.thoughtsreader.model.api.Geometry
import cz.mendelu.pef.thoughtsreader.model.api.Location
import cz.mendelu.pef.thoughtsreader.model.api.MyResponse
import cz.mendelu.pef.thoughtsreader.model.api.MyResult
import retrofit2.Response

object ServerMock: API {

    enum class Categories {
        Dog,
        Cat,
        Monkey,
        MiniPig,
        Hamster,
        Hedgehog,
        Fish
    }

    //{
    // "html_attributions" : [],
    // "next_page_token" : "AWU5eFh03vWNLY1_7Ny72IEB19FsgX5xKA4fRzMxn0wYxTUeMpANTmiUB5igdRs0bAdRMFvPtMDOaHlPCCqQ67iRam0GNJU7z5DjSGtR0QK3rKWBsny7uaxqarjIEyDsnWpvNkDV-BAx01UYpQeQUBqRbU_zDsJ_WVjdWqzTUYJHDmy3ZlPevKqY3r8zh8KME1kbgFcaLWVevQfRzIUilSwgxs-IIcsc_cCY_Z4x00a5OrTmbFRFGqB8daRnIZ_7q1vKKlC5wx2yycilegKFGPnZQVZJYf9qsCDAgX1h8Iy1NLm8tCelWXE2no-fQ_7rqO9QEIBfhMTPZN2-hpUWIswqXyLc984djXVzbKhXzB40mtTgHJWLNFSD3qQc0ft0BT9Asj4CYy25BowX_YjyIoRDXWtPUM1Zhdae280a4TrUvWXXtbLkO4c",
    // "results" :
    // [
    // {
    // "business_status" : "OPERATIONAL",
    // "geometry" :
    // {
    // "location" :
    // {
    // "lat" : 49.2127542,
    // "lng" : 16.5938789
    // },
    // "viewport" :
    // {
    // "northeast" :
    // {
    // "lat" : 49.21410317989272,
    // "lng" : 16.59522917989272
    // },
    // "southwest" :
    // {
    // "lat" : 49.21140352010728,
    // "lng" : 16.59252952010728
    // }
    // }
    // },
    // "icon" : "https://maps.gstatic.com/…png",
    // "icon_background_color" : "#FF9E67",
    // "icon_mask_base_uri" : "https://maps.gstatic.com/…let",
    // "name" : "Restaurace Šelepka",
    // "opening_hours" :
    // {
    // "open_now" : true
    // },
    // "photos" :
    // [
    // {
    // "height" : 1280,
    // "html_attributions" :
    // [
    // "\u003ca href=\"https://maps.google.com/…3eA Google User\u003c/a\u003e"
    // ],
    // "photo_reference" : "AWU5eFhAxbpmhV_Z-FH0NcgQRmWJnPg2twNaUX-dNmgEW9HDLaXR3FkRwCRFXmRHqb4Xpr8B4mODL7kyiUXI3GzxvZ1zd6MpzgMgae3w0Lj3yElxj_2sfk3F-QHQmqm_Zgd269TNL5UUtQ1MA69w9QxAPUEH4XhFUDOgQyvlvYYMLmH0Boz1",
    // "width" : 1920
    // }
    // ],
    // "place_id" : "ChIJzzamihSUEkcRF7z72Sop0MU",
    // "plus_code" :
    // {
    // "compound_code" : "6H7V+3H Brno-Královo Pole",
    // "global_code" : "8FXR6H7V+3H"
    // },
    // "price_level" : 2,
    // "rating" : 4,
    // "reference" : "ChIJzzamihSUEkcRF7z72Sop0MU",
    // "scope" : "GOOGLE",
    // "types" :
    // [
    // "restaurant",
    // "meal_delivery",
    // "food",
    // "point_of_interest",
    // "establishment"
    // ],
    // "user_ratings_total" : 1813,
    // "vicinity" : "Šelepova 543/1, Brno-Královo Pole"
    // },


    private fun mockMyResponse(countOfResults: Int): MyResponse {
        var list = listOf<MyResult>()
//        for (i in 1..countOfResults) {
//
//        }
        if (countOfResults <= 1) list.plus(result1)
        if (countOfResults <= 2) list.plus(result2)
        if (countOfResults <= 3) list.plus(result3)

        return MyResponse(null, results = list, "OK" )
    }

    private val result1 = MyResult(
        businessStatus = "OPERATIONAL",
        geometry = Geometry(
            location = Location(
                49.2127542,
                16.5938789
            ),
            viewPort = null,
        ),
        icon = null,
        iconBackGroundColor = null,
        iconMaskBaseUri = null,
        name = "Restaurace Šelepka",
        openingHours = null,
        photos= null,
        placeId = null,
        plusCode = null,
        rating = null,
        reference = null,
        scope = null,
        types = listOf("restaurant","meal_delivery","food","point_of_interest","establishment"),
        userRatingsTotal = null,
        vicinity = "Šelepova 543/1, Brno-Královo Pole"
    )

    private val result2 = MyResult(
        businessStatus = "OPERATIONAL",
        geometry = Geometry(
            location = Location(49.1376636,16.6330305),
            viewPort = null,
        ),
        icon = null,
        iconBackGroundColor = null,
        iconMaskBaseUri = null,
        name = "WraP ‘n Roll",
        openingHours = null,
        photos= null,
        placeId = null,
        plusCode = null,
        rating = null,
        reference = null,
        scope = null,
        types = listOf(
            "restaurant",
            "food",
            "point_of_interest",
            "establishment"
        ),
        userRatingsTotal = null,
        vicinity = "Modřice"
    )

    private val result3 = MyResult(
        businessStatus = "OPERATIONAL",
        geometry = Geometry(
            location = Location(49.2062154, 16.6024572),
            viewPort = null,
        ),
        icon = null,
        iconBackGroundColor = null,
        iconMaskBaseUri = null,
        name = "Zô - pivo, káva a vietnamské jídlo",
        openingHours = null,
        photos= null,
        placeId = null,
        plusCode = null,
        rating = null,
        reference = null,
        scope = null,
        types = listOf(
            "restaurant",
            "food",
    "point_of_interest",
    "establishment"
        ),
        userRatingsTotal = null,
        vicinity =  "Bayerova 580/10, Brno-střed-Veveří"
    )


    val response = mockMyResponse(3)
    override suspend fun getNearbySearchByKeyword(
        location: String,
        radius: Int,
        keyword: String,
        key: String
    ): Response<MyResponse> {
        return Response.success(response)
    }
//    val all = listOf(
//        result1,
//        result1,
//        result2,
//        result2,
//        result3,
//        result3
//    )
}