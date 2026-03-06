package com.runsync.tomtomsports

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.runsync.tomtomsports.ui.CorporalMenu
import com.runsync.tomtomsports.ui.MainMenu
import com.runsync.tomtomsports.ui.MainViewModel
import com.runsync.tomtomsports.ui.MensalMenu
import com.runsync.tomtomsports.ui.PerfilMenu

enum class AbaApp(val titulo: String) {
    PRINCIPAL("Principal"),
    MENSAL("Mensal"),
    CORPORAL("Corporal"),
    PERFIL("Perfil")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RunSyncApp()
            }
        }
    }
}

@Composable
fun RunSyncApp(vm: MainViewModel = viewModel()) {
    var abaAtual by rememberSaveable { mutableStateOf(AbaApp.PRINCIPAL) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = abaAtual == AbaApp.PRINCIPAL,
                    onClick = { abaAtual = AbaApp.PRINCIPAL },
                    icon = { Icon(Icons.Default.DirectionsRun, contentDescription = null) },
                    label = { Text("Principal") }
                )
                NavigationBarItem(
                    selected = abaAtual == AbaApp.MENSAL,
                    onClick = { abaAtual = AbaApp.MENSAL },
                    icon = { Icon(Icons.Default.Today, contentDescription = null) },
                    label = { Text("Mensal") }
                )
                NavigationBarItem(
                    selected = abaAtual == AbaApp.CORPORAL,
                    onClick = { abaAtual = AbaApp.CORPORAL },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                    label = { Text("Corporal") }
                )
                NavigationBarItem(
                    selected = abaAtual == AbaApp.PERFIL,
                    onClick = { abaAtual = AbaApp.PERFIL },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Perfil") }
                )
            }
        }
    ) { padding ->
        when (abaAtual) {
            AbaApp.PRINCIPAL -> MainMenu(modifier = Modifier.padding(padding), vm = vm)
            AbaApp.MENSAL -> MensalMenu(modifier = Modifier.padding(padding), vm = vm)
            AbaApp.CORPORAL -> CorporalMenu(modifier = Modifier.padding(padding), vm = vm)
            AbaApp.PERFIL -> PerfilMenu(modifier = Modifier.padding(padding), vm = vm)
        }
    }
}
