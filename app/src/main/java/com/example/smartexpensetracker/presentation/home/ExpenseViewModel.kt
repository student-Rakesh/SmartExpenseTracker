package com.example.smartexpensetracker.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartexpensetracker.domain.model.Expense
import com.example.smartexpensetracker.domain.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

//class ExpenseViewModel(
//    private val repository: ExpenseRepository
//) : ViewModel() {
//
//    val expenses: StateFlow<List<Expense>> = repository.getAllExpenses()
//        .stateIn(
//            scope = viewModelScope,
//            started = SharingStarted.WhileSubscribed(5000),
//            initialValue = emptyList()
//        )
@HiltViewModel
class ExpenseViewModel @Inject constructor(
    private val repository: ExpenseRepository
) : ViewModel() {

    val expenses: StateFlow<List<Expense>> = repository.getAllExpenses()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val totalAmount: StateFlow<Double> = expenses
        .map { list -> list.sumOf { it.amount } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0.0
        )

    private val _usdRate = MutableStateFlow<Double?>(null)
    val usdRate: StateFlow<Double?> = _usdRate.asStateFlow()

    private val _apiStatus = MutableStateFlow("Fetching live rate...")
    val apiStatus: StateFlow<String> = _apiStatus.asStateFlow()

    init {
        fetchLiveUsdRate()
    }

    private fun fetchLiveUsdRate() {
        viewModelScope.launch {
            try {
                _usdRate.value = repository.getInrToUsdRate()
                _apiStatus.value = "Live Rate"
            } catch (e: Exception) {
                _usdRate.value = null
                _apiStatus.value = "Error: ${e.localizedMessage ?: "No Internet"}"
            }
        }
    }

    fun addExpense(title: String, amount: Double, category: String) {
        if (title.isBlank() || amount <= 0.0) return

        viewModelScope.launch {
            val expense = Expense(
                title = title,
                amount = amount,
                category = category,
                date = System.currentTimeMillis()
            )
            repository.insertExpense(expense)
        }
    }

    fun deleteExpense(id: Int) {
        viewModelScope.launch {
            repository.deleteExpense(id)
        }
    }
}

