package cz.mendelu.pef.examtemplate2023.di

import cz.mendelu.pef.examtemplate2023.communication.API
import cz.mendelu.pef.examtemplate2023.communication.RemoteRepositoryImpl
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
