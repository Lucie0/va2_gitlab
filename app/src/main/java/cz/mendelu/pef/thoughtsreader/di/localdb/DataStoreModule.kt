package cz.mendelu.pef.thoughtsreader.di.localdb

import android.content.Context
import cz.mendelu.pef.thoughtsreader.datastore.DataStoreRepositoryImpl
import cz.mendelu.pef.thoughtsreader.datastore.IDataStoreRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DataStoreRepositoryModule {

    @Provides
    @Singleton
    fun provideDataStoreRepository(@ApplicationContext context: Context):
            IDataStoreRepository = DataStoreRepositoryImpl(context)

}

// todo @Provides
//    @Singleton
//    fun provideDataStoreRepository(@ApplicationContext context: Context):
//            IDataStoreRepository = DataStoreRepositoryImpl(context)
//
//}
