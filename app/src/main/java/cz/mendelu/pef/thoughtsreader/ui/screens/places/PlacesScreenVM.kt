package cz.mendelu.pef.thoughtsreader.ui.screens.places

import android.annotation.SuppressLint
import android.os.Looper
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.architecture.CommunicationResult
import cz.mendelu.pef.thoughtsreader.communication.RemoteRepositoryImpl
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.model.api.MyResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class PlacesScreenVM @Inject constructor(
    private val remoteRepository: RemoteRepositoryImpl,
): BaseViewModel(), PlacesScreenActions {

    val apiUiState: MutableState<UIState<List<String>, PlacesErrors>> = mutableStateOf(UIState())
    var keyword: String = ""

    var types: MutableState<List<String>> = mutableStateOf(listOf())
//    var types = listOf<String>()

    init {
        //  souradnice z mobilu
        // gettnuti kvuli typum napsanych u jednotlivych mist z API pro vygenerovani moznosti
//        getResponse(49.1951, 16.6068, keyword) //"wetsuit"
    }

    fun getResponse(latitude: Double, longitude: Double, keyword: String) {
        launch {
//            print("*** LAUNCH ")
            val result =
                withContext(Dispatchers.IO) {
                    remoteRepository.getNearbySearchByKeyword(
                        latitude,
                        longitude,
                        keyword
                    ) // parametr, ktery je v ramci api
                }

//            print("*** result")

            when (result) {
                is CommunicationResult.ConnectionError -> {
                    apiUiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = PlacesErrors(R.string.no_internet_connection) // "communication error" resource code
                    )
                }

                is CommunicationResult.Error -> {
                    apiUiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = PlacesErrors(R.string.failed_to_load_the_list) // "exception" resource code
                    )
                }

                is CommunicationResult.Exception -> {
                    apiUiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = PlacesErrors(R.string.unknown_error) // "exception" resource code
                    )
                }

                is CommunicationResult.Success -> {
//                    print("*** SUCCESS")

                    apiUiState.value = UIState(
                        loading = false,
                        data = getMaxTypesFromResponse(result.data),
                        errors = null
                    )

//                    if (!result.data.isNullOrEmpty()) {
//                        // neprazdny list
//                        UIState.value = UIState(
//                            loading = false,
//                            data = result.data,
//                            errors = null
//                        )
//                    } else {
//                        // prazdny list
//                        UIState.value = UIState(
//                            loading = false,
//                            data = null,
//                            errors = ListOfPetsErrors(R.string.empty_list)
//                        )
//                    }
                }
                else -> {}
            }
        }
    }

    private fun getMaxTypesFromResponse(response: MyResponse): List<String> {
//        println("*** FUNC")

        var set: Set<String> = setOf()
        var list: List<String> = listOf()
        response.results?.forEach { result ->
            result?.types?.forEach { type ->
                if (!type.isNullOrEmpty()) {
                    set = set.plusElement(type)
                }
            }
        }

        set.forEach { t ->
            list = list.plusElement(t)
        }

//        println("*** $list")

        return list
    }

//    overrideride fun removeDashesFromText(text: String): String {
//        return text.replace("_", " ")
//    }

    override fun addTypeToList(text: String) {
        types.value = types.value.plus(text)
        println("++ $types")
    }

    override fun removeTypeFromList(text: String) {
        types.value = types.value.minus(text)
        println("-- $types")
    }



    override fun getTypesInArrayList(): ArrayList<String> {
        val array = arrayListOf<String>()

        types.value.forEach {
            array.add(it)
        }
        return array
    }

    override fun emptyList() {
        types = mutableStateOf(listOf())
    }

    override fun getListOfTypesIsNotEmpty(): Boolean {
        println("**** not empty list?")
        return types.value.isNotEmpty()
    }

    @SuppressLint("MissingPermission")
    fun startLocationUpdates(
        locationCallback: LocationCallback?,
        fusedLocationClient: FusedLocationProviderClient?
    ) {
        locationCallback?.let {
            val locationRequest = LocationRequest.create().apply {
                interval = 10000
                fastestInterval = 5000
                priority = LocationRequest.PRIORITY_HIGH_ACCURACY
            }
            fusedLocationClient?.requestLocationUpdates(
                locationRequest,
                it,
                Looper.getMainLooper()
            )
        }
    }


}
