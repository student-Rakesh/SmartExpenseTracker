package com.example.smartexpensetracker.di

import android.content.Context
import com.example.smartexpensetracker.data.local.ExpenseDao
import com.example.smartexpensetracker.data.local.ExpenseDatabase
import com.example.smartexpensetracker.data.remote.CurrencyApi
import com.example.smartexpensetracker.data.repository.ExpenseRepositoryImpl
import com.example.smartexpensetracker.domain.repository.ExpenseRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideExpenseDatabase(@ApplicationContext context: Context): ExpenseDatabase {
        return ExpenseDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun provideExpenseDao(database: ExpenseDatabase): ExpenseDao {
        return database.expenseDao()
    }

    @Provides
    @Singleton
    fun provideCurrencyApi(): CurrencyApi {
        return CurrencyApi.create()
    }

    @Provides
    @Singleton
    fun provideExpenseRepository(
        dao: ExpenseDao,
        api: CurrencyApi
    ): ExpenseRepository {
        return ExpenseRepositoryImpl(dao, api)
    }
}
