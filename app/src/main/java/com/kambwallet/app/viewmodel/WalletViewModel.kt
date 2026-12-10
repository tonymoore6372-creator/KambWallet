package com.kambwallet.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kambwallet.app.data.AppDatabase
import com.kambwallet.app.data.entity.Account
import com.kambwallet.app.repository.WalletRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WalletViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = WalletRepository(AppDatabase.getInstance(application))

    val accounts = repository.accounts.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val transactions = repository.transactions.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    fun addDeposit(amount: Double, note: String = "") {
        viewModelScope.launch {
            repository.addDeposit(amount, note, accounts.value)
        }
    }

    fun addExpense(accountId: Long, amount: Double, category: String, note: String = "") {
        viewModelScope.launch {
            repository.addExpense(accountId, amount, category, note)
        }
    }

    fun transactionsForAccount(accountId: Long): Flow<List<com.kambwallet.app.data.entity.Transaction>> =
        repository.transactionsForAccount(accountId)

    fun updateAccount(account: Account) {
        viewModelScope.launch { repository.updateAccount(account) }
    }

    fun addAccount(name: String, splitPercent: Double) {
        viewModelScope.launch { repository.addAccount(name, splitPercent) }
    }

    fun deleteAccount(account: Account) {
        viewModelScope.launch { repository.deleteAccount(account) }
    }
}
