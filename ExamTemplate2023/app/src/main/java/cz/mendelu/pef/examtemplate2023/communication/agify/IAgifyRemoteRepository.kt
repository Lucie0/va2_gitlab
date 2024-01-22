package cz.mendelu.pef.examtemplate2023.communication.agify

import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.architecture.IBaseRemoteRepository
import cz.mendelu.pef.examtemplate2023.model.Agify


interface IAgifyRemoteRepository : IBaseRemoteRepository {
    suspend fun getAge(name: String): CommunicationResult<Agify>
}