package cz.mendelu.pef.petstore.ui.screens.listofpets

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.UIState
import cz.mendelu.pef.petstore.ui.elements.BaseScreen
import cz.mendelu.pef.petstore.ui.elements.PlaceholderScreenContent


@Destination(start = true) // do teto obrazovky se dostane navigace; pocatecni
@Composable
fun ListOfPetsScreen(
    navigator: DestinationsNavigator
) {
    val viewModel = hiltViewModel<ListOfPetsVM>()
    // zpracovani vstupu
    val uiState: MutableState<UIState<List<Pet>, ListOfPetsErrors>> = rememberSaveable { mutableStateOf(UIState()) } // rememberSaveable si ulozi data i pri zmene orientace obrazovky

    // poslech nad uistatem
    viewModel.petsUIState.value.let {
        uiState.value = it
    }

    BaseScreen(
        topBarText = "List of Pets",
        drawFullScreenContent = true,
        showLoading = uiState.value.loading,
        placeholderScreenContent = if (uiState.value.errors != null) {
            PlaceholderScreenContent(
                image = null,
                text = stringResource(id = uiState.value.errors!!.communicationError))
        } else null
    ) {
        ListOfPetsScreenContent(
            paddingValues = it,
            uiState = uiState.value
        )
    }
}

@Composable
fun ListOfPetsScreenContent(
    paddingValues: PaddingValues,
    uiState: UIState<List<Pet>, ListOfPetsErrors>
){
    LazyColumn (modifier = Modifier.padding(paddingValues)) {
        if (uiState.data != null) {
            uiState.data!!.forEach {
                if (it.name != null) {
                    item {
                        Text(text = it.name!!, color = Color.Black)
                    }
                }
            }
        }
    }
}

