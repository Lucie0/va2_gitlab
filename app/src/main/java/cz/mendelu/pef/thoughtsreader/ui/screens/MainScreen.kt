package cz.mendelu.pef.thoughtsreader.ui.screens

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.MainActivity
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.model.Label
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.CannotRecognizeObjectScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.InputObjectScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.MapScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.ObjectIdentifiedScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.PlacesScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.getBackgroundColor
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin
import cz.mendelu.pef.thoughtsreader.vision.CameraXLivePreviewActivity
import java.lang.Exception

import androidx.activity.result.registerForActivityResult
import cz.mendelu.pef.thoughtsreader.MainActivity

@RootNavGraph(start = true)
@Destination(start = true)
@Composable
fun MainScreen(
    navigator: DestinationsNavigator
){

    val systemUiController = rememberSystemUiController()
    if(isSystemInDarkTheme()){
        systemUiController.setSystemBarsColor(
            color = getBackgroundColor()
        )
    } else {
        systemUiController.setSystemBarsColor(
            color = getBackgroundColor()
        )
    }
    BaseScreen(
        topBarText = "Thoughts Reader",
    ) {
        MainScreenContent(
            paddingValues = PaddingValues(halfMargin()),
            navigator = navigator
        )
    }
}

@Composable
fun MainScreenContent(
    paddingValues: PaddingValues,
    navigator: DestinationsNavigator?
){
    val context = LocalContext.current as MainActivity
//    val image: ImageBitmap = loadImageResource(id = R.drawable.va2_design).value.asImageBitmap()

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // TODO ikonka
        Image(
            painterResource(R.drawable.va2_design),
            contentDescription = "",
            contentScale = ContentScale.Crop,
            modifier = Modifier.padding()
            )

        // tlacitko Vyfotit objekt
        OrangeButton(text = "InputObjectScreen Vyfotit objekt", ) {
            navigator!!.navigate(InputObjectScreenDestination())
        }

//        OrangeButton(text = "Text", icon = Icons.Rounded.RestartAlt) {
//            navigator!!.navigate(InputObjectScreenDestination())
//        }
        // tlacitko Rucne vyhledat
        OrangeButton(text = "ObjectIdentified Vyfotit objekt", ) {
//            var labels = listOf<ImageLabel>(ImageLabel("pok1",0.5f, 0),ImageLabel("pok2",0.5f, 0),ImageLabel("pok1",0.5f, 0))
            val labels = arrayListOf<Label>(Label(100, "pok1"),Label(99, "pok2"))
            navigator!!.navigate(ObjectIdentifiedScreenDestination(labels = labels))//labels = labels))
        }
        // tlacitko Info
        OrangeButton(text = "CannotRecognizeObject Info", ) {
            navigator!!.navigate(CannotRecognizeObjectScreenDestination(Exception("MyException")))
        }

        // ------------- testovaci
        OrangeButton(text = "Places", ) {
            navigator!!.navigate(PlacesScreenDestination(label = Label(0, "pokus")))
        }

        OrangeButton(text = "Map", ) {
            navigator!!.navigate(MapScreenDestination(types = arrayListOf<String>("", "")))
        }

        OrangeButton(text = "Camera", ) {
            // fungujici
//            context.startActivity(Intent(context, CameraXLivePreviewActivity::class.java))

            // pro result
            context.startActivityForResult(Intent(context, CameraXLivePreviewActivity::class.java), 200)


//            startActivity(Intent(Context, CameraXLivePreviewActivity::class.java))
//            navigator!!.navigate(MapScreenDestination())
        }

    }

}


@Preview
@Composable
fun PreviewMainScreen() {
    BaseScreen(
        topBarText = "Thoughts Reader",
    ) {
        MainScreenContent(
            paddingValues = PaddingValues(halfMargin()),
            navigator = null
        )
    }
}