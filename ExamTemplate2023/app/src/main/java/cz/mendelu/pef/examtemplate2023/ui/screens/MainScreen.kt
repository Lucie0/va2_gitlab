package cz.mendelu.pef.examtemplate2023.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.examtemplate2023.model.Agify
import cz.mendelu.pef.examtemplate2023.model.UIState
import cz.mendelu.pef.examtemplate2023.ui.elements.BaseScreen
import cz.mendelu.pef.examtemplate2023.ui.elements.PlaceholderScreenContent
import cz.mendelu.pef.examtemplate2023.ui.screens.destinations.InfoScreenDestination

@RootNavGraph(start = true)
@Destination(start=true)
@Composable
fun MainScreen(navigator: DestinationsNavigator,){

    val viewModel =  hiltViewModel<MainScreenVM>()
//
//    val apiUiState: MutableState<UIState<Agify, InfoScreenErrors>> = rememberSaveable { mutableStateOf(UIState()) }
//
//    viewModel.apiUiState.value.let {
//        apiUiState.value = it
//    }
//
//    LaunchedEffect(1) {
//        viewModel.getResponse("test")
//    }

    BaseScreen(
        topBarText = "Name",
//        showLoading = apiUiState.value.loading,
//        placeholderScreenContent = if (apiUiState.value.errors != null) {
//            PlaceholderScreenContent(
//                image = null,
//                text = stringResource(id = apiUiState.value.errors!!.communicationError))
//        } else null

    ) {
        MainScreenContent(
            paddingValues = it,
//            data = apiUiState.value.data,
            navigator = navigator,
            viewModel = viewModel
        )
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreenContent(
    paddingValues: PaddingValues,
//    data: Agify?,
    navigator: DestinationsNavigator,
    viewModel: MainScreenVM
){
    var name by rememberSaveable { mutableStateOf("") }

    var error = false

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
//        Text("Text")

        TextField(
            value = name,
            onValueChange = {
                name = it
            },
            supportingText = {
                if(name.length < 4){
                    Text("Alespon 4 znaky",color = Color.Red)
                }
            }
        )

        Spacer(modifier = Modifier.width(16.dp))

        Button(onClick = {
            if (viewModel.nameOK(name)) {
                navigator.navigate(InfoScreenDestination(name))
            }else {
                error = true
            }
        }) {
            Text("Analyzovat")
        }

//        Text("$data")
    }


}