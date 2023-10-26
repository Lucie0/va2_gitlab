package cz.mendelu.pef.petstore.ui.screens.addpet

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.architecture.BaseViewModel
import cz.mendelu.pef.petstore.architecture.CommunicationResult
import cz.mendelu.pef.petstore.communication.pets.PetsRemoteRepositoryImpl
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.UIState
import cz.mendelu.pef.petstore.ui.screens.listofpets.ListOfPetsErrors
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class AddPetVM @Inject constructor(
    private val petsRemoteRepositoryImpl: PetsRemoteRepositoryImpl
) : BaseViewModel() {

    val addPetUIState: MutableState<UIState<Nothing, ListOfPetsErrors>> = mutableStateOf(UIState())

    var clickedOnButton: Boolean = false

    fun addPet(pet: Pet){
        clickedOnButton = true

        launch {
            val result = withContext(Dispatchers.IO){
                petsRemoteRepositoryImpl.addPet(pet)
            }
            when (result) {
                is CommunicationResult.CommunicationError -> {
                    addPetUIState.value = UIState(
                        loading = false,
                        data = null,
                        errors = ListOfPetsErrors(R.string.no_internet_connection) // "communication error" resource code
                    )
                }
                is CommunicationResult.Error -> {
                    addPetUIState.value = UIState(
                        loading = false,
                        data = null,
                        errors = ListOfPetsErrors(R.string.failed_to_load_the_list) // "exception" resource code
                    )
                }
                is CommunicationResult.Exception -> {
                    addPetUIState.value = UIState(
                        loading = false,
                        data = null,
                        errors = ListOfPetsErrors(R.string.unknown_error) // "exception" resource code
                    )
                }
                is CommunicationResult.Success -> {
                    addPetUIState.value = UIState(
                        loading = false,
                        data = null,
                        errors = null
                    )
                }
            }
        }

    }

}