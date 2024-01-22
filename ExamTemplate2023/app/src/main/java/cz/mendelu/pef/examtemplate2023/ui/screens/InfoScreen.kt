package cz.mendelu.pef.examtemplate2023.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.ramcosta.composedestinations.annotation.Destination
import cz.mendelu.pef.examtemplate2023.model.Agify
import cz.mendelu.pef.examtemplate2023.model.Data
import cz.mendelu.pef.examtemplate2023.model.UIState
import cz.mendelu.pef.examtemplate2023.ui.elements.BaseScreen
import cz.mendelu.pef.examtemplate2023.ui.elements.PlaceholderScreenContent

@Destination()
@Composable
fun InfoScreen(
    name: String
) {
    val viewModel = hiltViewModel<InfoScreenVM>()
    val apiUiState: MutableState<UIState<Data, InfoScreenErrors>> = rememberSaveable { mutableStateOf(
        UIState()
    ) }

    viewModel.apiUiState.value.let {
        apiUiState.value = it
    }


    LaunchedEffect(key1 = 1){
        viewModel.getResponse(name)
    }
    BaseScreen(
        topBarText = "Info",
        showLoading = apiUiState.value.loading,
//        placeholderScreenContent = if (apiUiState.value.errors != null) {
//            PlaceholderScreenContent(
//                image = null,
//                text = stringResource(id = apiUiState.value.errors!!.communicationError)
//            )
//        } else null

    ) {
        InfoScreenContent(
            paddingValues = it,
//            data = Agify(1,"a", 5),
            data2 = apiUiState.value.data
//            data = apiUiState.value.data
        )
    }
}


@Composable
fun InfoScreenContent(
    paddingValues: PaddingValues,
//    data: Agify,
    data2: Data?
){
    Column(
        Modifier.padding(paddingValues).fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (data2 != null) {
            if (data2.agify != null) {
                Text(
                    "Name: ${data2.agify!!.name}",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text("Age: ${data2.agify!!.age}")
            } else {
                Text("Age not found")
            }

            if (data2.nationalize != null) {
                Text("Nationality: ${data2.nationalize?.country?.first()?.countryId}")
            } else {
                Text("Nationality not found")
            }

            Text("with probability: ${data2.nationalize?.country?.first()?.probability}")

            if (data2.randomUser != null) {
                AsyncImage(
                    model = data2.randomUser!!.results.first().picture?.large,
                    contentDescription = "",
                )
                Text("${data2.randomUser!!.results.first().picture?.large}")
            }
        } else {
            Text("Anything not found")
        }


    }

}