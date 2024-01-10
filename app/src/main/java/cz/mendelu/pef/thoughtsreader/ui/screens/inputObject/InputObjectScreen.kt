package cz.mendelu.pef.thoughtsreader.ui.screens.inputObject

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.model.Label
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.PlacesScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin
import cz.mendelu.pef.thoughtsreader.ui.theme.basicTextColor
import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor

// rucni zadani

@Destination
@Composable
fun InputObjectScreen(
    navigator: DestinationsNavigator
){
    val viewModel = hiltViewModel<InputObjectVM>()
    val uiState: MutableState<UIState<List<Label>, InputObjectErrors>> = rememberSaveable { mutableStateOf(UIState()) }

    viewModel.uiState.value.let {
        uiState.value = it
    }

    BaseScreen(
        topBarText = "Input an Object",
        onBackClick = {
            navigator.popBackStack()
        },
        showLoading = uiState.value.loading
    ) {
        InputObjectScreenContent(
            paddingValues = PaddingValues(basicMargin()),
            options = uiState.value.data,
            navigator = navigator
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputObjectScreenContent(
    paddingValues: PaddingValues,
    options: List<Label>?,
    navigator: DestinationsNavigator
){
    // select box (dropdown menu) kategorie

//    val options = listOf("Option 1", "Option 2", "Option 3", "Option 4", "Option 5") // spoustu policek to zvladne -- scrolluje
    var expanded by remember { mutableStateOf(false) }
    var selectedOptionText by remember { mutableStateOf("") }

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
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                }
            ) {
                TextField(
                    readOnly = true,
                    value = selectedOptionText,
                    placeholder = { Text("Choose category") },
                    onValueChange = { },
                    label = { Text("Category") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expanded,
                        )
                    },
                    colors = ExposedDropdownMenuDefaults.textFieldColors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        unfocusedIndicatorColor = getTintColor(),
                        focusedIndicatorColor = basicTextColor(),
                        focusedLabelColor = getTintColor(),
                        unfocusedLabelColor = basicTextColor(),
                        focusedTrailingIconColor = basicTextColor(),
                        unfocusedTrailingIconColor = basicTextColor(),
                    ),
                    modifier = Modifier.menuAnchor(),
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {
                        expanded = false
                    },
                ) {
                    options?.forEach { opt ->
                        DropdownMenuItem(
                            text = {
                                Text(text = opt.name ?: "no name")
                            },
                            onClick = {
                                selectedOptionText = opt.name ?: "no name"
                                expanded = false
                            },
                            colors = MenuDefaults.itemColors(getTintColor()) // barva options
                        )
                    }
                }
            }

            // text (vybrano)
            // chip -- kategorie, co vybrano

            Spacer(modifier = Modifier.padding(PaddingValues(basicMargin())))

            // tlacitko Pokracovat
            OrangeButton(text = "Pokračovat") {
                navigator.navigate(PlacesScreenDestination(selectedOptionText))
            }
        }
    }

}


@Composable
fun OutlinedTextFieldBackground(
    color: Color,
    content: @Composable () -> Unit
) {
    // This box just wraps the background and the OutlinedTextField
    Box {
        // This box works as background
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 8.dp) // adding some space to the label
                .background(
                    color,
                    // rounded corner to match with the OutlinedTextField
                    shape = RoundedCornerShape(4.dp)
                )
        )
        // OutlineTextField will be the content...
        content()
    }
}