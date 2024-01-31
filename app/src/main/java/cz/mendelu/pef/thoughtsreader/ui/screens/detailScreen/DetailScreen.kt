package cz.mendelu.pef.thoughtsreader.ui.screens.detailScreen

//import cz.mendelu.pef.thoughtsreader.ui.theme.basicTextColor
//import cz.mendelu.pef.thoughtsreader.ui.theme.getBackgroundColor
//import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.model.db.Place
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.FavoriteButton
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin
import cz.mendelu.pef.thoughtsreader.ui.theme.getHeadlineTextStyle
import cz.mendelu.pef.thoughtsreader.ui.theme.getTitleTextStyle

@Destination
@Composable
fun DetailScreen(
    place: Place,
    isFavorite: Boolean?,
    navigator: DestinationsNavigator
){
    val viewModel = hiltViewModel<DetailScreenVM>()
    var isFavorite by remember { mutableStateOf(isFavorite) }
    val context = LocalContext.current

    viewModel.findPlaceInFavorites(place)
//    viewModel.uiState.let {
//        isFavorite = it.value.data == true
//    }


//    println("*** place : ${viewModel.places}")
//    LaunchedEffect(key1 = viewModel.places) {
//        println("*** place : ${viewModel.places}")
//        if (viewModel.places.contains(place)) isFavorite = true
//    }

    println("*** place : ${viewModel.places}")

    var toastText: String

    BaseScreen(
        topBarText = stringResource(R.string.D_title),
        onBackClick = {
            navigator.popBackStack()
        },
        actions = {
            Row(
                modifier = Modifier.padding(start = basicMargin(), end = basicMargin()),
            ) {
                toastText = if (isFavorite == true)
                    stringResource(id = R.string.D_place_was_removed_from_favorites_places)
                else stringResource(id = R.string.D_place_was_added_to_favorites_places)

                FavoriteButton(
//                    color = basicTextColor(),
                    isFavorite = isFavorite == true,
                    onClick = {
                        println("Favorite Button: clicked ")

                        // add to list of favorites places
                        if (isFavorite == true) viewModel.deletePlace(place)
                        else {
                            viewModel.insertPlace(place)
                            isFavorite = false
                        }

                        // toggle
                        isFavorite = !isFavorite!!

                        // show toast about it
                            Toast.makeText(
                            context,
                            toastText,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                )
            }
        }
    )  {
        DetailScreenContent(
            paddingValues = PaddingValues(basicMargin()),
            place = place
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DetailScreenContent(
    paddingValues: PaddingValues,
    place: Place
){
    Column(
        modifier = Modifier.padding(paddingValues)
    ){
        Text(
            text = place.name,
//            style = MaterialTheme.typography.
            style = getHeadlineTextStyle()
        )
        Text(
            text = place.vicinity,
//            style = getTitleTextStyle()
            )

        Spacer(modifier = Modifier.height(basicMargin()))
        Text(
            stringResource(R.string.D_detail_about_place),
            style = getTitleTextStyle()
        )

        Text(text = "Lat: ${place.latitude}")
        Text(text = "Long: ${place.longitude}")
        if (place.rating != null) {
            Text(text = stringResource(R.string.D_rating, place.rating!!))
        }
        if (place.openingHours != null) {
            Text(
                text = stringResource(
                    R.string.D_open_now,
                    if (place.openingHours == "true") stringResource(R.string.yes) else stringResource(
                        R.string.no
                    )
                ),
                )
        }

        Spacer(modifier = Modifier.height(basicMargin()))

        println(place.types)
        if (place.types != null && place.types!!.isNotEmpty()) {
            Text(
                stringResource(R.string.D_categories),
                style = getTitleTextStyle()
            )
            FlowRow {
                place.types!!.forEach {
                    SuggestionChip(
                        onClick = { },
                        label = { Text(it!!) },
//                        border = SuggestionChipDefaults.suggestionChipBorder(getTintColor()),
//                        colors = SuggestionChipDefaults.suggestionChipColors(getBackgroundColor()),
                    )
                    Spacer(modifier = Modifier.width(basicMargin()))
                }
            }
        }
    }

}