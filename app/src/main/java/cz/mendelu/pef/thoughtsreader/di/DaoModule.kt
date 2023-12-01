package cz.mendelu.pef.thoughtsreader.di

import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderDao
import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderDatabase
import org.koin.dsl.module

val daoModule = module {

    //metoda, ktera bude vracet instanci
    fun provideDao(database: ThoughtsReaderDatabase) :  ThoughtsReaderDao{// resim pouze, co vracim a co k tomu potrebuju
        return database.trDao()
    }

    single { provideDao(get()) }
}
