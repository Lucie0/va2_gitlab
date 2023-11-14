package cz.mendelu.pef.thoughtsreader.communication

import javax.inject.Inject

class RemoteRepositoryImpl
    @Inject constructor(private val api: API) : IRemoteRepository {

}