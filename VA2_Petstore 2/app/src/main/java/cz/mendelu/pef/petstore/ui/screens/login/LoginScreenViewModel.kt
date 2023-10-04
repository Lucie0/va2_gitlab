package cz.mendelu.pef.petstore.ui.screens.login

import android.util.Patterns
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.architecture.BaseViewModel
import cz.mendelu.pef.petstore.architecture.CommunicationResult
import cz.mendelu.pef.petstore.communication.user.LoginResponsesRemoteRepositoryImpl
import cz.mendelu.pef.petstore.model.LoginResponse
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.UIState
import cz.mendelu.pef.petstore.ui.screens.listofpets.ListOfPetsErrors
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject


@HiltViewModel
class LoginScreenViewModel @Inject constructor(
    private val loginResponsesRemoteRepositoryImpl: LoginResponsesRemoteRepositoryImpl
    ): BaseViewModel(), LoginScreenActions {

    val loginResponsesUIState: MutableState<UIState<LoginResponse, LoginErrors>> = mutableStateOf(
        UIState()
    )

    override fun login(username: String, password: String) {
        if(!isUserNameValid(username) || !isPasswordValid(password)){
            launch {
                val result = withContext(Dispatchers.IO) {
                    loginResponsesRemoteRepositoryImpl.login(
                        username = username,
                        password = password
                    )
                }

                when(result) {
                    // todo errors
                    is CommunicationResult.CommunicationError -> {
                        loginResponsesUIState.value = UIState(
                            loading = false,
                            data = null,
                            errors = LoginErrors(R.string.no_internet_connection) // "communication error" resource code
                        )

                    }
                    is CommunicationResult.Error -> {
                        loginResponsesUIState.value = UIState(
                            loading = false,
                            data = null,
                            errors = LoginErrors(R.string.wrong_username_or_password) // "exception" resource code
                        )
                    }
                    is CommunicationResult.Exception -> {
                        loginResponsesUIState.value = UIState(
                            loading = false,
                            data = null,
                            errors = LoginErrors(R.string.unknown_error) // "exception" resource code
                        )
                    }
                    is CommunicationResult.Success -> TODO()
                }
            }
        } else {

        }
    }

    private fun isUserNameValid(username: String): Boolean {
        return if (username.contains("@")) {
            Patterns.EMAIL_ADDRESS.matcher(username).matches()
        } else {
            false
        }
    }


    private fun isPasswordValid(password: String): Boolean {
        return password.length > 7
    }
}