package cz.mendelu.pef.thoughtsreader.ui.screens

import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.datastore.IDataStoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainScreenVM @Inject constructor(
    private val dataStore: IDataStoreRepository
) : BaseViewModel() {

    init {
        setEmptyLabels()
    }

    private fun setEmptyLabels(){
        launch {
            dataStore.emptyLabels()
        }
    }

}