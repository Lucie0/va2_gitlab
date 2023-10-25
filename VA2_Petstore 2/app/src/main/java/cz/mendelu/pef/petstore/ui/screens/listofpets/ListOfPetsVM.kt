package cz.mendelu.pef.petstore.ui.screens.listofpets

import android.webkit.URLUtil
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.architecture.BaseViewModel
import cz.mendelu.pef.petstore.architecture.CommunicationResult
import cz.mendelu.pef.petstore.communication.pets.PetsRemoteRepositoryImpl
import cz.mendelu.pef.petstore.datastore.DataStoreRepositoryImpl
import cz.mendelu.pef.petstore.datastore.IDataStoreRepository
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.UIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL
import javax.inject.Inject


@HiltViewModel // oznaceni, ze se jedna o DI
class ListOfPetsVM @Inject constructor(
    private val petsRemoteRepositoryImpl: PetsRemoteRepositoryImpl,
//    private val dsRepository: DataStoreRepositoryImpl,
    private val savedStateHandle: SavedStateHandle,

) : BaseViewModel(), ListOfPetsActions {
    // programator rozhoduje, kdy bude inicialovana komunikace a kdy bude volana -- NEnechat ji na pozadi bezet samo o sobe

    // ve chvili, kdy se inicializuje VM, tak se provede metoda
    init {
        loadPets()
//        savedStateHandle.set("refresh", false)
    }

    val petsUIState: MutableState<UIState<List<Pet>, ListOfPetsErrors>> = mutableStateOf(UIState())

    private var clickedOnDetailOfPet: Boolean = false
    var petsStatus = "sold"

    private fun loadPets() {
        launch {
            val result = withContext(Dispatchers.IO) { // zpracovani bude bezet na vlakne pro zbracovani veci na pozadi -- DB, ....
                petsRemoteRepositoryImpl.findByStatus(petsStatus) // parametr, ktery je v ramci api
            }
            when (result) {
                is CommunicationResult.CommunicationError -> {
                    petsUIState.value = UIState(
                        loading = false,
                        data = null,
                        errors = ListOfPetsErrors(R.string.no_internet_connection) // "communication error" resource code
                    )

                }
                is CommunicationResult.Error -> {
                    petsUIState.value = UIState(
                        loading = false,
                        data = null,
                        errors = ListOfPetsErrors(R.string.failed_to_load_the_list) // "exception" resource code
                    )
                }
                is CommunicationResult.Exception -> {
                    petsUIState.value = UIState(
                        loading = false,
                        data = null,
                        errors = ListOfPetsErrors(R.string.unknown_error) // "exception" resource code
                    )
                }
                is CommunicationResult.Success -> {
                    if (result.data.isNotEmpty()) {
                        // neprazdny list
                        petsUIState.value = UIState(
                            loading = false,
                            data = result.data,
                            errors = null
                        )
                    } else {
                        // prazdny list
                        petsUIState.value = UIState(
                            loading = false,
                            data = null,
                            errors = ListOfPetsErrors(R.string.empty_list)
                        )
                    }
                }
            }
        }
    }

//    fun setLoginSuccesfull(){
//        launch {
//            dsRepository.setLoginSuccessful()
//        }
//
//    }

    override fun validPhotoUrl(photoUrls: List<String>): List<String> {

        val photoUrlsCopy: ArrayList<String> = arrayListOf()
        photoUrlsCopy.addAll(photoUrls)
        photoUrlsCopy.filter {
            URLUtil.isValidUrl(it)
        }

        if(photoUrlsCopy.isEmpty()) photoUrlsCopy.add("https://colormadehappy.com/wp-content/uploads/2022/02/How-to-draw-a-cute-dog-6.jpg")

        return photoUrlsCopy
//        return photoUrls.first { it.contains("https://") }

        /*
        val photoUrlsCopy: MutableList<String> = arrayListOf()
        photoUrlsCopy.addAll(photoUrls)
        photoUrlsCopy.add("https://colormadehappy.com/wp-content/uploads/2022/02/How-to-draw-a-cute-dog-6.jpg")

        print("---* URL VALID" + URLUtil.isValidUrl("https://colormadehappy.com/wp-content/uploads/2022/02/How-to-draw-a-cute-dog-6.jpg"))
        print("---*" + photoUrlsCopy.first { URLUtil.isValidUrl(it) })
//        return photoUrlsCopy.first { URLUtil.isValidUrl(it) }

        return photoUrlsCopy.first { URLUtil.isValidUrl(it) }
        */
        /*
        val photoUrlsCopy: MutableList<String> = arrayListOf()
        photoUrlsCopy.addAll(photoUrls)
        val photoUrlsResult: MutableList<String> = arrayListOf()

        photoUrlsCopy.forEach {
            if (URLUtil.isValidUrl(it)){
                if (URL(it).openConnection().getHeaderField("Content-Type").startsWith("image/"))
                    photoUrlsResult.add(it)
            }
        }

        if (photoUrlsResult.isEmpty())
            photoUrlsResult.add("https://colormadehappy.com/wp-content/uploads/2022/02/How-to-draw-a-cute-dog-6.jpg")
        */
//        photoUrlsCopy.filter {
////            val connection = URL(it).openConnection()
////            val contentType = connection.getHeaderField("Content-Type")
////            val image: Boolean = contentType.startsWith("image/")
////
//            URLUtil.isValidUrl(it) && image = URL(it).openConnection().getHeaderField("Content-Type").startsWith("image/")
//        }

//        val connection = URL("http://foo.bar/w23afv").openConnection()
//        val contentType = connection.getHeaderField("Content-Type")
//        val image: Boolean = contentType.startsWith("image/")

//        return photoUrlsResult

    }

    override fun clickOnDetailOfPet() {
        clickedOnDetailOfPet = true
    }

    override fun checkRefresh(){
        if (clickedOnDetailOfPet) {
            loadPets()
            clickedOnDetailOfPet = false
        }
//        val shouldRefresh: Boolean? = savedStateHandle.get("refresh")
//        if (shouldRefresh != null && shouldRefresh) {
//            loadPets()
//            savedStateHandle.set("refresh", false)
//        }
    }
}