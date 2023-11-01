package cz.mendelu.pef.examtemplate2023.ui.screens

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.examtemplate2023.architecture.BaseViewModel
import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.communication.RemoteRepositoryImpl
import cz.mendelu.pef.examtemplate2023.model.Category
import cz.mendelu.pef.examtemplate2023.model.Joke
import cz.mendelu.pef.examtemplate2023.model.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.lang.Math.log
import javax.inject.Inject

@HiltViewModel
class MainScreenVM @Inject constructor(
    private val repository: RemoteRepositoryImpl
) : BaseViewModel() {

    val uiState: MutableState<UiState<Joke, MainScreenErrors>> = mutableStateOf(UiState())

    var listOfCategories = listOf<String>("animal","career","celebrity","dev","explicit","fashion","food","history","money","movie","music","political","religion","science","sport","travel")
    var currentCategory: Int = 0

    init {
        loadJoke()
    }

    fun loadCategories(){
        launch {
            withContext(Dispatchers.IO) {
                val resultCategories = withContext(Dispatchers.IO) {
                    repository.categories()
                }
                when (resultCategories) {
                    is CommunicationResult.ConnectionError -> TODO()
                    is CommunicationResult.Error -> TODO()
                    is CommunicationResult.Exception -> TODO()
                    is CommunicationResult.Success -> {
                        println("***" + resultCategories)

                    }
                }
            }
        }
    }
    fun loadJoke() {
//        loadCategories()
//        if (listOfCategories == null || listOfCategories!!.isEmpty()) {
        launch {
        /*

            val resultCategories = withContext(Dispatchers.IO) {
                repository.categories()
            }
            */

//            println("*****" + resultCategories)

            currentCategory = (0..listOfCategories.size).random()
//            currentCategory = 0

//            when (resultCategories) {
//                is CommunicationResult.Success -> {
                    val result = withContext(Dispatchers.IO) {
                        repository.randomWithCategory(listOfCategories[currentCategory])
//                            resultCategories.data[currentCategory].category ?: "animal") // todo smazat, kategorie napevno
                    }
                    when (result) {
                        is CommunicationResult.Success -> {
                            uiState.value = UiState(
                                loading = false,
                                data = result.data,
                                errors = null
                            )
                        }
                        is CommunicationResult.ConnectionError -> TODO()
                        is CommunicationResult.Error -> TODO()
                        is CommunicationResult.Exception -> TODO()
                    }
                }
//
//                is CommunicationResult.ConnectionError -> TODO()
//                is CommunicationResult.Error -> TODO()
//                is CommunicationResult.Exception -> TODO()
            }

        }
//    }
//}

//            when (resultCategories) {
//                is CommunicationResult.ConnectionError -> TODO()
//                is CommunicationResult.Error -> TODO()
//                is CommunicationResult.Exception -> TODO()
//                is CommunicationResult.Success -> {
////                    currentCategory = (0..10).random()
//                    currentCategory = 0
//                }
//            }
//        }
//        launch {