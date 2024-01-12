package cz.mendelu.pef.thoughtsreader.di.localdb

import cz.mendelu.pef.thoughtsreader.MainApplication
import cz.mendelu.pef.thoughtsreader.datastore.DataStoreRepositoryImpl
import cz.mendelu.pef.thoughtsreader.datastore.IDataStoreRepository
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
            IDataStoreRepository = DataStoreRepositoryImpl(MainApplication.appContext)

}

// todo @Provides
//    @Singleton
//    fun provideDataStoreRepository(@ApplicationContext context: Context):
//            IDataStoreRepository = DataStoreRepositoryImpl(context)
//
//}
