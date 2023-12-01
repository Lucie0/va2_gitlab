package cz.mendelu.pef.thoughtsreader.di

import cz.mendelu.pef.thoughtsreader.MainApplication
import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderDatabase
import org.koin.dsl.module

val databaseModule = module {
    //metoda, ktera bude vracet instanci
    fun provideDatabase(): ThoughtsReaderDatabase {
        return ThoughtsReaderDatabase.getDatabase(MainApplication.appContext)
    }

    single { provideDatabase() }
}
