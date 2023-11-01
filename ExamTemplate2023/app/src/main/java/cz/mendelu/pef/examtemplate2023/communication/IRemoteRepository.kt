package cz.mendelu.pef.examtemplate2023.communication

import cz.mendelu.pef.examtemplate2023.architecture.CommunicationResult
import cz.mendelu.pef.examtemplate2023.architecture.IBaseRemoteRepository
import cz.mendelu.pef.examtemplate2023.model.Category
import cz.mendelu.pef.examtemplate2023.model.Joke
import retrofit2.Response
import retrofit2.http.Query


interface IRemoteRepository : IBaseRemoteRepository {
    suspend fun categories() : CommunicationResult<Array<Category>>

    suspend fun randomWithCategory(category: String) : CommunicationResult<Joke>

}