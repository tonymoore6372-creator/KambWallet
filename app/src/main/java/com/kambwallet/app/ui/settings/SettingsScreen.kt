package com.kambwallet.app.ui.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kambwallet.app.data.entity.Account
import com.kambwallet.app.viewmodel.WalletViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: WalletViewModel, onBack: () -> Unit) {
    val accounts by viewModel.accounts.collectAsState()
    var newName by remember { mutableStateOf("") }
    var newPercent by remember { mutableStateOf("") }
    val totalPercent = accounts.sumOf { it.splitPercent }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            val warn = totalPercent.toInt() != 100
            Text(
                "Total split: ${totalPercent.toInt()}%" + if (warn) "  \u26A0 should total 100%" else "",
                style = MaterialTheme.typography.titleMedium,
                color = if (warn) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(16.dp))
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(accounts, key = { it.id }) { account ->
                    AccountSettingsRow(
                        account = account,
                        onUpdate = { updated -> viewModel.updateAccount(updated) },
                        onDelete = { viewModel.deleteAccount(account) }
                    )
                    Spacer(Modifier.height(8.dp))
                }
            }
            Divider()
            Spacer(Modifier.height(8.dp))
            Text("Add Account", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = newName,
                onValueChange = { newName = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = newPercent,
                onValueChange = { newPercent = it },
                label = { Text("Split %") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    val pct = newPercent.toDoubleOrNull() ?: 0.0
                    if (newName.isNotBlank() && pct > 0) {
                        viewModel.addAccount(newName, pct)
                        newName = ""
                        newPercent = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Account")
            }
        }
    }
}

@Composable
fun AccountSettingsRow(account: Account, onUpdate: (Account) -> Unit, onDelete: () -> Unit) {
    var name by remember(account.id) { mutableStateOf(account.name) }
    var percentText by remember(account.id) { mutableStateOf(account.splitPercent.toString()) }

    Row(verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                onUpdate(account.copy(name = it))
            },
            modifier = Modifier.weight(1f),
            label = { Text("Name") }
        )
        Spacer(Modifier.width(8.dp))
        OutlinedTextField(
            value = percentText,
            onValueChange = {
                percentText = it
                it.toDoubleOrNull()?.let { pct -> onUpdate(account.copy(splitPercent = pct)) }
            },
            modifier = Modifier.width(90.dp),
            label = { Text("%") }
        )
        IconButton(onClick = onDelete) {
            Icon(Icons.Default.Delete, contentDescription = "Delete")
        }
    }
}
