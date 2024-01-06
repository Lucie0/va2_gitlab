package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin
import java.lang.Exception

@Destination
@Composable
fun CannotRecognizeObjectScreen(
    navigator: DestinationsNavigator,
    exception: Exception
) {
    BaseScreen(
        topBarText = "Cannot Recognize Object",
        onBackClick = {
            navigator.popBackStack()
        }
    ) {
        CannotRecognizeObjectScreenContent(
            paddingValues = PaddingValues(halfMargin()),
            exception = exception
        )
    }
}

@Composable
fun CannotRecognizeObjectScreenContent(
    paddingValues: PaddingValues,
    exception: Exception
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

        exception.localizedMessage?.let { Text(it) }

        OrangeButton(text = "Zkusit znovu",
            icon = Icons.Rounded.RestartAlt) {
            // todo
        }

    }

}