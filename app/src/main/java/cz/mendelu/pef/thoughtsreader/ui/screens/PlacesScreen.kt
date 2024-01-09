package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.model.Label
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.MapScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin

@Destination
@Composable
fun PlacesScreen(
//    labels: ArrayList<Label>,
    label: Label,
    navigator: DestinationsNavigator
) {
    BaseScreen(
        topBarText = "Places",
        onBackClick = {
            navigator.popBackStack()
        },
        drawFullScreenContent = true
    ) {
        PlacesScreenContent(
            paddingValues = it,
            navigator = navigator
        )
    }
}

@Composable
fun PlacesScreenContent(
    paddingValues: PaddingValues,
    navigator: DestinationsNavigator
){
    LazyColumn(
        modifier = Modifier
            .padding(paddingValues)
            .padding(halfMargin())
    ) {
        item {
            // checkboxy
            CheckBoxDemo("Text")
            CheckBoxDemo("Text")
            // tlacitko Zobrazit v mape
            OrangeButton(text = "Zobrazit v mapě"){
                navigator.navigate(MapScreenDestination())
            }
        }

    }
}

@Composable
fun CheckBoxDemo(
    text: String
){
    val (checkedState, onStateChange) = remember { mutableStateOf(false) }
    Row(
        Modifier
            .fillMaxWidth()
            .height(64.dp)
            .toggleable(
                value = checkedState,
                onValueChange = { onStateChange(!checkedState) },
                role = Role.Checkbox
            )
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checkedState,
            onCheckedChange = null,
            colors =CheckboxDefaults.colors(
                checkedColor = getTintColor()
            )
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start = 16.dp)
        )
    }
}