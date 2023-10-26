package cz.mendelu.pef.petstore.di

import cz.mendelu.pef.petstore.PetsApplication
import cz.mendelu.pef.petstore.datastore.DataStoreRepositoryImpl
import cz.mendelu.pef.petstore.datastore.IDataStoreRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DataStoreRepositoryModule {

    @Provides
    @Singleton
    fun provideDataStoreRepository():
    IDataStoreRepository = DataStoreRepositoryImpl(PetsApplication.appContext)

}