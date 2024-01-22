package cz.mendelu.pef.examtemplate2023.di

import cz.mendelu.pef.examtemplate2023.communication.agify.AgifyAPI
import cz.mendelu.pef.examtemplate2023.communication.nationalize.NationalizeAPI
import cz.mendelu.pef.examtemplate2023.communication.randomuser.RandomUserAPI
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {

    @Provides
    @Singleton
    fun provideAgifyAPI(@AgifyApiRetrofit retrofit: Retrofit): AgifyAPI {
        return retrofit.create(AgifyAPI::class.java)
    }

    @Provides
    @Singleton
    fun provideNationalizeAPI(@NationalizeApiRetrofit retrofit: Retrofit): NationalizeAPI {
        return retrofit.create(NationalizeAPI::class.java)
    }

    @Provides
    @Singleton
    fun provideRUAPI(@RandomUserApiRetrofit retrofit: Retrofit): RandomUserAPI {
        return retrofit.create(RandomUserAPI::class.java)
    }

}