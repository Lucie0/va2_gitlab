package cz.mendelu.pef.petstore.communication.pets

import cz.mendelu.pef.petstore.architecture.CommunicationResult
import cz.mendelu.pef.petstore.architecture.Error
import cz.mendelu.pef.petstore.model.Pet
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

// vytvoreni nove tridy -> DI Module
class PetsRemoteRepositoryImpl
@Inject constructor(private val petsAPI: PetsAPI) : IPetsRemoteRepository {
    // potreba injectnout API, nezajima nas uz Retrofit
    /*
    override suspend fun findByStatus(status: String): CommunicationResult<List<Pet>> {
        try {
            val response = withContext(Dispatchers.IO) { // zpracovani bude bezet na vlakne pro zbracovani veci na pozadi -- DB, ....
                petsAPI.findByStatus(status)
            }
            if (response.isSuccessful) {
                // dosla ze serveru 200, ale muze dojit prazdna odpoved
                if (response.body() != null) {
                    // not null body
//                    if (response.body().size != 0) {
                        // vse je ok
                        // neni prazdny seznam
                        return CommunicationResult.Success(response.body()!!)
//                    } else {
//                        return CommunicationResult.Error(Error(response.code(), response.errorBody().toString()))
//                    }
                } else {
                    // null body
                    //chyba -- chybi data v odpovedi
                    return CommunicationResult.Error(
                        Error(response.code(), response.errorBody().toString())
                    )
                }
            } else {
                // neuspesna odpoved
                return CommunicationResult.Error(
                    Error(response.code(), response.errorBody().toString()))
            }

        } catch (ex: Exception) {
            return CommunicationResult.Exception(ex)
        }
    }
    */

    override suspend fun findByStatus(status: String): CommunicationResult<List<Pet>> {
        return processResponse(
            withContext(Dispatchers.IO) { // zpracovani bude bezet na vlakne pro zbracovani veci na pozadi -- DB, ....
                petsAPI.findByStatus(status)
            }
        )
    }

    override suspend fun getPetById(id: Long): CommunicationResult<Pet> {
        return processResponse(
            withContext(Dispatchers.IO) {
                petsAPI.getPetById(id)
            }
        )
    }

    override suspend fun addPet(pet: Pet): CommunicationResult<Void> {
        // todo process response 2 odstranit!!!
        return processResponse2(
            withContext(Dispatchers.IO) {
                petsAPI.addPet(pet)
            }
        )
    }

    override suspend fun deletePet(id: Long): CommunicationResult<Void> {
        return processResponse2(
            withContext(Dispatchers.IO) {
                petsAPI.deletePet(id)
            }
        )
    }
}