package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.model.db.Place
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.PlaceholderScreenContent
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.DetailScreenDestination
//import cz.mendelu.pef.thoughtsreader.ui.theme.getBackgroundColor

@Destination
@Composable
fun ListOfPlacesScreen(
    navigator: DestinationsNavigator
){

    val viewModel = hiltViewModel<ListOfPlacesVM>()
    val uiState: MutableState<UIState<List<Place>, ListOfPlacesErrors>> = rememberSaveable { mutableStateOf(
        UIState()
    ) }

    viewModel.uiState.value.let {
        uiState.value = it
    }
    viewModel.loadPlaces()

    BaseScreen(
        topBarText = stringResource(R.string.LP_title),
        onBackClick = {
            navigator.popBackStack()
        },
        showLoading = uiState.value.loading,
        placeholderScreenContent = if (uiState.value.errors != null) PlaceholderScreenContent(
            image = null,
            text = stringResource(id = uiState.value.errors!!.communicationError)
        ) else if (uiState.value.data == null)
            PlaceholderScreenContent(
                image = null,
                text = "Nothing found"
            ) else null
    ) {
        ListOfPlacesScreenContent(
            paddingValues = it,
            data = uiState.value.data!!,
            navigator = navigator
        )
    }
}

@Composable
fun ListOfPlacesScreenContent(
    paddingValues: PaddingValues,
    data: List<Place>,
    navigator: DestinationsNavigator
){
    Column {
        data.forEach {
        ListItem(
//            colors = ListItemDefaults.colors(getBackgroundColor()),
            headlineContent = { Text(text = it.name) },
            supportingContent = {
                Text(text = it.vicinity)
            },
            modifier = Modifier.clickable { navigator.navigate(DetailScreenDestination(it, isFavorite = true)) })
        }
    }

}