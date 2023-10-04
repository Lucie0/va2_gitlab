package cz.mendelu.pef.petstore.di

import cz.mendelu.pef.petstore.communication.pets.PetsAPI
import cz.mendelu.pef.petstore.communication.user.LoginResponsesAPI
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

// navazuje na api v communication
@Module
@InstallIn(SingletonComponent::class) // aby to hilt injectnul do hlavni aplikace a v ni si to inicializoval
object APIModule {

    @Provides
    @Singleton
    fun providePetsAPI(retrofit: Retrofit): PetsAPI = retrofit.create(PetsAPI::class.java)

    @Provides
    @Singleton
    fun provideLoginResponsesAPI(retrofit: Retrofit): LoginResponsesAPI = retrofit.create(LoginResponsesAPI::class.java)

}