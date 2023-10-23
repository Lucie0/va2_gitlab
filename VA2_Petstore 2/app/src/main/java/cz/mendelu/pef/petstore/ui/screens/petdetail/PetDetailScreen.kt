package cz.mendelu.pef.petstore.ui.screens.petdetail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.UIState
import cz.mendelu.pef.petstore.ui.elements.BaseScreen
import cz.mendelu.pef.petstore.ui.elements.PlaceholderScreenContent

@Destination
@Composable
fun PetDetailScreen(
//    idPet: Long,
    pet: Pet,
    navigator: DestinationsNavigator,

) {

    val viewModel = hiltViewModel<PetDetailVM>()
//    viewModel.id = idPet

    val uiState: MutableState<UIState<Pet, PetDetailErrors>> = rememberSaveable { mutableStateOf(UIState()) }


    viewModel.petDetailUIState.value.let {
        uiState.value = it
    }

//    viewModel.loadPet(idPet)
//    viewModel.loadPet(idPet)

    BaseScreen(
        topBarText = "Detail of the Pet ${pet.name ?: ""}", //--> ERROR vyhazuje nullPointerEx???
        drawFullScreenContent = false,
        showLoading = uiState.value.loading,
        placeholderScreenContent = if (uiState.value.errors != null) {
            PlaceholderScreenContent(
                image = R.drawable.undraw_warning,
                text = stringResource(id = uiState.value.errors!!.communicationError)
            )
        } else null,
        onBackClick = {
            navigator.popBackStack()
        }
    ) {
        PetDetailScreenContent(
            paddingValues = it,
            pet = pet,
        )
    }
}

@Composable
fun PetDetailScreenContent(
    paddingValues: PaddingValues,
    pet: Pet?,
) {

//    if(pet != null) {
//        Row(
//            verticalAlignment = Alignment.CenterVertically
//        ) {


    Column (
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        if (pet?.photoUrls != null) {
            pet.photoUrls!!.forEach {
                // if photo url is valid? obalit to cele?
                Image(
//                        painter = rememberAsyncImagePainter(it),
                    painter = rememberAsyncImagePainter("https://colormadehappy.com/wp-content/uploads/2022/02/How-to-draw-a-cute-dog-6.jpg"),
                    contentDescription = null,
                    modifier = Modifier
                        .size(256.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.height(20.dp))

            }
        }
        Box(modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .padding(start = 16.dp)) {
//                item {
            Column() {
//                Text("Hello world!!!")
                Text(pet?.name ?: "No name",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 30.sp
                )
                Text(pet?.status ?: "No status")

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
        }
    }
//            }
}
//    } else {
//        Text("Pet was not found... probably deleted...")
//    }
