package cz.mendelu.pef.thoughtsreader.ui.screens.inputObject

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.model.db.Label
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeRadioButton
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.PlacesScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin

@Destination
@Composable
fun InputObjectScreen(
    navigator: DestinationsNavigator
){
    val viewModel = hiltViewModel<InputObjectVM>()
    val uiState: MutableState<UIState<List<Label>, InputObjectErrors>> = rememberSaveable { mutableStateOf(UIState()) }

    val (selectedOption, onOptionSelected) = remember { mutableStateOf("") }

    viewModel.uiState.value.let {
        uiState.value = it
    }

    LaunchedEffect(key1 = 1) {
        viewModel.loadLabels()
    }



    //GPS
/*
    // permission for gps
    //gps
    var locationCallback: LocationCallback? = null
    var fusedLocationClient: FusedLocationProviderClient? = null
    var locationRequired = true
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
    //GPS

 */

    BaseScreen(
        topBarText = stringResource(R.string.IanO_title),
        onBackClick = {
            navigator.popBackStack()
        },
        showLoading = uiState.value.loading,
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(basicMargin()),
                horizontalArrangement = Arrangement.Center
            ) {
                OrangeButton(
                    text = stringResource(R.string.BTN_continue) + if (selectedOption != "") " ($selectedOption)" else "",
                    enabled = selectedOption != ""
                ) {
                    navigator.navigate(PlacesScreenDestination(selectedOption))
                }
            }
        }

    ) {
        InputObjectScreenContent(
            paddingValues = PaddingValues(basicMargin()),
            options = uiState.value.data,
            navigator = navigator,
            selectedOption = selectedOption,
            onOptionSelected = onOptionSelected
        )
    }
}

@Composable
fun InputObjectScreenContent(
    paddingValues: PaddingValues,
    options: List<Label>?,
    onOptionSelected: (String) -> Unit,
    selectedOption: String,
    navigator: DestinationsNavigator
){
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth(),
//        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Text(
            stringResource(R.string.IanO_choose_category_of_object),
            style = MaterialTheme.typography.titleMedium
        )

        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment =  Alignment.CenterHorizontally
        ) {
            Column(Modifier.selectableGroup()) {
                options?.forEach {
                    OrangeRadioButton(
                        text = it.name,
                        onOptionSelected = onOptionSelected,
                        selectedOption = selectedOption
                    )
                }
            }
//            Spacer(modifier = Modifier.padding(PaddingValues(basicMargin())))
        }
    }
}
