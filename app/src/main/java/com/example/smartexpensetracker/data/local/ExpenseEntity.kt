package com.example.smartexpensetracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartexpensetracker.domain.model.Expense

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val amount: Double,
    val category: String,
    val date: Long
) {
    fun toExpense(): Expense {
        return Expense(
            id = id,
            title = title,
            amount = amount,
            category = category,
            date = date
        )
    }
}
