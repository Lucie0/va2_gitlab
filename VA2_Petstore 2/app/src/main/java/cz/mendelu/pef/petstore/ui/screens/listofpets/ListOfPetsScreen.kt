package cz.mendelu.pef.petstore.ui.screens.listofpets

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.model.Pet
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
            uiState = uiState.value
        )
    }
}

@Composable
fun ListOfPetsScreenContent(
    paddingValues: PaddingValues,
    uiState: UIState<List<Pet>, ListOfPetsErrors>
){
    LazyColumn (modifier = Modifier.padding(paddingValues)) {
        if (uiState.data != null) {
            uiState.data!!.forEach {
                if (it.name != null) {
                    item {

                        Image(
                            painter = rememberAsyncImagePainter("https://upload.wikimedia.org/wikipedia/commons/thumb/7/76/Turkish_Angora_in_Ankara_Zoo_%28AOÇ%29.JPG/640px-Turkish_Angora_in_Ankara_Zoo_%28AOÇ%29.JPG"),
                            contentDescription = null,
                            modifier = Modifier.size(128.dp).clip(CircleShape)
                        )
                        Text(text = it.name!!, color = Color.Black)
                    }
                }
            }
        }
    }
}

