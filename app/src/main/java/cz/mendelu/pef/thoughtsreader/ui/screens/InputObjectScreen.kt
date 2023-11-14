package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import com.ramcosta.composedestinations.annotation.Destination
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin

@Destination
@Composable
fun InputObjectScreen(){
    BaseScreen(topBarText = "Input an Object") {
        InputObjectScreenContent(
            paddingValues = PaddingValues(halfMargin())
        )
    }
}

@Composable
fun InputObjectScreenContent(
    paddingValues: PaddingValues
){
    // select box (dropdown menu) kategorie
    // text (vybrano)
    // chip -- kategorie, co vybrano
    // tlacitko Pokracovat

}