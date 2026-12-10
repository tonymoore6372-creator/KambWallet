package com.kambwallet.app.repository

import com.kambwallet.app.data.AppDatabase
import com.kambwallet.app.data.entity.Account
import com.kambwallet.app.data.entity.Deposit
import com.kambwallet.app.data.entity.Transaction
import com.kambwallet.app.data.entity.TransactionType
import kotlinx.coroutines.flow.Flow

class WalletRepository(private val db: AppDatabase) {

    val accounts: Flow<List<Account>> = db.accountDao().getAll()
    val transactions: Flow<List<Transaction>> = db.transactionDao().getAll()

    /**
     * Splits [totalAmount] across every account by its splitPercent.
     * Creates one Deposit record plus one Transaction per account, and
     * bumps each account's balance by its share. No money moves between
     * accounts afterward - each account only loses balance via expenses.
     */
    suspend fun addDeposit(totalAmount: Double, note: String, accounts: List<Account>) {
        val depositId = db.depositDao().insert(
            Deposit(totalAmount = totalAmount, date = System.currentTimeMillis(), note = note)
        )
        val now = System.currentTimeMillis()
        val splitTxns = accounts.map { account ->
            val share = totalAmount * (account.splitPercent / 100.0)
            db.accountDao().adjustBalance(account.id, share)
            Transaction(
                accountId = account.id,
                depositId = depositId,
                amount = share,
                type = TransactionType.DEPOSIT_SPLIT,
                note = note,
                date = now
            )
        }
        db.transactionDao().insertAll(splitTxns)
    }

    suspend fun addExpense(accountId: Long, amount: Double, category: String, note: String) {
        db.accountDao().adjustBalance(accountId, -amount)
        db.transactionDao().insert(
            Transaction(
                accountId = accountId,
                amount = amount,
                type = TransactionType.EXPENSE,
                category = category,
                note = note,
                date = System.currentTimeMillis()
            )
        )
    }

    fun transactionsForAccount(accountId: Long): Flow<List<Transaction>> =
        db.transactionDao().getForAccount(accountId)

    suspend fun updateAccount(account: Account) = db.accountDao().update(account)

    suspend fun addAccount(name: String, splitPercent: Double) =
        db.accountDao().insert(Account(name = name, splitPercent = splitPercent))

    suspend fun deleteAccount(account: Account) = db.accountDao().delete(account)
}
