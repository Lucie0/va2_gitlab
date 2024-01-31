package cz.mendelu.pef.thoughtsreader.ui.screens.map

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.architecture.CommunicationResult
import cz.mendelu.pef.thoughtsreader.communication.RemoteRepositoryImpl
import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.model.api.MyResponse
import cz.mendelu.pef.thoughtsreader.model.db.Place
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class MapScreenVM @Inject constructor(
    private val remoteRepository: RemoteRepositoryImpl,
    private val repository: IThoughtsReaderRepository
    ) : BaseViewModel() {

    val apiUiState: MutableState<UIState<MyResponse, MapErrors>> = mutableStateOf(UIState())
    var uiState: MutableState<MapScreenUIState> = mutableStateOf(MapScreenUIState.Init)

    var placeToShow: Place? = null
    var types: ArrayList<String> = arrayListOf()
    init {
        // gettnuti kvuli points of interest
        println("*** $types")
//        getResponse(49.1951, 16.6068, "wetsuit")
//        fromArrayListToOneString()
    }

    fun getResponse(latitude: Double, longitude: Double, keyword: String) {
        println("*** $types")
        launch {
            print("*** LAUNCH ")
            val result =
                withContext(Dispatchers.IO) { // zpracovani bude bezet na vlakne pro zbracovani veci na pozadi -- DB, ....
                    remoteRepository.getNearbySearchByKeyword(
                        latitude,
                        longitude,
                        keyword
                    ) // parametr, ktery je v ramci api
                }

            print("*** result")

            when (result) {
                is CommunicationResult.ConnectionError -> {
                    apiUiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = MapErrors(R.string.no_internet_connection) // "communication error" resource code
                    )

                }

                is CommunicationResult.Error -> {
                    apiUiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = MapErrors(R.string.failed_to_load_the_list) // "exception" resource code
                    )
                }

                is CommunicationResult.Exception -> {
                    apiUiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = MapErrors(R.string.unknown_error) // "exception" resource code
                    )
                }

                is CommunicationResult.Success -> {
                    println("*** SUCCESS")
                    println("*** ${result.data}")

                    uiState.value = MapScreenUIState.Success
                    apiUiState.value = UIState(
                        loading = false,
                        data = result.data,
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
            }
        }
    }

    fun fromArrayListToOneString(): String {
        return types.toString()
            .replace("[","")
            .replace("]", "")
            .replace(" ", "")
    }
    fun findPlace(item: Place) {
        launch {
            placeToShow =repository.findPlace(item)
        }
    }

    fun convertFromMyResponseToPlace(response: MyResponse): MutableList<Place> {
        var list = listOf<Place>()
        response.results?.forEach {
            if (it?.geometry?.location?.lat != null && it.geometry?.location?.lng != null) {
                list = list.plus(
                    Place(
                        latitude = it.geometry?.location?.lat!!,
                        longitude = it.geometry?.location?.lng!!,
                        vicinity = it.vicinity!!,
                        name = it.name!!,
                        openingHours = it.openingHours?.openNow.toString(),
                        rating = it.rating,
                        types = it.types
                    )
                )
            }
        }
        println(list)
        return list.toMutableList()
    }

}