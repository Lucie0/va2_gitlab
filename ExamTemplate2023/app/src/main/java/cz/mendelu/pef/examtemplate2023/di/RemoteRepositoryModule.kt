package cz.mendelu.pef.examtemplate2023.di

import cz.mendelu.pef.examtemplate2023.communication.agify.AgifyAPI
import cz.mendelu.pef.examtemplate2023.communication.agify.AgifyRemoteRepositoryImpl
import cz.mendelu.pef.examtemplate2023.communication.nationalize.NationalizeAPI
import cz.mendelu.pef.examtemplate2023.communication.nationalize.NationalizeRemoteRepositoryImpl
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
    fun provideAgifyRemoteRepository(api: AgifyAPI): AgifyRemoteRepositoryImpl {
        return AgifyRemoteRepositoryImpl(api)
    }

    @Provides
    @Singleton
    fun provideNationalizeRemoteRepository(api: NationalizeAPI): NationalizeRemoteRepositoryImpl {
        return NationalizeRemoteRepositoryImpl(api)
    }
//
//    @Provides
//    @Singleton
//    fun provideAgifyRemoteRepository(api: AgifyAPI): RemoteRepositoryImpl {
//        return RemoteRepositoryImpl(api)
//    }
}
