package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin
import cz.mendelu.pef.thoughtsreader.ui.theme.smallMargin

//@Destination(start = true)
//@RootNavGraph(start = true)
@Composable
fun TryScreen(){

    BaseScreen(
        topBarText = "MainScreen",
    ) {
        TryScreenContent(
            paddingValues = PaddingValues(halfMargin())
        )
    }
}

@Composable
fun TryScreenContent(
    paddingValues: PaddingValues
){
    Column (
        modifier = Modifier.padding(paddingValues)
    ) {
        Text(text = "Hello world!", style = MaterialTheme.typography.displayLarge)
        Text(text = "Hello world!", style = MaterialTheme.typography.displayMedium)
        Text(text = "Hello world!", style = MaterialTheme.typography.displaySmall)
        Divider()
        Divider()
        Text(text = "Hello world!", style = MaterialTheme.typography.headlineLarge)
        Text(text = "Hello world!", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Hello world!", style = MaterialTheme.typography.headlineSmall)
        Divider()
        Divider()
        Text(text = "Hello world!", style = MaterialTheme.typography.titleLarge)
        Text(text = "Hello world!", style = MaterialTheme.typography.titleMedium)
        Text(text = "Hello world!", style = MaterialTheme.typography.titleSmall)
        Divider()
        Text(text = "Hello world!", style = MaterialTheme.typography.bodyLarge)
        Text(text = "Hello world!", style = MaterialTheme.typography.bodyMedium)
        Text(text = "Hello world!", style = MaterialTheme.typography.bodySmall)
    }

}
