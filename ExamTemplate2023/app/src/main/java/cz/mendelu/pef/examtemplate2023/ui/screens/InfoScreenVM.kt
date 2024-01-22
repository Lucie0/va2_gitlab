package cz.mendelu.pef.examtemplate2023.ui.screens

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.examtemplate2023.R
import cz.mendelu.pef.examtemplate2023.architecture.BaseViewModel
import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.communication.agify.AgifyRemoteRepositoryImpl
import cz.mendelu.pef.examtemplate2023.communication.nationalize.NationalizeRemoteRepositoryImpl
import cz.mendelu.pef.examtemplate2023.communication.randomuser.RandomUserRemoteRepositoryImpl
import cz.mendelu.pef.examtemplate2023.model.Agify
import cz.mendelu.pef.examtemplate2023.model.Data
import cz.mendelu.pef.examtemplate2023.model.Nationalize
import cz.mendelu.pef.examtemplate2023.model.UIState
import cz.mendelu.pef.examtemplate2023.model.randomuser.RandomUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class InfoScreenVM @Inject constructor(
    private val agifyRemoteRepository: AgifyRemoteRepositoryImpl,
    private val nationalizeRR: NationalizeRemoteRepositoryImpl,
    private val randomUserRR: RandomUserRemoteRepositoryImpl
): BaseViewModel() {

    val apiUiState: MutableState<UIState<Data, InfoScreenErrors>> = mutableStateOf(UIState())
//    val api2UiState: MutableState<UIState<Nationalize, InfoScreenErrors>> = mutableStateOf(UIState())
//    val api3UiState: MutableState<UIState<RandomUser, InfoScreenErrors>> = mutableStateOf(UIState())

    var data = Data(null, null, null, null)
    fun getResponse(name: String) {
        getResponse1(name)
//        getResponse2(name)
//        getResponse3(name)
    }
    private fun getResponse1(name: String) {
        launch {
            val result = withContext(Dispatchers.IO) {
                agifyRemoteRepository.getAge(name = name)
            }

            when (result) {
                is CommunicationResult.ConnectionError -> {
                    data.errors = InfoScreenErrors(R.string.connection_error)
                    apiUiState.value = UIState(
                        loading = false,
                        data = data,
                        errors = data.errors
                    )
//                    apiUiState.value = UIState(
//                        loading = false,
//                        data = null,
//                        errors = InfoScreenErrors(R.string.connection_error)
//                    )
                }

                is CommunicationResult.Error -> {
                    data.errors = InfoScreenErrors(R.string.some_error)
                    apiUiState.value = UIState(
                        loading = false,
                        data = data,
                        errors = data.errors
                    )
//                    println("Error")
//                    println(result.error)
//                    apiUiState.value = UIState(
//                        loading = false,
//                        data = null,
//                        errors = InfoScreenErrors(R.string.some_error)
//                    )
                }

                is CommunicationResult.Exception -> {
                    data.errors = InfoScreenErrors(R.string.exception)
                    apiUiState.value = UIState(
                        loading = false,
                        data = data,
                        errors = data.errors
                    )
//                    apiUiState.value = UIState(
//                        loading = false,
//                        data = null,
//                        errors = InfoScreenErrors(R.string.exception)
//                    )
                }

                is CommunicationResult.Success -> {
                    data.errors = null
                    data.agify = result.data
                    apiUiState.value = UIState(
                        loading = false,
                        data = data,
                        errors = null
                    )
//
//                    apiUiState.value = UIState(
//                        loading = false,
//                        data = result.data,
//                        errors = null
//                    )
                }
            }

                val result2 = withContext(Dispatchers.IO) {
                    nationalizeRR.getNationality(name = name)
                }

                when (result2) {
                    is CommunicationResult.ConnectionError -> {
                        data.errors = InfoScreenErrors(R.string.connection_error)
                        apiUiState.value = UIState(
                            loading = false,
                            data = data,
                            errors = data.errors
                        )
//                        api2UiState.value = UIState(
//                            loading = false,
//                            data = null,
//                            errors = InfoScreenErrors(R.string.connection_error)
//                        )
                    }

                    is CommunicationResult.Error -> {
                        data.errors = InfoScreenErrors(R.string.some_error)
                        apiUiState.value = UIState(
                            loading = false,
                            data = data,
                            errors = data.errors
                        )

//                        println("Error")
//                        println(result.error)
//                        api2UiState.value = UIState(
//                            loading = false,
//                            data = null,
//                            errors = InfoScreenErrors(R.string.some_error)
//                        )
                    }

                    is CommunicationResult.Exception -> {
                        data.errors = InfoScreenErrors(R.string.exception)
                        apiUiState.value = UIState(
                            loading = false,
                            data = data,
                            errors = data.errors
                        )

//                        api2UiState.value = UIState(
//                            loading = false,
//                            data = null,
//                            errors = InfoScreenErrors(R.string.exception)
//                        )
                    }

                    is CommunicationResult.Success -> {
                        data.errors = null
                        data.nationalize = result2.data

                        apiUiState.value = UIState(
                            loading = false,
                            data = data,
                            errors = null
                        )
//                        api2UiState.value = UIState(
//                            loading = false,
//                            data = result.data,
//                            errors = null
//                        )
                    }
                }

            val result3 = withContext(Dispatchers.IO) {
                randomUserRR.getUser()
            }

            when(result3){
                is CommunicationResult.Success -> {
                    data.errors = null
                    data.randomUser = result3.data

                    apiUiState.value = UIState(
                        loading = false,
                        data = data,
                        errors = null
                    )
//                        api2UiState.value = UIState(
//                            loading = false,
//                            data = result.data,
//                            errors = null
//                        )
                }

                is CommunicationResult.ConnectionError -> TODO()
                is CommunicationResult.Error -> TODO()
                is CommunicationResult.Exception -> TODO()
            }


        }
    }


//    private fun getResponse2(name: String) {
//        launch {
//            val result = withContext(Dispatchers.IO) {
//                nationalizeRR.getNationality(name = name)
//            }
//
//            when (result) {
//                is CommunicationResult.ConnectionError -> {
//                    api2UiState.value = UIState(
//                        loading = false,
//                        data = null,
//                        errors = InfoScreenErrors(R.string.connection_error)
//                    )
//                }
//
//                is CommunicationResult.Error -> {
//                    println("Error")
//                    println(result.error)
//                    api2UiState.value = UIState(
//                        loading = false,
//                        data = null,
//                        errors = InfoScreenErrors(R.string.some_error)
//                    )
//                }
//
//                is CommunicationResult.Exception -> {
//                    api2UiState.value = UIState(
//                        loading = false,
//                        data = null,
//                        errors = InfoScreenErrors(R.string.exception)
//                    )
//                }
//
//                is CommunicationResult.Success -> {
//                    api2UiState.value = UIState(
//                        loading = false,
//                        data = result.data,
//                        errors = null
//                    )
//                }
//            }
//        }
//    }
//
//    private fun getResponse3(name: String) {
//        launch {
//            val result = withContext(Dispatchers.IO) {
//                randomUserRR.getUser()
//            }
//
//            when (result) {
//                is CommunicationResult.ConnectionError -> {
//                    api3UiState.value = UIState(
//                        loading = false,
//                        data = null,
//                        errors = InfoScreenErrors(R.string.connection_error)
//                    )
//                }
//
//                is CommunicationResult.Error -> {
//                    println("Error")
//                    println(result.error)
//                    api3UiState.value = UIState(
//                        loading = false,
//                        data = null,
//                        errors = InfoScreenErrors(R.string.some_error)
//                    )
//                }
//
//                is CommunicationResult.Exception -> {
//                    api3UiState.value = UIState(
//                        loading = false,
//                        data = null,
//                        errors = InfoScreenErrors(R.string.exception)
//                    )
//                }
//
//                is CommunicationResult.Success -> {
//                    api3UiState.value = UIState(
//                        loading = false,
//                        data = result.data,
//                        errors = null
//                    )
//                }
//            }
//        }
//    }
}