package cz.mendelu.pef.thoughtsreader.ui.screens.map

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.clustering.ClusterManager
import com.google.maps.android.clustering.algo.GridBasedAlgorithm
import com.google.maps.android.clustering.view.ClusterRenderer
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapEffect
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.MapsComposeExperimentalApi
import com.google.maps.android.compose.rememberCameraPositionState
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.map.CustomMapRenderer
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.model.api.Location
import cz.mendelu.pef.thoughtsreader.model.api.MyResponse
import cz.mendelu.pef.thoughtsreader.model.db.Place
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.PlaceholderScreenContent
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.DetailScreenDestination

@Destination
@Composable
fun MapScreen(
    types: ArrayList<String>,
    currentLocation: Location,
    navigator: DestinationsNavigator
) {

    val viewModel = hiltViewModel<MapScreenVM>()
    viewModel.types = types
//    println("*$types")
//    println("** ${viewModel.types}")

    viewModel.uiState.value.let {
        when(it){
            MapScreenUIState.Init -> {
//                println(viewModel.fromArrayListToOneString())
                viewModel.getResponse(
                    latitude = currentLocation.lat ?: 49.1951,
                    longitude = currentLocation.lng ?: 16.6068,
                    keyword = viewModel.fromArrayListToOneString())
            }
            MapScreenUIState.Success -> {
                viewModel.uiState.value = MapScreenUIState.Default
            }
            MapScreenUIState.Default -> {}
        }
    }

    val apiUiState: MutableState<UIState<MyResponse, MapErrors>> = rememberSaveable { mutableStateOf(
        UIState()
    ) }

    viewModel.apiUiState.value.let {
        apiUiState.value = it
    }

    BaseScreen(
        topBarText = stringResource(R.string.Map_title), //+ "${apiUiState.value.data?.results?.size}"
        onBackClick = {
            navigator.popBackStack()
        },
        drawFullScreenContent = true,
        showLoading = apiUiState.value.loading,
        placeholderScreenContent = if (apiUiState.value.errors != null) {
            PlaceholderScreenContent(
                image = null, //R.drawable.undraw_warning,
                text = stringResource(id = apiUiState.value.errors!!.communicationError)
            )
        } else null
    ) {
        MapScreenContent(
            paddingValues = it,
            navigator = navigator,
            mapData = viewModel.convertFromMyResponseToPlace(apiUiState.value.data!!),
            currentLocation = currentLocation,
            viewModel = viewModel
        )
    }
}

@OptIn(MapsComposeExperimentalApi::class)
@Composable
fun MapScreenContent(
    paddingValues: PaddingValues,
    navigator: DestinationsNavigator,
    mapData: MutableList<Place>,
    currentLocation: Location,
    viewModel: MapScreenVM
) {
    // map
    val mapUiSettings by remember {
        mutableStateOf(
            MapUiSettings(
                compassEnabled = true,
                zoomControlsEnabled = false,
                mapToolbarEnabled = false,
                myLocationButtonEnabled = true
            )
        )
    }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            LatLng(
                currentLocation.lat ?: 49.1951,
                currentLocation.lng ?: 16.6068,
            ), 10f
        )
    }

    val context = LocalContext.current
    // nemuzu dat normalni promennou kvuli rekompozici -> by remember
    var googleMap by remember { mutableStateOf<GoogleMap?>(value = null) }
    var clusterManager by remember { mutableStateOf<ClusterManager<Place>?>(value = null) }
    var clusterRenderer by remember { mutableStateOf<ClusterRenderer<Place>?>(value = null) }


    Box(
        Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        GoogleMap(
            modifier = Modifier.fillMaxHeight(),
            uiSettings = mapUiSettings,
            cameraPositionState = cameraPositionState,
            properties = MapProperties(isMyLocationEnabled = true)
        ) {

            if (mapData.isNotEmpty()) {
                // ziskani objekt mapy
                MapEffect(mapData) {
                    if (googleMap == null) {
                        // nechci rekompozicovat neustale, jen na zacatku
                        googleMap = it
                    }
                    if (clusterManager == null) {
                        clusterManager = ClusterManager<Place>(context, googleMap)
                        clusterRenderer = CustomMapRenderer(
                            context = context,
                            map = googleMap!!,
                            manager = clusterManager!!
                        )
                        clusterManager?.apply {
                            algorithm = GridBasedAlgorithm()
                            renderer = clusterRenderer
                            renderer?.setOnClusterItemClickListener {
                                viewModel.findPlace(it)
                                navigator.navigate(DetailScreenDestination(it, viewModel.placeToShow != null))
                                true
                            }
                        }
                        // nasypani dat do cluster manager
                        clusterManager?.addItems(mapData)
                    }
                    // ve chvili, kdy se kamera zastavi
                    googleMap?.setOnCameraIdleListener {
                        // v tu chvili proved clusterovani
                        clusterManager?.cluster()
                    }
                }


            } else {
                val toastText = stringResource(R.string.Map_places_not_found)

                LaunchedEffect(1) {
                    Toast.makeText(
                        context,
                        toastText,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            /*
        Row(modifier = Modifier.align(Alignment.BottomCenter)) {
            OutlinedButton(
                modifier = Modifier
                    .padding(
                        start = 16.dp,
                        end = 16.dp,
                        bottom = 16.dp
                    ),
                onClick = {

                },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White
                )
            ) {
                Text(text = "Create polylines")
            }

            OutlinedButton(
                modifier = Modifier
                    .padding(
                        start = 16.dp,
                        end = 16.dp,
                        bottom = 16.dp
                    ),
                onClick = {

                },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White
                )
            ) {
                Text(text = "Hide part of polylines")
            }
        }

 */
        }
    }
}
