package cz.mendelu.pef.petstore.ui.screens.petdetail

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.architecture.BaseViewModel
import cz.mendelu.pef.petstore.architecture.CommunicationResult
import cz.mendelu.pef.petstore.communication.pets.PetsRemoteRepositoryImpl
import cz.mendelu.pef.petstore.communication.user.LoginResponsesRemoteRepositoryImpl
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.UIState
import cz.mendelu.pef.petstore.ui.screens.listofpets.ListOfPetsErrors
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class PetDetailVM @Inject constructor(
    private val petsRemoteRepositoryImpl: PetsRemoteRepositoryImpl,
//    private val savedStateHandle: SavedStateHandle
) : BaseViewModel(), PetDetailActions {

    fun deletePet(petId: Long) {
        launch {
            val result =
                withContext(Dispatchers.IO) { // zpracovani bude bezet na vlakne pro zbracovani veci na pozadi -- DB, ....
                    petsRemoteRepositoryImpl.deletePet(petId) // parametr, ktery je v ramci api
                }
            // todoo when reault osetrit chyby pri mazani
        }
    }

//    val petDetailUIState: MutableState<UIState<Pet, PetDetailErrors>> = mutableStateOf(UIState())
//    var id: Long = -1
//    init {
////        loadPet()
//        petDetailUIState.value.loading = false
//        savedStateHandle.set("refresh",true)
//    }
//
//
//    fun loadPet(id: Long) {
//        launch {
//            val result = withContext(Dispatchers.IO) { // zpracovani bude bezet na vlakne pro zbracovani veci na pozadi -- DB, ....
//                petsRemoteRepositoryImpl.getPetById(id) // parametr, ktery je v ramci api
//            }
//            when (result) {
//            is CommunicationResult.CommunicationError -> {
//                petDetailUIState.value = UIState(
//                    loading = false,
//                    data = null,
//                    errors = PetDetailErrors(R.string.no_internet_connection) // "communication error" resource code
//                )
//
//            }
//            is CommunicationResult.Error -> {
//                petDetailUIState.value = UIState(
//                    loading = false,
//                    data = null,
//                    errors = PetDetailErrors(R.string.failed_to_load_pet) // "exception" resource code
//                )
//            }
//            is CommunicationResult.Exception -> {
//                petDetailUIState.value = UIState(
//                    loading = false,
//                    data = null,
//                    errors = PetDetailErrors(R.string.unknown_error) // "exception" resource code
//                )
//            }
//            is CommunicationResult.Success -> {
//                petDetailUIState.value = UIState(
//                    loading = false,
//                    data = result.data,
//                    errors = null
//                )
//            }
//        }
//
//        }
//    }
//
}