package cz.mendelu.pef.petstore.di

import cz.mendelu.pef.petstore.communication.pets.PetsAPI
import cz.mendelu.pef.petstore.communication.pets.PetsRemoteRepositoryImpl
import cz.mendelu.pef.petstore.communication.user.LoginResponsesAPI
import cz.mendelu.pef.petstore.communication.user.LoginResponsesRemoteRepositoryImpl

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun providePetsRepository(petsAPI: PetsAPI): PetsRemoteRepositoryImpl = PetsRemoteRepositoryImpl(petsAPI)

    @Provides
    @Singleton
    fun provideLoginResponsesRepository(loginResponsesAPI: LoginResponsesAPI): LoginResponsesRemoteRepositoryImpl = LoginResponsesRemoteRepositoryImpl(loginResponsesAPI)

}
