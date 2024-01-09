package cz.mendelu.pef.thoughtsreader.ui.screens.inputObject

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.model.Label
import cz.mendelu.pef.thoughtsreader.model.UIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InputObjectVM @Inject constructor(private val repository: IThoughtsReaderRepository
) : BaseViewModel(){

//    val petsUIState: MutableState<UIState<List<Pet>, ListOfPetsErrors>> = mutableStateOf(UIState())
    var uiState: MutableState<UIState<List<Label>, InputObjectErrors>> = mutableStateOf(UIState())
    var labels: List<Label> = listOf()

    init {
        loadLabels()
    }

    private fun loadLabels(){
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

}