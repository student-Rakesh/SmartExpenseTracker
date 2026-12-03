package com.example.smartexpensetracker.data.repository

import com.example.smartexpensetracker.data.local.ExpenseDao
import com.example.smartexpensetracker.data.local.ExpenseEntity
import com.example.smartexpensetracker.data.remote.CurrencyApi
import com.example.smartexpensetracker.domain.model.Expense
import com.example.smartexpensetracker.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ExpenseRepositoryImpl(
    private val dao: ExpenseDao,
    private val api: CurrencyApi
) : ExpenseRepository {

    override fun getAllExpenses(): Flow<List<Expense>> {
        return dao.getAllExpenses().map { entities ->
            entities.map { it.toExpense() }
        }
    }

    override suspend fun insertExpense(expense: Expense) {
        val entity = ExpenseEntity(
            id = expense.id,
            title = expense.title,
            amount = expense.amount,
            category = expense.category,
            date = expense.date
        )
        dao.insertExpense(entity)
    }

    override suspend fun deleteExpense(id: Int) {
        dao.deleteExpenseById(id)
    }

    override suspend fun getInrToUsdRate(): Double {
        return api.getInrToUsdRate().rate
    }
}
