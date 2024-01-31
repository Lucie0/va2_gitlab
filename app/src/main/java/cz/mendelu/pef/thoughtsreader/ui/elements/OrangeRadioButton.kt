package cz.mendelu.pef.thoughtsreader.ui.elements

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
//import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor


/*

@Composable
fun OrangeRadioButton(
    text: String,
    actions: PlacesScreenActions? = null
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
                        actions?.removeTypeFromList(text)
                    } else {
                        //add to list
                        actions?.addTypeToList(text)
                    }
                },
                role = Role.RadioButton
            )
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selectedOption.value == text,
            onClick = { selectedOption.value = text },
            colors = androidx.compose.material3.RadioButtonDefaults.colors(
                selectedColor = getTintColor(),
                unselectedColor = getTintColor()
            )
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start = 16.dp)
        )
    }
}
*/

@Composable
fun OrangeRadioButton(
    text: String,
    onOptionSelected: (String) -> Unit,
    selectedOption: String,
) {

    Row(
        Modifier
            .fillMaxWidth()
            .height(56.dp)
            .selectable(
                selected = (text == selectedOption),
                onClick = { onOptionSelected(text) },
                role = Role.RadioButton
            )
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = (text == selectedOption),
            onClick = null, // null recommended for accessibility with screenreaders
//            colors = androidx.compose.material3.RadioButtonDefaults.colors(
//                selectedColor = getTintColor(),
//                unselectedColor = getTintColor()
//            )
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start = 16.dp)
        )
    }


    //----------------------------------------------------------------------------
    /*
    Row (
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .selectable(
                selected = (text == selectedOption),
                onClick = { onOptionSelected(text) },
                role = Role.RadioButton
            )
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = (text == selectedOption),
            onClick = null, // null recommended for accessibility with screenreaders
            colors = androidx.compose.material3.RadioButtonDefaults.colors(
                selectedColor = getTintColor(),
                unselectedColor = getTintColor()
            )

        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start = 16.dp)
        )
    }

*/

//    val selectedOption = remember { mutableStateOf("Option1") }

    /*

    Column {
        val (checkedState, onStateChange) = remember { mutableStateOf(false) }
        Row(
            Modifier
                .fillMaxWidth()
                .height(64.dp)
                .toggleable(
                    value = checkedState,
                    onValueChange = {
//                        checkedState = (selectedOption == text)
                        onStateChange(!checkedState)
                        if (checkedState) {
                            //remove from list
//                            actions?.removeTypeFromList(text)
                        } else {
                            //add to list
//                            actions?.addTypeToList(text)
                        }
                    },
                    role = Role.RadioButton
                )
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = checkedState,//selectedOption == text,
                onClick = onClick,
                colors = androidx.compose.material3.RadioButtonDefaults.colors(
                    selectedColor = getTintColor(),
                    unselectedColor = getTintColor()
                )
            )
            Text(text)
        }

//        RadioButton(
//            selected = selectedOption.value == "Option2",
//            onClick = { selectedOption.value = "Option2" }
//        )
//        Text("Option 2")
    }

    */
}