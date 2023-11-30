package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.CannotRecognizeObjectScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.InputObjectScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.ObjectIdentifiedScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.basicTextColor
import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin

@RootNavGraph(start = true)
@Destination(start = true)
@Composable
fun MainScreen(
    navigator: DestinationsNavigator
){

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
    navigator: DestinationsNavigator
){
    Column(
        modifier = Modifier.padding(paddingValues)
    ) {
        // TODO ikonka

        // tlacitko Vyfotit objekt
        // todo componenta MyButton
        Button(onClick = {
            navigator.navigate(InputObjectScreenDestination())
        },
            colors = ButtonDefaults.buttonColors(
                containerColor = getTintColor(),
                contentColor = basicTextColor()
            )
        ) {
            Text("InputObjectScreen")
            Text("Vyfotit objekt")
        }
        // tlacitko Rucne vyhledat
        Button(onClick = {
            navigator.navigate(ObjectIdentifiedScreenDestination())
        }) {
            Text("ObjectIdentifiedScreen")
            Text("Ručně vyhledat")
        }
        // tlacitko Info
        Button(onClick = {
            navigator.navigate(CannotRecognizeObjectScreenDestination())
        }) {
            Text("Info")
        }

    }

}
