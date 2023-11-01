package cz.mendelu.pef.examtemplate2023.ui.screens

import android.graphics.fonts.FontStyle
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.examtemplate2023.model.Category
import cz.mendelu.pef.examtemplate2023.model.Joke
import cz.mendelu.pef.examtemplate2023.model.UiState
import cz.mendelu.pef.examtemplate2023.ui.elements.BaseScreen
import dagger.hilt.android.lifecycle.HiltViewModel

@Destination(start = true)
@RootNavGraph(start = true)
@Composable
fun MainScreen(){

    val viewModel = hiltViewModel<MainScreenVM>()
    // zpracovani vstupu
    val uiState: MutableState<UiState<Joke, MainScreenErrors>> = rememberSaveable { mutableStateOf(UiState()) }

    // poslech nad uistatem
    viewModel.uiState.value.let {
        uiState.value = it
    }

    BaseScreen(
        topBarText = "Random jokes",
        showLoading = uiState.value.loading
    ) {
        MainScreenContent(
            paddingValues = it,
            data = uiState.value.data ?: Joke(
                arrayOf("animal"),
//                listOf(Category("animal")),
                "2020-01-05 13:42:19.576875",
                "https://assets.chucknorris.host/img/avatar/chuck-norris.png",
                "bmom6jqftpqgokh8adtolw",
                "2020-01-05 13:42:19.576875",
                "https://api.chucknorris.io/jokes/bmom6jqftpqgokh8adtolw",
                "MY JOKE: CNF means Chuck Norris Normal Form."
                        //"Chuck Norris once rode a nine foot grizzly bear through an automatic car wash, instead of taking a shower."
            ),
            viewModel = viewModel
        )
    }

}

@Composable
fun MainScreenContent(
    paddingValues: PaddingValues,
    data: Joke,
    viewModel: MainScreenVM
){
    Column (
        modifier = Modifier.padding(start = 8.dp,)
    ){
        Text("Category: " + viewModel.listOfCategories[viewModel.currentCategory], fontWeight = FontWeight.Bold)
        // todo spravit datum
        Text("Created at: " + (data.createdAt ?: "no data"))
        Text("Updated at: " + (data.updatedAt ?: "no data"))
        Text("Id: " + (data.id ?: "no data"))
        Text("Url of joke: " + (data.url ?: "no data"))

        Text(data.iconUrl.toString(), color = Color.Black)


        Spacer(modifier = Modifier.padding(8.dp))

        Divider()
        Text(
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(32.dp),
            text = data.value ?: "No data",
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
            lineHeight = 32.sp
        )
        Divider()

        // image is not found
        Image(
            painter = rememberAsyncImagePainter(data.iconUrl),
            contentDescription = null,
            modifier = Modifier
                .size(128.dp)
//                .clip(CircleShape)
        )

        Button(modifier = Modifier.align(Alignment.CenterHorizontally), onClick = {
            // todo novy request, s nahodnou kategorii, jinou nez prave aktualni
            viewModel.loadJoke()
        }) {
            Text("New joke")
        }
    }
}