package cz.mendelu.pef.thoughtsreader.ui.screens.places

import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.MainActivity
import cz.mendelu.pef.thoughtsreader.model.Location
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeCheckBox
import cz.mendelu.pef.thoughtsreader.ui.elements.PlaceholderScreenContent
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.MapScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin

@Destination
@Composable
fun PlacesScreen(
//    labels: ArrayList<Label>,
    label: String,
    navigator: DestinationsNavigator
) {

    val viewModel = hiltViewModel<PlacesScreenVM>()
    viewModel.keyword = label



//    val uiState: MutableState<UIState<MyResponse, PlacesErrors>> = rememberSaveable { mutableStateOf(UIState()) }
    val apiUiState: MutableState<UIState<List<String>, PlacesErrors>> = rememberSaveable { mutableStateOf(UIState()) }
    var types: MutableState<List<String>> = rememberSaveable { mutableStateOf(listOf()) }

    viewModel.apiUiState.value.let {
        apiUiState.value = it
    }
    viewModel.types.let {
//        println("*** aktualizace")
        types = it
    }

    // permission for gps
    //gps
    var locationCallback: LocationCallback? = null
    var fusedLocationClient: FusedLocationProviderClient? = null
    var locationRequired = false
    //end gps
    val context = LocalContext.current
    val permissions = arrayOf(
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.ACCESS_FINE_LOCATION
    )
    var currentLocation by remember {
        mutableStateOf(Location(0.toDouble(), 0.toDouble()))
    }
    fusedLocationClient = LocationServices.getFusedLocationProviderClient(context as MainActivity)
    locationCallback = object : LocationCallback() {
        override fun onLocationResult(p0: LocationResult) {
            for (lo in p0.locations) {
                // Update UI with location data
                currentLocation = Location(lo.latitude, lo.longitude)
            }
        }
    }
    val launcherMultiplePermissions = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissionsMap ->
        val areGranted = permissionsMap.values.reduce { acc, next -> acc && next }
        if (areGranted) {
            locationRequired = true
            viewModel.startLocationUpdates(locationCallback, fusedLocationClient)
            Toast.makeText(context, "Permission Granted", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, "Permission Denied", Toast.LENGTH_SHORT).show()
        }
    }

    if (permissions.all {
            ContextCompat.checkSelfPermission(
                context,
                it
            ) == PackageManager.PERMISSION_GRANTED
        }) {
        // Get the location
        viewModel.startLocationUpdates(locationCallback, fusedLocationClient)
    } else {
        launcherMultiplePermissions.launch(permissions)
    }

    LaunchedEffect(label) {
        viewModel.getResponse(
            latitude = (if(currentLocation.lat != 0.0) currentLocation.lat else 49.1951)!!,
            longitude = (if(currentLocation.lng != 0.0) currentLocation.lng else 16.6068)!!,
            keyword = viewModel.keyword
        )
    }

    if (currentLocation.lat == 0.0) {
        Toast.makeText(context, "Čekání na GPS...", Toast.LENGTH_SHORT).show()
    }

    BaseScreen(
        topBarText = "Places",
        onBackClick = {
            navigator.popBackStack()
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(basicMargin()),
                horizontalArrangement = Arrangement.Center
            ) {
                // tlacitko Zobrazit v mape
                OrangeButton(
                    text = "Zobrazit v mapě",
                    enabled = viewModel.types.value.isNotEmpty() && currentLocation.lat != 0.0
                ) {
                    navigator.navigate(MapScreenDestination(
                        types = viewModel.getTypesInArrayList(),
                        currentLocation = currentLocation)
                    )
                    viewModel.emptyList()
                }
            }
        },
        drawFullScreenContent = true,
        showLoading = apiUiState.value.loading,
        placeholderScreenContent = if (apiUiState.value.errors != null) {
            PlaceholderScreenContent(
                image = null,
                text = stringResource(id = apiUiState.value.errors!!.communicationError))
        } else if (apiUiState.value.data?.isEmpty() == true) {
            PlaceholderScreenContent(
                image = null,
                text = "Nenalezeny žádné výsledky, vyberte jinou kategorii."
            )
        } else null

    ) {
        PlacesScreenContent(
            paddingValues = it,
            navigator = navigator,
            data = apiUiState.value.data,
            actions = viewModel,
            currentLocation = currentLocation
        )
    }
}

@Composable
fun PlacesScreenContent(
    paddingValues: PaddingValues,
    navigator: DestinationsNavigator,
//    data: MyResponse?
    data: List<String>?,
    actions: PlacesScreenVM,
    currentLocation: Location
) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(basicMargin()),
    ) {
        Text("Choose type of place to show in map:", style = MaterialTheme.typography.titleMedium)
//        Text(text = "Latitude : " + currentLocation.lat)
//        Text(text = "Longitude : " + currentLocation.lng)

        LazyColumn(
            modifier = Modifier
                .padding(basicMargin()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
//                Text(
//                    "Choose type of place to show in map",
//                    style = MaterialTheme.typography.titleMedium
//                )
                // checkboxy
                data?.forEach {
                    OrangeCheckBox(actions.removeDashesFromText(it), actions)
                }

//                Spacer(modifier = Modifier.padding(basicMargin()))


            }
        }
    }
}

//@SuppressLint("MissingPermission")
//fun startLocationUpdates(
//    locationCallback: LocationCallback?,
//    fusedLocationClient: FusedLocationProviderClient?
//) {
//    locationCallback?.let {
//        val locationRequest = LocationRequest.create().apply {
//            interval = 10000
//            fastestInterval = 5000
//            priority = LocationRequest.PRIORITY_HIGH_ACCURACY
//        }
//        fusedLocationClient?.requestLocationUpdates(
//            locationRequest,
//            it,
//            Looper.getMainLooper()
//        )
//    }
//}