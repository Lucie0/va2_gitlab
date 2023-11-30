package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin

@Destination
@Composable
fun CannotRecognizeObjectScreen(
    navigator: DestinationsNavigator
) {
    BaseScreen(
        topBarText = "Cannot Recognize Object",
        onBackClick = {
            navigator.popBackStack()
        }
    ) {
        CannotRecognizeObjectScreenContent(
            paddingValues = PaddingValues(halfMargin()),
        )
    }
}

@Composable
fun CannotRecognizeObjectScreenContent(
    paddingValues: PaddingValues
){
    Column(
        modifier = Modifier.padding(paddingValues),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // text Nelze rozponat
        Text(
            text = "Nelze rozpoznat objekt",
            style = MaterialTheme.typography.bodyLarge,
            )

        // tlacitko pokracovat
        Button(onClick = { /*TODO*/ }) {
            Text("Pokračovat")
        }

    }

}