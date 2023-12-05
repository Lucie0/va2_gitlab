package cz.mendelu.pef.hw2.ui.screens

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.hw2.architecture.BaseViewModel
import cz.mendelu.pef.hw2.architecture.CommunicationResult
import cz.mendelu.pef.hw2.communication.IRemoteRepository
import cz.mendelu.pef.hw2.communication.RemoteRepositoryImpl
import cz.mendelu.pef.hw2.database.Restaurant
import cz.mendelu.pef.hw2.model.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainVM
    @Inject constructor (
        private val remoteRepository: RemoteRepositoryImpl
    ) : BaseViewModel() {

//    val uiState: MutableState<UiState<List<Restaurant>, MarkerClusteringErrors>> = mutableStateOf(UiState(loading = false))
    val uiState: MutableState<UiState<MapData, MarkerClusteringErrors>> = mutableStateOf(UiState(loading = false))

    private var mapData = MapData()

    init {
        launch {
            launchRestaurants()
            launchBounds()
        }
    }

    private suspend fun launchRestaurants() {
        val result = remoteRepository.getAllRestaurants()

        when (result) {
            is CommunicationResult.ConnectionError -> {
                println("ConnectionError")
            }

            is CommunicationResult.Error -> {
                println("Error")
            }

            is CommunicationResult.Exception -> {
                println("Exception")
            }

            is CommunicationResult.Success -> {
                // todo uiState
                println("Success")
                println(result.data)
                mapData.restaurants = result.data
                uiState.value = UiState(
                    data = mapData,
                    errors = null
                )
            }
        }
    }

    private suspend fun launchBounds() {
        val result = remoteRepository.getBounds()

        when (result) {
            is CommunicationResult.ConnectionError -> {
                println("ConnectionError")
            }

            is CommunicationResult.Error -> {
                println("Error")
            }

            is CommunicationResult.Exception -> {
                println("Exception")
            }

            is CommunicationResult.Success -> {
                // todo uiState
                println("Success")
                println(result.data)
                mapData.bounds = result.data
                uiState.value = UiState(
                    data = mapData,
                    errors = null
                )
            }
        }
    }
}