package cz.mendelu.pef.thoughtsreader.di

import cz.mendelu.pef.thoughtsreader.communication.IRemoteRepository
import cz.mendelu.pef.thoughtsreader.di.api.RemoteRepositoryModule
import cz.mendelu.pef.thoughtsreader.fake.FakeRemoteRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [RemoteRepositoryModule::class],
)
abstract class FakeRemoteRepositoryModule {
    @Binds
    abstract fun provideRemoteRepository(service: FakeRemoteRepositoryImpl): IRemoteRepository
}