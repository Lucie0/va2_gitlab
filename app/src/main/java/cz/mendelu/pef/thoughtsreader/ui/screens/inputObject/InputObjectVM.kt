package cz.mendelu.pef.thoughtsreader.ui.screens.inputObject

import android.annotation.SuppressLint
import android.os.Looper
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.model.db.Label
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InputObjectVM @Inject constructor(private val repository: IThoughtsReaderRepository
) : BaseViewModel(){

//    val petsUIState: MutableState<UIState<List<Pet>, ListOfPetsErrors>> = mutableStateOf(UIState())
    var uiState: MutableState<UIState<List<Label>, InputObjectErrors>> = mutableStateOf(UIState())
    var labels: List<Label> = listOf()

//    init {
//        loadLabels()
//    }

    fun loadLabels(){
        launch {
            repository.getAllLabels().collect(){
                uiState.value = UIState(
                    loading = false,
                    data = it,
                    errors = null
                )
            }
        }
    }


    @SuppressLint("MissingPermission")
    fun startLocationUpdates(
        locationCallback: LocationCallback?,
        fusedLocationClient: FusedLocationProviderClient?
    ) {
        locationCallback?.let {
            val locationRequest = LocationRequest.create().apply {
                interval = 10000
                fastestInterval = 5000
                priority = LocationRequest.PRIORITY_HIGH_ACCURACY
            }
            fusedLocationClient?.requestLocationUpdates(
                locationRequest,
                it,
                Looper.getMainLooper()
            )
        }
    }
}