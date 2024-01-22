package cz.mendelu.pef.examtemplate2023.communication.randomuser

import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.architecture.IBaseRemoteRepository
import cz.mendelu.pef.examtemplate2023.model.randomuser.RandomUser


interface IRandomUserRemoteRepository : IBaseRemoteRepository {
    suspend fun getUser(): CommunicationResult<RandomUser>
}