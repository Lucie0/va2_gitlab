package cz.mendelu.pef.thoughtsreader.ui.screens.places

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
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
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeCheckBox
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.MapScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin

// store
//

@Destination
@Composable
fun PlacesScreen(
//    labels: ArrayList<Label>,
    label: Label,
    navigator: DestinationsNavigator
) {

    val viewModel = hiltViewModel<PlacesScreenVM>()
//    val uiState: MutableState<UIState<MyResponse, PlacesErrors>> = rememberSaveable { mutableStateOf(UIState()) }
    val uiState: MutableState<UIState<List<String>, PlacesErrors>> = rememberSaveable { mutableStateOf(UIState()) }

    viewModel.uiState.value.let {
        uiState.value = it
    }

    BaseScreen(
        topBarText = "Places",
        onBackClick = {
            navigator.popBackStack()
        },
        drawFullScreenContent = true,
        showLoading = uiState.value.loading
    ) {
        PlacesScreenContent(
            paddingValues = it,
            navigator = navigator,
            data = uiState.value.data,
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
    actions: PlacesScreenActions
){
    LazyColumn(
        modifier = Modifier
            .padding(paddingValues)
            .padding(halfMargin()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            // checkboxy

//            data?.results?.forEach {
//                Text(it?.name ?: "")
//                it?.types?.forEach{
//                    Text(it.toString(), style = MaterialTheme.typography.bodySmall)
//                }
//            }

            data?.forEach {
                OrangeCheckBox(actions.removeDashesFromText(it), actions)
            }

            Spacer(modifier = Modifier.padding(halfMargin()))

            // tlacitko Zobrazit v mape
            OrangeButton(text = "Zobrazit v mapě"){
                navigator.navigate(MapScreenDestination())
            }

//            Text(data?.results?.get(0)?.vicinity ?: "")
        }

    }
}