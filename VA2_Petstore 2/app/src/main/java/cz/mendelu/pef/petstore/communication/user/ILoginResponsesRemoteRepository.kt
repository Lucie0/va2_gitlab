package cz.mendelu.pef.petstore.communication.user

import cz.mendelu.pef.petstore.architecture.CommunicationResult
import cz.mendelu.pef.petstore.architecture.IBaseRemoteRepository
import cz.mendelu.pef.petstore.model.LoginResponse

interface ILoginResponsesRemoteRepository : IBaseRemoteRepository {

    suspend fun login(username: String, password: String): CommunicationResult<LoginResponse>
}