package com.kambwallet.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.kambwallet.app.data.PinManager
import com.kambwallet.app.navigation.KambWalletNavGraph
import com.kambwallet.app.ui.lock.LockScreen
import com.kambwallet.app.viewmodel.WalletViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: WalletViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pinManager = PinManager(applicationContext)

        setContent {
            var unlocked by remember { mutableStateOf(!pinManager.hasPin()) }

            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    if (unlocked) {
                        KambWalletNavGraph(viewModel = viewModel)
                    } else {
                        LockScreen(pinManager = pinManager, onUnlocked = { unlocked = true })
                    }
                }
            }
        }
    }
}
