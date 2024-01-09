package cz.mendelu.pef.thoughtsreader.ui.elements

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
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
import cz.mendelu.pef.thoughtsreader.ui.screens.places.PlacesScreenActions
import cz.mendelu.pef.thoughtsreader.ui.screens.places.PlacesScreenVM
import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor

@Composable
fun OrangeCheckBox(
    text: String,
    actions: PlacesScreenActions
){
    val (checkedState, onStateChange) = remember { mutableStateOf(false) }
    Row(
        Modifier
            .fillMaxWidth()
            .height(64.dp)
            .toggleable(
                value = checkedState,
                onValueChange = {
                    onStateChange(!checkedState)
                    if (checkedState) {
                        //remove from list
                        actions.removeTypeFromList(text)
                    } else {
                        //add to list
                        actions.addTypeToList(text)

                    }
                },
                role = Role.Checkbox
            )
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checkedState,
            onCheckedChange = null,
            colors = CheckboxDefaults.colors(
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