package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.MainActivity
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.InfoScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.InputObjectScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.ListOfPlacesScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.ObjectIdentifiedScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin
//import cz.mendelu.pef.thoughtsreader.ui.theme.getBackgroundColor

//const val TestTagImage = context.getString(R.string.M_testtagimage)
//const val TestTagBTNPhoto = context.getString(R.string.testtagbtnphoto)
//const val TestTagBTNSelect = context.getString(R.string.testtagbtnselect)
//const val TestTagBTNInfo = context.getString(R.string.M_testtagbtninfo)

@RootNavGraph(start = true)
@Destination(start = true)
@Composable
fun MainScreen(
    navigator: DestinationsNavigator
){
//    LocationScreen()

    val viewModel = hiltViewModel<MainScreenVM>()
    viewModel.setEmptyLabels()

    val systemUiController = rememberSystemUiController()
    if(isSystemInDarkTheme()){
        systemUiController.setSystemBarsColor(
            color = MaterialTheme.colorScheme.background
        )
    } else {
        systemUiController.setSystemBarsColor(
            color = MaterialTheme.colorScheme.background
        )
    }
    BaseScreen(
        topBarText = stringResource(id = R.string.app_name),
    ) {
        MainScreenContent(
            paddingValues = PaddingValues(basicMargin()),
            navigator = navigator
        )
    }
}

@Composable
fun MainScreenContent(
    paddingValues: PaddingValues,
    navigator: DestinationsNavigator
){
    val context = LocalContext.current as MainActivity
//    val image: ImageBitmap = loadImageResource(id = R.drawable.va2_design).value.asImageBitmap()

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ikonka
        Image(
            painterResource(R.drawable.va2_design),
            contentDescription = "",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .padding(basicMargin() * 2)
//                .testTag(TestTagImage)
            )

        // tlacitko Vyfotit objekt
        OrangeButton(
            text = stringResource(R.string.M_identification_photo),
//            modifier = Modifier.testTag(TestTagBTNPhoto)
        ) {
            //            var labels = listOf<ImageLabel>(ImageLabel("pok1",0.5f, 0),ImageLabel("pok2",0.5f, 0),ImageLabel("pok1",0.5f, 0))
//            val labels = arrayListOf<Label>(Label(100, "chair"), Label(99, "musical instrument"))
            navigator.navigate(ObjectIdentifiedScreenDestination())//labels = labels))
        }

//        OrangeButton(text = "Text", icon = Icons.Rounded.RestartAlt) {
//            navigator!!.navigate(InputObjectScreenDestination())
//        }
        // tlacitko Rucne vyhledat
        OrangeButton(
            text = stringResource(R.string.M_identification_choose),
//            modifier = Modifier.testTag(TestTagBTNSelect)
        ) {
            navigator.navigate(InputObjectScreenDestination())
        }

        OrangeButton(text = stringResource(R.string.M_favorite_places)) {
            navigator.navigate(ListOfPlacesScreenDestination())
        }
        // tlacitko Info
        OrangeButton(
            text = stringResource(R.string.M_info),
//            modifier = Modifier.testTag(TestTagBTNInfo)
        ) {
            navigator.navigate(InfoScreenDestination())
//            navigator!!.navigate(CannotRecognizeObjectScreenDestination(Exception("MyException")))
        }

        // ------------- testovaci
//        OrangeButton(text = "Detail", ) {
//            navigator.navigate(DetailScreenDestination(place = Place(
//                16.7, 14.9, "Adresa", "Kvetinarstvi", "true", 4.5, listOf("florist",
//                    "store" ,"point_of_interest","establishment"))
//            ))
//        }



//        OrangeButton(text = "Camera", ) {
//            // fungujici
////            context.startActivity(Intent(context, CameraXLivePreviewActivity::class.java))
//
//            // pro result
//            context.startActivityForResult(Intent(context, CameraXLivePreviewActivity::class.java), 200)
//
//
////            startActivity(Intent(Context, CameraXLivePreviewActivity::class.java))
////            navigator!!.navigate(MapScreenDestination())
//        }

    }

}


//@Preview
//@Composable
//fun PreviewMainScreen() {
//    BaseScreen(
//        topBarText = "Thoughts Reader",
//    ) {
//        MainScreenContent(
//            paddingValues = PaddingValues(basicMargin()),
//            navigator = null
//        )
//    }
//}