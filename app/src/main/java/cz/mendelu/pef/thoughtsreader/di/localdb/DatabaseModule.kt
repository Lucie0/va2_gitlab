package cz.mendelu.pef.thoughtsreader.di.localdb

import cz.mendelu.pef.thoughtsreader.MainApplication
import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(): ThoughtsReaderDatabase {
        return ThoughtsReaderDatabase.getDatabase(MainApplication.appContext)
    }
}
