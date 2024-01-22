package cz.mendelu.pef.examtemplate2023.communication.agify

import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.model.Agify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AgifyRemoteRepositoryImpl
    @Inject constructor(private val api: AgifyAPI) : IAgifyRemoteRepository {
    override suspend fun getAge(name: String): CommunicationResult<Agify> {
        return processResponse(
            withContext(Dispatchers.IO) {
                api.getAge()
            }
        )

    //    override suspend fun getAge(name: String): CommunicationResult<Agify> {
//        return processResponse(
//            withContext(Dispatchers.IO) {
//                api.getAge(name)
//            }
//        )
//    }
    }
}
