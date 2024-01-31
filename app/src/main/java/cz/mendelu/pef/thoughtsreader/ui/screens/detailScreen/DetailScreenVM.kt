package cz.mendelu.pef.thoughtsreader.ui.screens.detailScreen

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.model.db.Place
import cz.mendelu.pef.thoughtsreader.ui.screens.ListOfPlacesErrors
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailScreenVM @Inject constructor(
    private val repository: IThoughtsReaderRepository
): BaseViewModel() {
    var uiState: MutableState<UIState<Boolean, ListOfPlacesErrors>> = mutableStateOf(UIState())
    var places: List<Place> = listOf()
    var exists: Boolean = false

    fun insertPlace(item: Place) {
        places.plus(item)
        launch {
            repository.insertPlace(item = item)
        }
    }

    fun findPlaceInFavorites(item: Place) {
        launch {
            val pl = repository.findPlace(item)
            println("**pl: $pl")
            if (pl != null) {
                places = places.plus(pl)
                uiState.value = UIState(
                    loading = false,
                    data = true,
                    errors = null
                )
            } else {
                uiState.value = UIState(
                    loading = false,
                    data = false,
                    errors = null
                )
            }
        }
    }

    fun deletePlace(item: Place){
        places.minus(item)
        launch {
            repository.deletePlace(item = item)
        }
    }
}