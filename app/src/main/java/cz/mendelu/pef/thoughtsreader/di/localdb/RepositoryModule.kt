package cz.mendelu.pef.thoughtsreader.di.localdb

import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderDao
import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderRepositoryImpl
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
    fun provideRepository(dao: ThoughtsReaderDao): IThoughtsReaderRepository {
        return ThoughtsReaderRepositoryImpl(dao)
    }
}
