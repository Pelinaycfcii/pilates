package com.pelinayceren.pilates.core.di

import com.pelinayceren.pilates.data.discover.FakeDiscoverRepository
import com.pelinayceren.pilates.domain.discover.DiscoverRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DiscoverModule {

    @Binds
    @Singleton
    abstract fun bindDiscoverRepository(
        impl: FakeDiscoverRepository
    ): DiscoverRepository
}