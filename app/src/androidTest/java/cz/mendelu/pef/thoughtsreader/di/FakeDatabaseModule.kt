package cz.mendelu.pef.thoughtsreader.di

import cz.mendelu.pef.thoughtsreader.database.ThoughtsReaderDatabase
import cz.mendelu.pef.thoughtsreader.di.localdb.DatabaseModule
import dagger.Binds
import dagger.Module
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn

//@Module
//@TestInstallIn(
//    components = [SingletonComponent::class],
//    replaces = [DatabaseModule::class],
//)
//abstract class FakeDatabaseModule {
//    @Binds
//    abstract fun provideDatabase(service: ThoughtsReaderDatabase): ThoughtsReaderDatabase
//}