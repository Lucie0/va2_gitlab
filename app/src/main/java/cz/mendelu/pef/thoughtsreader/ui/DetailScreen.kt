package cz.mendelu.pef.thoughtsreader.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.model.Place
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin

@Destination
@Composable
fun DetailScreen(
    place: Place,
    navigator: DestinationsNavigator
){
    BaseScreen(
        topBarText = "Detail",
        onBackClick = {
            navigator.popBackStack()
        }
    )  {
        DetailScreenContent(
            paddingValues = PaddingValues(basicMargin()),
            place = place
        )
    }
}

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
            style = MaterialTheme.typography.displayLarge
        )
        Text(
            text = place.vicinity,
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.width(basicMargin()))

        Text(text = "Lat: ${place.latitude}")
        Text(text = "Long: ${place.longitude}")
    }

}