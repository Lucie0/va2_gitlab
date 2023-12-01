package cz.mendelu.pef.thoughtsreader.di

import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderDao
import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderRepositoryImpl
import org.koin.dsl.module

val repositoryModule = module {

    //metoda, ktera bude vracet instanci
    fun provideRepository(dao: ThoughtsReaderDao): IThoughtsReaderRepository {
        return ThoughtsReaderRepositoryImpl(dao)
    }

    // metoda
    single { provideRepository(get()) } // ziskani dao

}
