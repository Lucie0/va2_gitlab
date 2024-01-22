package cz.mendelu.pef.examtemplate2023.communication.nationalize

import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.architecture.IBaseRemoteRepository
import cz.mendelu.pef.examtemplate2023.model.Agify
import cz.mendelu.pef.examtemplate2023.model.Nationalize


interface INationalizeRemoteRepository : IBaseRemoteRepository {
    suspend fun getNationality(name: String): CommunicationResult<Nationalize>
}