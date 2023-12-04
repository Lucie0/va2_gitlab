package cz.mendelu.pef.hw2.di

import cz.mendelu.pef.hw2.communication.API
import cz.mendelu.pef.hw2.communication.RemoteRepositoryImpl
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
