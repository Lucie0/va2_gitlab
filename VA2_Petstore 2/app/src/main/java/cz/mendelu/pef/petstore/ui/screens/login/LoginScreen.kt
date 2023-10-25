
package cz.mendelu.pef.petstore.ui.screens.login

import android.inputmethodservice.Keyboard.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.model.LoginResponse
import cz.mendelu.pef.petstore.model.UIState
import cz.mendelu.pef.petstore.ui.elements.BaseScreen
import cz.mendelu.pef.petstore.ui.elements.PlaceholderScreenContent
import cz.mendelu.pef.petstore.ui.elements.RoundButton
import cz.mendelu.pef.petstore.ui.elements.TextInputField
import cz.mendelu.pef.petstore.ui.screens.destinations.ListOfPetsScreenDestination
import cz.mendelu.pef.petstore.ui.screens.listofpets.ListOfPetsVM
import cz.mendelu.pef.petstore.ui.theme.basicMargin


// todo ulozit po prihlaseni do DataStore, ze je prihlasen
@Destination(start = true)
@Composable
fun LoginScreen(
    navigator: DestinationsNavigator,
) {
    val viewModel = hiltViewModel<LoginScreenViewModel>()
    val uiState: MutableState<UIState<LoginResponse, LoginErrors>> = rememberSaveable { mutableStateOf(UIState()) }

    viewModel.loginResponsesUIState.value.let {
        uiState.value = it
    }

    if (uiState.value.data != null) {
        navigator.navigate(ListOfPetsScreenDestination())
    }
//    if (viewModel.getLoginSucessfull()) {
//        navigator.navigate(ListOfPetsScreenDestination())
//    }

    BaseScreen(
        topBarText = "Login",
        showLoading = uiState.value.loading,
        placeholderScreenContent = null,
//        if (uiState.value.errors != null) {
//            PlaceholderScreenContent(
//                image = null,
//                text = stringResource(id = uiState.value.errors!!.communicationError!!))
//        } else null,
    ) {
        LoginScreenContent(
            paddingValues = it,
            actions = viewModel,
            uiState = uiState.value
        )
    }
}

@Composable
fun LoginScreenContent(
    paddingValues: PaddingValues,
    actions: LoginScreenActions,
    uiState: UIState<LoginResponse, LoginErrors>
) {

    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(all = basicMargin()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        // USERNAME -------------------------------
        TextInputField(
            value = username,
            hint = stringResource(R.string.email),
            onValueChange = {
                username = it
            },
            errorMessage = if (uiState.errors?.usernameError != null) {
                stringResource(id = uiState.errors?.usernameError!!)
            } else null

        )

        // PASSWORD -------------------------------
        TextInputField(
            value = password,
            hint = stringResource(R.string.password),
            onValueChange = {
                password = it
            },
            errorMessage =
            if (uiState.errors?.passwordError != null) {
                stringResource(id = uiState.errors?.passwordError!!)
            } else null,
            keyboardType = KeyboardType.Password
        )

        // BUTTON SIGN IN --------------------------
        RoundButton(
            text = stringResource(R.string.sign_in), onClick = {
//                println("----* Sign IN")
                actions.login(
                    username = username,
                    password = password
                )
            })

    }
}