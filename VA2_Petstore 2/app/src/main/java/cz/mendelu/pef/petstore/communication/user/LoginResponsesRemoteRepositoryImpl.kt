package cz.mendelu.pef.petstore.communication.user

import cz.mendelu.pef.petstore.architecture.CommunicationResult
import cz.mendelu.pef.petstore.model.LoginResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


// vytvoreni nove tridy -> DI Module
class LoginResponsesRemoteRepositoryImpl
@Inject constructor(private val loginResponsesAPI: LoginResponsesAPI) : ILoginResponsesRemoteRepository {
    override suspend fun login(username: String, password: String): CommunicationResult<LoginResponse> {
        return processResponse(
            withContext(Dispatchers.IO) { // zpracovani bude bezet na vlakne pro zbracovani veci na pozadi -- DB, ....
                loginResponsesAPI.login(
                    username = username,
                    password = password
                )
            }
        )
    }
}