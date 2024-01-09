package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.google.mlkit.vision.label.ImageLabel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.model.Label
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.PlacesScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.basicTextColor
import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin

@Destination
@Composable
fun ObjectIdentifiedScreen(
    labels: ArrayList<Label>,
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
            labels = labels,
            navigator = navigator
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ObjectIdentifiedScreenContent(
    paddingValues: PaddingValues,
    labels: ArrayList<Label>,
    navigator: DestinationsNavigator
) {
//    Column(
//        modifier = Modifier.padding(paddingValues)
//    ) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        //label "Objekt identifikován jako"
        Text("Objekt identifikován jako")
        // label Zvire

        var expanded by remember { mutableStateOf(false) }
        var selectedOptionText by remember { mutableStateOf("") }


        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {
                expanded = !expanded
            }
        ) {
            TextField(
                readOnly = true,
                value = selectedOptionText,
                placeholder = { Text("Choose category") },
                onValueChange = { },
                label = { Text("Category") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = expanded,
                    )
                },
                colors = ExposedDropdownMenuDefaults.textFieldColors(
                    unfocusedContainerColor = Color.Transparent,
                    focusedContainerColor = Color.Transparent,
                    unfocusedIndicatorColor = getTintColor(),
                    focusedIndicatorColor = basicTextColor(),
                    focusedLabelColor = getTintColor(),
                    unfocusedLabelColor = basicTextColor(),
                    focusedTrailingIconColor = basicTextColor(),
                    unfocusedTrailingIconColor = basicTextColor(),
                ),
                modifier = Modifier.menuAnchor(),
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                },
            ) {
                labels?.forEach { opt ->
                    DropdownMenuItem(
                        text = {
                            Text(text = opt.name ?: "no name")
                        },
                        onClick = {
                            selectedOptionText = opt.name ?: "no name"
                            expanded = false
                        },
                        colors = MenuDefaults.itemColors(getTintColor()) // barva options
                    )
                }
            }
        }

        // text (vybrano)
        // chip -- kategorie, co vybrano

        Spacer(modifier = Modifier.padding(PaddingValues(halfMargin())))
        // tlacitko Pokracovat
        OrangeButton(text = "Pokračovat") {
            // todo
        }


        // tlacitko Zkusit znovu
        // todo ikonka

        OrangeButton(
            text = "Zkusit znovu",
            icon = Icons.Rounded.RestartAlt
        ) {
            // todo
        }

        // tlacitko Pokracovat
        OrangeButton(text = "Pokračovat") {
            // todo predavat arraylist nebo jen jednu polozku, kterou si uivate vybere?
            navigator.navigate(PlacesScreenDestination(label = labels.get(0)))
        }
    }
}