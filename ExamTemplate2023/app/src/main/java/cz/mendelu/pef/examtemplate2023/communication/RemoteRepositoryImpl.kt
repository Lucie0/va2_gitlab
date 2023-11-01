package cz.mendelu.pef.examtemplate2023.communication

import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.model.Category
import cz.mendelu.pef.examtemplate2023.model.Joke
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RemoteRepositoryImpl
    @Inject constructor(private val api: API) : IRemoteRepository {
    override suspend fun categories(): CommunicationResult<Array<Category>> {
        return processResponse(
            withContext(Dispatchers.IO){
                api.categories()
            }
        )
    }

    override suspend fun randomWithCategory(category: String): CommunicationResult<Joke> {
        return processResponse(
            withContext(Dispatchers.IO) {
                api.randomWithCategory(category)
            }
        )
    }

}