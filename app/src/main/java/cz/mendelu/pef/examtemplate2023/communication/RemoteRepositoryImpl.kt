package cz.mendelu.pef.examtemplate2023.communication

import javax.inject.Inject

class RemoteRepositoryImpl
    @Inject constructor(private val api: API) : IRemoteRepository {

}