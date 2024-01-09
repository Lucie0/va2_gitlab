package cz.mendelu.pef.thoughtsreader.di.api

import cz.mendelu.pef.thoughtsreader.communication.API
import cz.mendelu.pef.thoughtsreader.communication.RemoteRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RemoteRepositoryModule {

    @Provides
    @Singleton
    fun provideRemoteRepository(api: API): RemoteRepositoryImpl {
        return RemoteRepositoryImpl(api)
    }
}
