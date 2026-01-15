package com.quote.vault.di

import com.quote.vault.repository.AuthRepository
import com.quote.vault.repository.AuthRepositoryImpl
import com.quote.vault.repository.CollectionRepository
import com.quote.vault.repository.CollectionRepositoryImpl
import com.quote.vault.repository.QuoteRepository
import com.quote.vault.repository.QuoteRepositoryImpl
import com.quote.vault.repository.UserProfileRepository
import com.quote.vault.repository.UserProfileRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindQuoteRepository(
        quoteRepositoryImpl: QuoteRepositoryImpl
    ): QuoteRepository

    @Binds
    @Singleton
    abstract fun bindCollectionRepository(
        collectionRepositoryImpl: CollectionRepositoryImpl
    ): CollectionRepository

    @Binds
    @Singleton
    abstract fun bindUserProfileRepository(
        userProfileRepositoryImpl: UserProfileRepositoryImpl
    ): UserProfileRepository
}
