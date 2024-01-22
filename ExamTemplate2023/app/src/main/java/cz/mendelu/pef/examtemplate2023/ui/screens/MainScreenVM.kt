package cz.mendelu.pef.examtemplate2023.ui.screens

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.examtemplate2023.R
import cz.mendelu.pef.examtemplate2023.architecture.BaseViewModel
import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.architecture.IBaseRemoteRepository
import cz.mendelu.pef.examtemplate2023.communication.agify.AgifyRemoteRepositoryImpl
import cz.mendelu.pef.examtemplate2023.model.Agify
import cz.mendelu.pef.examtemplate2023.model.UIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class MainScreenVM @Inject constructor(
    private val agifyRemoteRepository: AgifyRemoteRepositoryImpl,
): BaseViewModel() {
    val apiUiState: MutableState<UIState<Agify, InfoScreenErrors>> = mutableStateOf(UIState())

    fun getResponse(name: String) {
        launch {
            val result = withContext(Dispatchers.IO) {
                agifyRemoteRepository.getAge(name = name)
            }

            when(result){
                is CommunicationResult.ConnectionError -> {
                    apiUiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = InfoScreenErrors(R.string.connection_error)
                    )
                }
                is CommunicationResult.Error -> {
                    println("Error")
                    println(result.error)
                    apiUiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = InfoScreenErrors(R.string.some_error)
                    )
                }
                is CommunicationResult.Exception -> {
                    apiUiState.value = UIState(
                        loading = false,
                        data = null,
                        errors = InfoScreenErrors(R.string.exception)
                    )
                }
                is CommunicationResult.Success -> {
                    apiUiState.value = UIState(
                        loading = false,
                        data = result.data,
                        errors = null
                    )
                }
            }
        }
    }

    fun nameOK(name: String): Boolean{
        return name.length > 3
    }
}