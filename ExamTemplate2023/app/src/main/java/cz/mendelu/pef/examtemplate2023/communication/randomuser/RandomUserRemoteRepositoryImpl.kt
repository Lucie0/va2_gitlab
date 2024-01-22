package cz.mendelu.pef.examtemplate2023.communication.randomuser

import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.model.randomuser.RandomUser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RandomUserRemoteRepositoryImpl
    @Inject constructor(private val api: RandomUserAPI) : IRandomUserRemoteRepository {
    override suspend fun getUser(): CommunicationResult<RandomUser> {
        return processResponse(
            withContext(Dispatchers.IO) {
                api.getUser()
            }
        )
    }
}
