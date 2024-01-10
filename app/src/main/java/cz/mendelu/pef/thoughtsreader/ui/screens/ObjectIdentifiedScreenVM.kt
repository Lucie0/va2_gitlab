package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.datastore.IDataStoreRepository
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.ui.screens.places.PlacesErrors
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ObjectIdentifiedScreenVM @Inject constructor(
    private val dataStore: IDataStoreRepository
) : BaseViewModel() {

    var uiState: MutableState<UIState<String, PlacesErrors>> = mutableStateOf(UIState())

    init {
        getLabelsFromDS()
    }
    private fun getLabelsFromDS(){
        launch {
            dataStore.getLabels().collect(){
                uiState.value = UIState(
                    data = it,
                    loading = false,
                    errors = null
                )
            }
        }
    }
}