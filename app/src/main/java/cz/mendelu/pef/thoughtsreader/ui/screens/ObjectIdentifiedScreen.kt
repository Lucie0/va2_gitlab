package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin

@Destination
@Composable
fun ObjectIdentifiedScreen(
    navigator: DestinationsNavigator
) {
    BaseScreen(
        topBarText = "Object Indentified",
        onBackClick = {
            navigator.popBackStack()
        }
    ) {
        ObjectIdentifiedScreenContent(
            paddingValues = PaddingValues(halfMargin()),
        )
    }
}

@Composable
fun ObjectIdentifiedScreenContent(
    paddingValues: PaddingValues,
){
    Column(
        modifier = Modifier.padding(paddingValues)
    ) {
        //label "Objekt identifikován jako"
        Text("Objekt identifikován jako")
        // label Zvire

        // tlacitko Zkusit znovu
        // todo ikonka

        OrangeButton(text = "Zkusit znovu",
            icon = Icons.Rounded.RestartAlt) {
            // todo
        }
        // tlacitko Pokracovat
        OrangeButton(text = "Pokračovat"){

        }
    }

}