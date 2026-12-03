package com.example.smartexpensetracker.domain.repository

import com.example.smartexpensetracker.domain.model.Expense
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {
    fun getAllExpenses(): Flow<List<Expense>>
    suspend fun insertExpense(expense: Expense)
    suspend fun deleteExpense(id: Int)
    suspend fun getInrToUsdRate(): Double
}
