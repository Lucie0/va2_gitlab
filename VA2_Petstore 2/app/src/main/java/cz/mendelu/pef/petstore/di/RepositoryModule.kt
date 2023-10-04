package cz.mendelu.pef.petstore.di

import cz.mendelu.pef.petstore.communication.pets.PetsAPI
import cz.mendelu.pef.petstore.communication.pets.PetsRemoteRepositoryImpl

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
    fun provideRepository(petsAPI: PetsAPI): PetsRemoteRepositoryImpl = PetsRemoteRepositoryImpl(petsAPI)

}
