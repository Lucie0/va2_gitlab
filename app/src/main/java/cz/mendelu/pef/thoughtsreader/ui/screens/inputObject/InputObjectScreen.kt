package cz.mendelu.pef.thoughtsreader.ui.screens.inputObject

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.model.Label
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeRadioButton
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.PlacesScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin

@Destination
@Composable
fun InputObjectScreen(
    navigator: DestinationsNavigator
){
    val viewModel = hiltViewModel<InputObjectVM>()
    val uiState: MutableState<UIState<List<Label>, InputObjectErrors>> = rememberSaveable { mutableStateOf(UIState()) }

    val (selectedOption, onOptionSelected) = remember { mutableStateOf("") }

    viewModel.uiState.value.let {
        uiState.value = it
    }

    BaseScreen(
        topBarText = "Input an Object",
        onBackClick = {
            navigator.popBackStack()
        },
        showLoading = uiState.value.loading,
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(basicMargin()),
                horizontalArrangement = Arrangement.Center
            ) {
                OrangeButton(
                    text = "Pokračovat" + if (selectedOption != "") " ($selectedOption)" else "",
                    enabled = selectedOption != ""
                ) {
                    navigator.navigate(PlacesScreenDestination(selectedOption))
                }
            }
        }

    ) {
        InputObjectScreenContent(
            paddingValues = PaddingValues(basicMargin()),
            options = uiState.value.data,
            navigator = navigator,
            selectedOption = selectedOption,
            onOptionSelected = onOptionSelected
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputObjectScreenContent(
    paddingValues: PaddingValues,
    options: List<Label>?,
    onOptionSelected: (String) -> Unit,
    selectedOption: String,
    navigator: DestinationsNavigator
){



    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth(),
//        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Text("Choose category of object:", style = MaterialTheme.typography.titleMedium)

        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment =  Alignment.CenterHorizontally
        ) {
            Column(Modifier.selectableGroup()) {
                options?.forEach {
                    OrangeRadioButton(
                        text = it.name,
                        onOptionSelected = onOptionSelected,
                        selectedOption = selectedOption
                    )
                }
            }

            Spacer(modifier = Modifier.padding(PaddingValues(basicMargin())))

//            // tlacitko Pokracovat
//            OrangeButton(
//                text = "Pokračovat" + if(selectedOption != "") " ($selectedOption)" else "",
//                enabled = selectedOption != ""
//            ) {
//                navigator.navigate(PlacesScreenDestination(selectedOption))
//            }
        }
    }
}
