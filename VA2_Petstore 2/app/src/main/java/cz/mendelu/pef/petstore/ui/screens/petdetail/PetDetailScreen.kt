package cz.mendelu.pef.petstore.ui.screens.petdetail

import android.webkit.URLUtil
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.PlainTooltipBox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.Tag
import cz.mendelu.pef.petstore.ui.elements.BaseScreen

@OptIn(ExperimentalMaterial3Api::class)
@Destination
@Composable
fun PetDetailScreen(
//    idPet: Long,
    pet: Pet,
    navigator: DestinationsNavigator,

    ) {

    val viewModel = hiltViewModel<PetDetailVM>()
    val ctx = LocalContext.current
//    viewModel.id = idPet

//    val uiState: MutableState<UIState<Pet, PetDetailErrors>> = rememberSaveable { mutableStateOf(UIState()) }


//    viewModel.petsUIState.value.let {
//        uiState.value = it
//    }

//    viewModel.loadPet(idPet)

    BaseScreen(
        topBarText = "Detail of the Pet ${pet.name ?: ""}",
        drawFullScreenContent = true,
        showLoading = false, //uiState.value.loading,
//        placeholderScreenContent = if (uiState.value.errors != null) {
//            PlaceholderScreenContent(
//                image = R.drawable.undraw_warning,
//                text = stringResource(id = uiState.value.errors!!.communicationError)
//            )
//        } else null,
        onBackClick = {
            navigator.popBackStack()
        },
        actions = {
            PlainTooltipBox(
                tooltip = { Text("Delete") },
            ) {
                IconButton(onClick = {
                    viewModel.deletePet(petId = pet.id!!) // pet urcite id ma
                    Toast.makeText(ctx, "Pet was deleted", Toast.LENGTH_SHORT).show()
                    navigator.popBackStack()
                }) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_delete_24),
                        contentDescription = null,
                    )
                }

            }
        }
    ) {
        PetDetailScreenContent(
            paddingValues = it,
            pet = pet,
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PetDetailScreenContent(
    paddingValues: PaddingValues,
    pet: Pet,
) {
    // todo ERROR java.lang.RuntimeException: Parcelable encountered IOException writing serializable object (name = cz.mendelu.pef.petstore.model.UIState)
    // kdy z appku neocekavane zavru...
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(paddingValues),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        //  nezobrazuji se zadne obrazky!!!
        if (pet.photoUrls.isNullOrEmpty()) {
            Image(
                painter = rememberAsyncImagePainter("https://colormadehappy.com/wp-content/uploads/2022/02/How-to-draw-a-cute-dog-6.jpg"),
                contentDescription = null,
                modifier = Modifier
                    .size(256.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(20.dp))

        } else if (pet.photoUrls != null && pet.photoUrls!!.isNotEmpty()) {
            Image(
                painter = rememberAsyncImagePainter(pet.photoUrls!!.first()),
                contentDescription = null,
                modifier = Modifier
                    .size(256.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
//        Box(modifier = Modifier
//            .align(Alignment.CenterHorizontally)
////            .padding(start = 16.dp)
//        ) {
//                item {
        Column(modifier = Modifier.align(Alignment.CenterHorizontally)) {
//                Text("Hello world!!!")
            Text(
                pet.name ?: "No name",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 30.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Divider()

            MyRow("status: ", pet.status ?: "No status")
            MyRow(tag = "category: ", text = pet.category?.name ?: "not set")
            MyRow(tag = "tags: ", text = convertTags(tags = pet.tags))

            Divider()

            if (!pet.photoUrls.isNullOrEmpty()) {
                FlowRow(modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    pet.photoUrls!!.forEach {
                        if (it != pet.photoUrls!![0]) {
                            // if photo url is valid? obalit to cele?
                            // todo kontrola, jestli url obsahuje obrazek
                            if (URLUtil.isValidUrl(it)) {
                                Image(
//                        painter = rememberAsyncImagePainter(it),
                                    painter = rememberAsyncImagePainter(it),
//            rememberAsyncImagePainter("https://colormadehappy.com/wp-content/uploads/2022/02/How-to-draw-a-cute-dog-6.jpg"),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(128.dp)
                                        .clip(CircleShape)
                                )
                                Spacer(modifier = Modifier.width(20.dp))
                            }
                        }
                    }
                }

            }


//            Text(
//                pet?.status ?: "No status",
//                modifier = Modifier.align(Alignment.CenterHorizontally)
//            )
//            Divider()
//            Text(
//                text = "category: ${pet?.category?.name ?: "not set"}",
//                modifier = Modifier.align(Alignment.CenterHorizontally)
//            )
//            Divider()
//            Text(
//                text = "tags:\n${convertTags(tags = pet?.tags)}",
//                modifier = Modifier
//                    .align(Alignment.CenterHorizontally)
//                    .widthIn(0.dp, 256.dp),
//                overflow = TextOverflow.Clip
//            )

//                Text(
//                text = "○ id: ${pet.id}",
//                color = Color.Black,
//            )
//            Text(
//                text = "○ category: ${pet.category?.name ?: "not set"}",
//                color = Color.Black
//
//            )
//            Text(
//                text = "○ tags: ${convertTags(tags = pet.tags)}",
//                color = Color.Black
//            )
//                    Text(pet.id.toString(), color = Color.Black)
//                    Text(pet.name.toString(), color = Color.Black)
        }
//        }
    }

//            }
}
//    } else {
//        Text("Pet was not found... probably deleted...")
//    }


fun convertTags(tags: List<Tag>?): String {
    var string: String = "not set, "

    if (!tags.isNullOrEmpty()) {
        string = ""
        tags.forEach {
            string += "${it.name},\n"
        }
    }

    return string.dropLast(2)
}

@Composable
fun MyRow(tag: String, text: String){
    val configuration = LocalConfiguration.current

//    val screenHeight = configuration.screenHeightDp.dp
    val screenWidth = configuration.screenWidthDp.dp

    Row {
        Column (modifier = Modifier.width(screenWidth/2)) {
            Text(text = tag,modifier = Modifier.align(Alignment.End))
        }
        Column (modifier = Modifier.width(screenWidth/2)) {
            Text(text = text,
                modifier = Modifier.align(Alignment.Start))

        }
    }
}