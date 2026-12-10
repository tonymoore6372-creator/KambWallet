# KambWallet

Android app for managing money across four fixed sub-accounts that make up one
overall bank account: **Give, Saving, Business, Personal**.

## How it works

- Every deposit is split automatically across the four accounts by their
  split percentage (Give 10%, Saving 10%, Business 50%, Personal 30% by
  default).
- There are **no transfers** between accounts. The only way an account's
  balance goes down is through an expense recorded directly against it.
- Each deposit creates one `Deposit` record plus one `Transaction` per
  account, so you can always see which deposit a split came from.
- Split percentages and the accounts themselves are editable in **Settings**
  (rename, change %, add new accounts, delete accounts). Settings also warns
  you if the percentages don't add up to 100%.

## Tech stack

- Kotlin, Jetpack Compose, Material 3
- Room (local SQLite) — fully offline, no network permissions
- MVVM: `WalletViewModel` → `WalletRepository` → Room DAOs
- Jetpack Navigation Compose

## Project structure

```
app/src/main/java/com/kambwallet/app/
 ├─ data/            entities, DAOs, AppDatabase, seed callback
 ├─ repository/      WalletRepository (deposit-split + expense logic)
 ├─ viewmodel/       WalletViewModel
 ├─ navigation/       NavGraph
 └─ ui/
     ├─ dashboard/     total balance + account cards
     ├─ deposit/       new deposit + live split preview
     ├─ accountdetail/ one account's balance + history
     ├─ expense/       add expense form
     ├─ history/        all transactions across accounts
     └─ settings/      edit accounts/splits, add/remove accounts
```

## Building

Standard Gradle Android project — open in Android Studio, or build from
Termux with your usual flow (`./gradlew assembleDebug`). No API keys or
network permissions required; everything is stored locally in Room.
# KambWallet
