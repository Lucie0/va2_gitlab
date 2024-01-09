package cz.mendelu.pef.thoughtsreader.di.localdb

import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderDao
import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DaoModule {

    @Provides
    @Singleton
    fun provideDao(database: ThoughtsReaderDatabase): ThoughtsReaderDao {
        return database.trDao()
    }
}

//val daoModule = module {
//
//    //metoda, ktera bude vracet instanci
//    fun provideDao(database: ThoughtsReaderDatabase) :  ThoughtsReaderDao{// resim pouze, co vracim a co k tomu potrebuju
//        return database.trDao()
//    }
//
//    single { provideDao(get()) }
//}
