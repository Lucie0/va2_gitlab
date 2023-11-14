package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen

@Destination
@Composable
fun MainScreen(){

    BaseScreen(
        topBarText = "Thoughts Reader",
    ) {
        MainScreenContent(
            paddingValues = it
        )
    }
}

@Composable
fun MainScreenContent(
    paddingValues: PaddingValues
){
    Column {
        // ikonka
        // tlacitko Vyfotit objekt
        // tlacitko Rucne vyhledat
        // tlacitko Info

    }

}
