package cz.mendelu.pef.thoughtsreader.ui.screens.places

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeCheckBox
import cz.mendelu.pef.thoughtsreader.ui.elements.PlaceholderScreenContent
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.MapScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin

@Destination
@Composable
fun PlacesScreen(
//    labels: ArrayList<Label>,
    label: String,
    navigator: DestinationsNavigator
) {

    val viewModel = hiltViewModel<PlacesScreenVM>()

    viewModel.keyword = label

    LaunchedEffect(label) {
        viewModel.getResponse(49.1951, 16.6068, viewModel.keyword)
    }

//    val uiState: MutableState<UIState<MyResponse, PlacesErrors>> = rememberSaveable { mutableStateOf(UIState()) }
    val apiUiState: MutableState<UIState<List<String>, PlacesErrors>> = rememberSaveable { mutableStateOf(UIState()) }

    var types: MutableState<List<String>> = rememberSaveable { mutableStateOf(listOf()) }

    viewModel.apiUiState.value.let {
        apiUiState.value = it
    }
    viewModel.types.let {
//        println("*** aktualizace")
        types = it
    }

    BaseScreen(
        topBarText = "Places",
        onBackClick = {
            navigator.popBackStack()
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(basicMargin()),
                horizontalArrangement = Arrangement.Center
            ) {
                // tlacitko Zobrazit v mape
                OrangeButton(
                    text = "Zobrazit v mapě",
                    enabled = viewModel.types.value.isNotEmpty()
                ) {
                    navigator.navigate(MapScreenDestination(types = viewModel.getTypesInArrayList()))
                    viewModel.emptyList()
                }
            }
        },
        drawFullScreenContent = true,
        showLoading = apiUiState.value.loading,
        placeholderScreenContent = if (apiUiState.value.errors != null) {
            PlaceholderScreenContent(
                image = null, //R.drawable.undraw_warning,
                text = stringResource(id = apiUiState.value.errors!!.communicationError))
        } else if (apiUiState.value.data?.isEmpty() == true) {
            PlaceholderScreenContent(
                image = null,
                text = "Nenalezeny žádné výsledky, vyberte jinou kategorii."
            )
        } else null

    ) {
        PlacesScreenContent(
            paddingValues = it,
            navigator = navigator,
            data = apiUiState.value.data,
            actions = viewModel
        )
    }
}

@Composable
fun PlacesScreenContent(
    paddingValues: PaddingValues,
    navigator: DestinationsNavigator,
//    data: MyResponse?
    data: List<String>?,
    actions: PlacesScreenVM
) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(basicMargin()),
    ) {
        Text("Choose type of place to show in map:", style = MaterialTheme.typography.titleMedium)

        LazyColumn(
            modifier = Modifier
                .padding(basicMargin()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
//                Text(
//                    "Choose type of place to show in map",
//                    style = MaterialTheme.typography.titleMedium
//                )
                // checkboxy
                data?.forEach {
                    OrangeCheckBox(actions.removeDashesFromText(it), actions)
                }

//                Spacer(modifier = Modifier.padding(basicMargin()))


            }
        }
    }
}