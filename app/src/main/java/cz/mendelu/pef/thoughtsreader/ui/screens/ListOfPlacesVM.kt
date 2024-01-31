package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.model.db.Place
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListOfPlacesVM @Inject constructor(
    private val repository: IThoughtsReaderRepository
): BaseViewModel() {
    var uiState: MutableState<UIState<List<Place>, ListOfPlacesErrors>> = mutableStateOf(UIState())
    var places: List<Place> = listOf()

    fun loadPlaces(){
        launch {
            repository.getAllPlaces().collect(){
                places = it
                if (it.isEmpty()) {
                    uiState.value = UIState(
                        loading = false,
                        data = places,
                        errors = ListOfPlacesErrors(R.string.LOP_no_favorite_places)
                    )
                } else uiState.value = UIState(
                    loading = false,
                    data = places,
                    errors = null
                )
            }
        }
    }

//    private fun loadLabels(){
//        launch {
//            repository.getAllLabels().collect(){
//                uiState.value = UIState(
//                    loading = false,
//                    data = it,
//                    errors = null
//                )
//            }
//        }
//    }
}