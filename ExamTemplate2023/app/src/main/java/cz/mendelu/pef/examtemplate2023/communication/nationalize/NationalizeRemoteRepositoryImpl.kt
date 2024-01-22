package cz.mendelu.pef.examtemplate2023.communication.nationalize

import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.model.Nationalize
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class NationalizeRemoteRepositoryImpl
    @Inject constructor(private val api: NationalizeAPI) : INationalizeRemoteRepository {
    override suspend fun getNationality(name: String): CommunicationResult<Nationalize> {
        return processResponse(
            withContext(Dispatchers.IO) {
                api.getNationality()
            }
        )
    }
}
