package cz.mendelu.pef.thoughtsreader.ui.elements
//
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.DropdownMenuItem
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.ExposedDropdownMenuBox
//import androidx.compose.material3.ExposedDropdownMenuDefaults
//import androidx.compose.material3.MenuDefaults
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.MutableState
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import cz.mendelu.pef.thoughtsreader.ui.theme.basicTextColor
//import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor
//import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun <T> DropdownField(
//    expanded: MutableState<S>,
//    options: T,
//) {
//    ExposedDropdownMenuBox(
//        expanded = expanded,
//        onExpandedChange = {
//            expanded = !expanded
//        }
//    ) {
//        TextField(
//            readOnly = true,
//            value = selectedOptionText,
//            placeholder = { Text("Vyberte kategorii") },
//            onValueChange = { },
//            label = { Text("Category") },
//            trailingIcon = {
//                ExposedDropdownMenuDefaults.TrailingIcon(
//                    expanded = expanded,
//                )
//            },
//            colors = ExposedDropdownMenuDefaults.textFieldColors(
//                unfocusedContainerColor = Color.Transparent,
//                focusedContainerColor = Color.Transparent,
//                unfocusedIndicatorColor = getTintColor(),
//                focusedIndicatorColor = basicTextColor(),
//                focusedLabelColor = getTintColor(),
//                unfocusedLabelColor = basicTextColor(),
//                focusedTrailingIconColor = basicTextColor(),
//                unfocusedTrailingIconColor = basicTextColor(),
//            ),
//            modifier = Modifier.menuAnchor(),
//        )
//        ExposedDropdownMenu(
//            expanded = expanded,
//            onDismissRequest = {
//                expanded = false
//            },
//        ) {
//            options?.forEach { opt ->
//                DropdownMenuItem(
//                    text = {
//                        Text(text = opt.name ?: "no name")
//                    },
//                    onClick = {
//                        selectedOptionText = opt.name ?: "no name"
//                        expanded = false
//                    },
//                    colors = MenuDefaults.itemColors(getTintColor()) // barva options
//                )
//            }
//        }
//    }
//
//    // text (vybrano)
//    // chip -- kategorie, co vybrano
//
//    Spacer(modifier = Modifier.padding(PaddingValues(halfMargin())))
//    // tlacitko Pokracovat
//    OrangeButton(text = "Pokračovat") {
//        // todo
//    }
//}