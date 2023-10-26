package cz.mendelu.pef.petstore.ui.screens.login

import android.util.Patterns
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.architecture.BaseViewModel
import cz.mendelu.pef.petstore.architecture.CommunicationResult
import cz.mendelu.pef.petstore.communication.user.LoginResponsesRemoteRepositoryImpl
import cz.mendelu.pef.petstore.datastore.DataStoreRepositoryImpl
import cz.mendelu.pef.petstore.datastore.IDataStoreRepository
import cz.mendelu.pef.petstore.model.LoginResponse
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.UIState
import cz.mendelu.pef.petstore.ui.screens.listofpets.ListOfPetsErrors
import cz.mendelu.pef.petstore.ui.screens.listofpets.ListOfPetsScreen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject


@HiltViewModel
class LoginScreenViewModel @Inject constructor(
    private val loginResponsesRemoteRepositoryImpl: LoginResponsesRemoteRepositoryImpl,
    private val dsRepository: IDataStoreRepository,
    ): BaseViewModel(), LoginScreenActions {

    private var successfulLogin: Boolean = false
//    init {
//        launch {
//            successfulLogin = dsRepository.getLoginSuccessful()
//        }
//    }
    val loginResponsesUIState: MutableState<UIState<LoginResponse, LoginErrors>> = mutableStateOf(
        UIState(loading = false)
    )

    override fun login(username: String, password: String) {
//        if(!isUserNameValid(username) || !isPasswordValid(password)){
        var username1 = "f@m.cz"
        var password1 = "sdfghjksdfgh"
        if (isUserNameValid(username1) && isPasswordValid(password1)) {
            println("---* VALID")
            launch {
                val result = withContext(Dispatchers.IO) {
                    loginResponsesRemoteRepositoryImpl.login(
                        username = username,
                        password = password
                    )
                }
                print(result)

                when (result) {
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

                    is CommunicationResult.Success -> { // todo
                        print(result.data)
                        loginResponsesUIState.value = UIState(
                            loading = true,
                            data = result.data,
                            errors = null
                        )
//                            errors = LoginErrors(usernameError = R.string.username_must_have_contains)
//                            errors = LoginErrors(passwordError = R.string.password_must_have_at_least_7_characters
                    }
                }
            }
        } else {
            // invalid username & password
            println("---* Invalid")

            loginResponsesUIState.value = UIState(
                loading = false,
                data = null,
                errors = LoginErrors(
                    usernameError = if(!isUserNameValid(username = username)) {
                        R.string.invalid_email_address
                    } else null,
                    passwordError = if(!isPasswordValid(password = password)) {
                        R.string.password_must_have_at_least_7_characters
                    } else null
                )
            )
        }
    }

    fun getLoginSuccessful(): Boolean {
        getLoginSuccessfulDS()
        return successfulLogin

    }

    private fun getLoginSuccessfulDS(){
        launch {
            val username1 = "f@m.cz"
            val password1 = "sdfghjksdfgh"

            successfulLogin = dsRepository.getLoginSuccessful()

            if(successfulLogin) {
                val result = withContext(Dispatchers.IO) {
                    loginResponsesRemoteRepositoryImpl.login(
                        username = username1,
                        password = password1
                    )
                }
                when (result) {
                    is CommunicationResult.Success ->
                        loginResponsesUIState.value = UIState(
                            loading = true,
                            data = result.data,
                            errors = null
                        )

                    else -> {

                    }
                }
            }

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