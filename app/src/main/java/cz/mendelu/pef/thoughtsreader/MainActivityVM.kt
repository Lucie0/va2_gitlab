package cz.mendelu.pef.thoughtsreader

import cz.mendelu.pef.thoughtsreader.architecture.BaseViewModel
import cz.mendelu.pef.thoughtsreader.datastore.DataStoreRepositoryImpl
import cz.mendelu.pef.thoughtsreader.datastore.IDataStoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainActivityVM @Inject constructor(
    private val dataStore: IDataStoreRepository
) : BaseViewModel() {

    init {
        launch {
            dataStore.emptyLabels()
        }
    }

    fun setLabels(string: String){
        launch {
            dataStore.setLabels(string)
        }
    }
}