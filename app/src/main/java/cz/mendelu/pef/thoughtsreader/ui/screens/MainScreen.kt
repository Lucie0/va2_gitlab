package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.CannotRecognizeObjectScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.InputObjectScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.PlacesScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.ObjectIdentifiedScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.MapScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.basicTextColor
import cz.mendelu.pef.thoughtsreader.ui.theme.getBackgroundColor
import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin
import javax.inject.Inject

@RootNavGraph(start = true)
@Destination(start = true)
@Composable
fun MainScreen(
    navigator: DestinationsNavigator
){

    val systemUiController = rememberSystemUiController()
    if(isSystemInDarkTheme()){
        systemUiController.setSystemBarsColor(
            color = getBackgroundColor()
        )
    } else {
        systemUiController.setSystemBarsColor(
            color = getBackgroundColor()
        )
    }
    BaseScreen(
        topBarText = "Thoughts Reader",
    ) {
        MainScreenContent(
            paddingValues = PaddingValues(halfMargin()),
            navigator = navigator
        )
    }
}

@Composable
fun MainScreenContent(
    paddingValues: PaddingValues,
    navigator: DestinationsNavigator?
){
    Column(
        modifier = Modifier.padding(paddingValues)
    ) {
        // TODO ikonka

        // tlacitko Vyfotit objekt
        OrangeButton(text = "InputObjectScreen Vyfotit objekt", ) {
            navigator!!.navigate(InputObjectScreenDestination())
        }

//        OrangeButton(text = "Text", icon = Icons.Rounded.RestartAlt) {
//            navigator!!.navigate(InputObjectScreenDestination())
//        }
        // tlacitko Rucne vyhledat
        OrangeButton(text = "ObjectIdentified Vyfotit objekt", ) {
            navigator!!.navigate(ObjectIdentifiedScreenDestination())
        }
        // tlacitko Info
        OrangeButton(text = "CannotRecognizeObject Info", ) {
            navigator!!.navigate(CannotRecognizeObjectScreenDestination())
        }

        // ------------- testovaci
        OrangeButton(text = "Places", ) {
            navigator!!.navigate(PlacesScreenDestination())
        }

        OrangeButton(text = "Map", ) {
            navigator!!.navigate(MapScreenDestination())
        }
    }

}


@Preview
@Composable
fun PreviewMainScreen() {
    BaseScreen(
        topBarText = "Thoughts Reader",
    ) {
        MainScreenContent(
            paddingValues = PaddingValues(halfMargin()),
            navigator = null
        )
    }
}