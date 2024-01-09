package cz.mendelu.pef.thoughtsreader.ui.screens.places

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.architecture.CommunicationResult
import cz.mendelu.pef.thoughtsreader.communication.IRemoteRepository
import cz.mendelu.pef.thoughtsreader.communication.RemoteRepositoryImpl
import cz.mendelu.pef.thoughtsreader.model.MyResponse
import cz.mendelu.pef.thoughtsreader.model.MyResult
import cz.mendelu.pef.thoughtsreader.model.UIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class PlacesScreenVM @Inject constructor(
    private val remoteRepository: RemoteRepositoryImpl,
): BaseViewModel(), PlacesScreenActions {
    // UIState
    // pri initu stanout data z api o souradnicich na zaklade daneho labelu

    //    val uiState: MutableState<UIState<MyResponse, PlacesErrors>> = mutableStateOf(UIState())
    val uiState: MutableState<UIState<List<String>, PlacesErrors>> = mutableStateOf(UIState())

    var types: MutableState<List<String>> = mutableStateOf(listOf())

    init {
        // gettnuti kvuli typum napsanych u jednotlivych mist z API pro vygenerovani moznosti
        getResponse(49.1951, 16.6068, "wetsuit")
    }

    private fun getResponse(latitude: Double, longitude: Double, keyword: String) {
        launch {
//            print("*** LAUNCH ")
            val result =
                withContext(Dispatchers.IO) { // zpracovani bude bezet na vlakne pro zbracovani veci na pozadi -- DB, ....
                    remoteRepository.getNearbySearchByKeyword(
                        latitude,
                        longitude,
                        keyword
                    ) // parametr, ktery je v ramci api
                }

//            print("*** result")

            when (result) {
                is CommunicationResult.ConnectionError -> {
                    uiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = PlacesErrors(R.string.no_internet_connection) // "communication error" resource code
                    )

                }

                is CommunicationResult.Error -> {
                    uiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = PlacesErrors(R.string.failed_to_load_the_list) // "exception" resource code
                    )
                }

                is CommunicationResult.Exception -> {
                    uiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = PlacesErrors(R.string.unknown_error) // "exception" resource code
                    )
                }

                is CommunicationResult.Success -> {
//                    print("*** SUCCESS")

                    uiState.value = UIState(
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

    override fun removeDashesFromText(text: String): String {
        val replacedText = text.replace("_", " ")
//        println("*** $replacedText")

        return replacedText
    }

    override fun addTypeToList(text: String) {
        types.value = types.value.plus(text)
//        println("++ $types")
    }

    override fun removeTypeFromList(text: String) {
        types.value = types.value.minus(text)
//        println("-- $types")
    }



    override fun getTypesInArrayList(): ArrayList<String> {
        val array = arrayListOf<String>()

        types.value.forEach {
            array.add(it)
        }
        return array
    }

    override fun emptyList() {
        types.value = arrayListOf()
    }

    override fun getListOfTypesIsNotEmpty(): Boolean {
        return types.value.isNotEmpty()
    }



}
