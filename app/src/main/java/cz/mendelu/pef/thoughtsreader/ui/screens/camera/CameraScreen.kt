package cz.mendelu.pef.thoughtsreader.ui.screens.camera

import androidx.compose.runtime.Composable
import com.google.mlkit.vision.label.ImageLabel
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.model.Label
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.ObjectIdentifiedScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.PokScreenDestination

@Composable
fun CameraScreen(
    labels: ArrayList<Label>,
    navigator: DestinationsNavigator,
){
    OrangeButton(
        text = "Pokračovat",
    ) {
        navigator.navigate(ObjectIdentifiedScreenDestination(labels = labels))
//        navigator.navigate(PokScreenDestination(label = Label(100)))
    }
}