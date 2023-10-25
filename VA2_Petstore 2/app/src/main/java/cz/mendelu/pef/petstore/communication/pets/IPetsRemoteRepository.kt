package cz.mendelu.pef.petstore.communication.pets

import cz.mendelu.pef.petstore.architecture.CommunicationResult
import cz.mendelu.pef.petstore.architecture.IBaseRemoteRepository
import cz.mendelu.pef.petstore.model.Pet
import retrofit2.http.Query

interface IPetsRemoteRepository : IBaseRemoteRepository {

    // fce jmeno nejlepe stejne jako PetsAPI
    suspend fun findByStatus(status: String): CommunicationResult<List<Pet>>
    suspend fun getPetById(id: Long) : CommunicationResult<Pet>

    suspend fun addPet(pet: Pet): CommunicationResult<Void>

    suspend fun deletePet(id: Long): CommunicationResult<Void>

}