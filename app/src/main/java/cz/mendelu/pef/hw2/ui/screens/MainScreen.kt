package cz.mendelu.pef.hw2.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.clustering.ClusterManager
import com.google.maps.android.clustering.algo.GridBasedAlgorithm
import com.google.maps.android.clustering.view.ClusterRenderer
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapEffect
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.MapsComposeExperimentalApi
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.rememberCameraPositionState
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import cz.mendelu.pef.hw2.database.Restaurant
import cz.mendelu.pef.hw2.map.CustomMapRenderer
import cz.mendelu.pef.hw2.model.UiState
import cz.mendelu.pef.hw2.ui.elements.BaseScreen
import dagger.hilt.android.lifecycle.HiltViewModel

@Destination
@RootNavGraph(start = true)
@Composable
fun MainScreen(

){
    val viewModel = hiltViewModel<MainVM>()

    val uiState: MutableState<UiState<MapData, MarkerClusteringErrors>> =
        rememberSaveable { mutableStateOf(UiState()) }

    viewModel.uiState.value.let {
        uiState.value = it

    }

    BaseScreen(
        topBarText = "Map",
        drawFullScreenContent = true) {
        MainScreenContent(
            paddingValues = it,
            mapData = uiState.value.data

        )
    }
}

@OptIn(MapsComposeExperimentalApi::class)
@Composable
fun MainScreenContent(
    paddingValues: PaddingValues,
    mapData: MapData?
) {

    // map
    val mapUiSettings by remember {
        mutableStateOf(
            MapUiSettings(
                zoomControlsEnabled = false,
                mapToolbarEnabled = false
            )
        )
    }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(49.62352578743681, 15.346186434122867), 5f)
    }


//        LatLng(44.43, 26.09),
//        LatLng(44.03, 26.19),
//        LatLng(44.83, 26.49)

    // do mockapi
    //"latitude": 49.62352578743681,
    //"longitude": 15.346186434122867,

    // kvuli customMapRendereru potrebuju context
    val context = LocalContext.current
    // nemuzu dat normalni promennou kvuli rekompozici -> by remember
    var googleMap by remember { mutableStateOf<GoogleMap?>(value = null) }
    var clusterManager by remember { mutableStateOf<ClusterManager<Restaurant>?>(value = null) }
    var clusterRenderer by remember { mutableStateOf<ClusterRenderer<Restaurant>?>(value = null) }

    if (mapData != null) {
        clusterManager?.addItems(mapData.restaurants)
        clusterManager?.cluster()
    }

    Box(
        Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        GoogleMap(
            modifier = Modifier.fillMaxHeight(),
            uiSettings = mapUiSettings,
            cameraPositionState = cameraPositionState
        ) {
            if (mapData != null) {
                if (mapData.restaurants.isNotEmpty()) {
                    // ziskani objekt mapy
                    MapEffect(mapData) {
                        if (googleMap == null) {
                            // nechci rekompozicovat neustale, jen na zacatku
                            googleMap = it
                        }
                        if (clusterManager == null) {
                            clusterManager = ClusterManager<Restaurant>(context, googleMap)
                            clusterRenderer = CustomMapRenderer(
                                context = context,
                                map = googleMap!!,
                                manager = clusterManager!!
                            )

                            clusterManager?.apply {
//                            algorithm = GridBasedAlgorithm()
                                renderer = clusterRenderer
                                renderer?.setOnClusterItemClickListener {
                                    // navigace do detailscreeny
//                                navigator.navigate(DetailScreenDestination)
                                    true
                                }
                            }
                            // nasypani dat do cluster manager
                            clusterManager?.addItems(mapData.restaurants)
                        }

                        // ve chvili, kdy se kamera zastavi
                        googleMap?.setOnCameraIdleListener {
                            // v tu chvili proved clusterovani
                            clusterManager?.cluster()
                        }
                    }
                }

                if (mapData.bounds.isNotEmpty()) {

                    val points = mapData.bounds.map {
                        LatLng(it.latitude!!, it.longitude!!)
                    }

                    // polygon
                    Polygon(
                        points = points,
                        fillColor = Color.Transparent,
                        strokeColor = Color.Blue
                    )
                }
            }
        }
    }
}