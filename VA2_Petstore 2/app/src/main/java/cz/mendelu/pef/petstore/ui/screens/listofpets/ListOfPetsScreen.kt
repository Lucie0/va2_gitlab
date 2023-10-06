package cz.mendelu.pef.petstore.ui.screens.listofpets

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.Tag
import cz.mendelu.pef.petstore.model.UIState
import cz.mendelu.pef.petstore.ui.elements.BaseScreen
import cz.mendelu.pef.petstore.ui.elements.PlaceholderScreenContent

//@Destination(start = true) // do teto obrazovky se dostane navigace; pocatecni
@Destination(route = "list_of_pets")
@Composable
fun ListOfPetsScreen(
    navigator: DestinationsNavigator
) {
    val viewModel = hiltViewModel<ListOfPetsVM>()
    // zpracovani vstupu
    val uiState: MutableState<UIState<List<Pet>, ListOfPetsErrors>> = rememberSaveable { mutableStateOf(UIState()) } // rememberSaveable si ulozi data i pri zmene orientace obrazovky

    // poslech nad uistatem
    viewModel.petsUIState.value.let {
        uiState.value = it
    }

    BaseScreen(
        topBarText = "List of Pets -- ${viewModel.petsStatus.toUpperCase()}",
        drawFullScreenContent = true,
        showLoading = uiState.value.loading,
        placeholderScreenContent = if (uiState.value.errors != null) {
            PlaceholderScreenContent(
                image = R.drawable.undraw_warning,
                text = stringResource(id = uiState.value.errors!!.communicationError))
        } else null
    ) {
        ListOfPetsScreenContent(
            paddingValues = it,
            uiState = uiState.value,
            actions = viewModel
        )
    }
}

@Composable
fun ListOfPetsScreenContent(
    paddingValues: PaddingValues,
    uiState: UIState<List<Pet>, ListOfPetsErrors>,
    actions: ListOfPetsActions
){
    LazyColumn (modifier = Modifier.padding(paddingValues)) {
        if (uiState.data != null) {
            uiState.data!!.forEach {
                if (it.name != null) {
                    item {
                        MyRow(
                            pet = it,
//                            imageResource = it.photoUrls?.get(0) ?: "https://colormadehappy.com/wp-content/uploads/2022/02/How-to-draw-a-cute-dog-6.jpg")
                            imageResource = actions.validPhotoUrl(photoUrls = it.photoUrls!!) // ?: "https://colormadehappy.com/wp-content/uploads/2022/02/How-to-draw-a-cute-dog-6.jpg"
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MyRow(pet: Pet, imageResource: String){
    Row (
        modifier = Modifier
            .background(Color.LightGray)
            .clip(RoundedCornerShape(5.dp))){
        Image(
            painter = rememberAsyncImagePainter(imageResource),
            contentDescription = null,
            modifier = Modifier
                .size(100.dp)
                .clip(shape = CircleShape)

        )

        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.padding()) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .height(32.dp)
                    .padding()
                    .fillMaxWidth()
                    .fillMaxHeight()
            ) {
                Text(
                    text = pet.name!!,
                    textAlign = TextAlign.Center,
                    color = Color.Black,
                )
            }


            Text(
                text = "○ id: ${pet.id}",
                color = Color.Black,
            )
            Text(
                text = "○ category: ${pet.category?.name ?: "not set"}",
                color = Color.Black

            )
            Text(
                text = "○ tags: ${convertTags(tags = pet.tags)}",
                color = Color.Black
            )
        }

    }
    Spacer(Modifier.height(16.dp))
}

fun convertTags(tags: List<Tag>?): String {
    var string: String = "not set"

    if (tags != null) {
        string = ""
        tags.forEach {
            string += "${it.name}, "
        }
    }

    return string
}