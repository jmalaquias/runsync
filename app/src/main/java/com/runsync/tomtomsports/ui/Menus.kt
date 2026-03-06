package com.runsync.tomtomsports.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.runsync.tomtomsports.data.Perfil
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun MainMenu(modifier: Modifier = Modifier, vm: MainViewModel) {
    val atividades by vm.atividades.collectAsState()
    val sync by vm.estadoSync.collectAsState()

    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Estado do relógio", style = MaterialTheme.typography.titleMedium)
                    Text(if (sync.relogioConectado) "Relógio ligado" else "Relógio desligado")
                    Text(
                        "Última sincronização: ${sync.ultimaSincronizacao?.format(DateTimeFormatter.ofPattern("dd/MM HH:mm")) ?: "sem dados"}"
                    )
                    Text(if (sync.sincronizacaoAutomaticaAtiva) "Sync contínua ativa" else "Sync contínua inativa")
                    Text("Origem dos dados: ${sync.origemDados}")
                }
            }
        }

        item {
            Text("Últimas 5 atividades", style = MaterialTheme.typography.titleLarge)
        }

        if (atividades.isEmpty()) {
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "Ainda não existem atividades reais sincronizadas do relógio.",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        } else {
            items(atividades.take(5)) { atividade ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(atividade.tipo.name)
                        Text("Distância: ${atividade.distanciaKm} km")
                        Text("Passos: ${atividade.passos}")
                        Text("Tempo: ${atividade.tempoMinutos} min")
                        Text("Kcal: ${atividade.kcal}")
                        Text("Mapa: ${atividade.mapaResumo}")
                    }
                }
            }
        }

        item {
            Button(onClick = { vm.limparDadosNaoReais() }) {
                Text("Limpar dados de demonstração")
            }
        }
    }
}

@Composable
fun MensalMenu(modifier: Modifier = Modifier, vm: MainViewModel) {
    val mensal by vm.mensal.collectAsState()

    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("Resumo por mês/dia", style = MaterialTheme.typography.titleLarge)
        }
        if (mensal.isEmpty()) {
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text("Sem dados sincronizados para apresentar.", modifier = Modifier.padding(16.dp))
                }
            }
        } else {
            items(mensal) { item ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(item.data.format(DateTimeFormatter.ofPattern("dd/MM")))
                        Text("${item.kms} km")
                        Text("${item.tempoMinutos} min")
                    }
                }
            }
        }
    }
}

@Composable
fun CorporalMenu(modifier: Modifier = Modifier, vm: MainViewModel) {
    val estado by vm.corporal.collectAsState()

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Indicadores corporais", style = MaterialTheme.typography.titleLarge)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("VO2Max: ${estado.vo2Max ?: "sem dados"}")
                Text("Idade fitness: ${estado.idadeFitness ?: "sem dados"}")
                Text("Ritmo cardíaco repouso: ${estado.ritmoCardiacoRepouso ?: "sem dados"}")
                Text("Peso: ${estado.pesoKg ?: "sem dados"}")
                Text("Sono: ${estado.sonoHoras ?: "sem dados"}")
            }
        }
    }
}

@Composable
fun PerfilMenu(modifier: Modifier = Modifier, vm: MainViewModel) {
    val perfil by vm.perfil.collectAsState()
    var draft by remember(perfil) { mutableStateOf(perfil) }

    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("Perfil", style = MaterialTheme.typography.titleLarge)
            Text("Relógio: ${perfil.relogio}")
        }

        item { CampoPerfil("Nome", draft.nome) { draft = draft.copy(nome = it) } }
        item { CampoPerfil("Apelido", draft.apelido) { draft = draft.copy(apelido = it) } }
        item { CampoPerfil("Sexo", draft.sexo) { draft = draft.copy(sexo = it) } }
        item { CampoPerfil("Data de nascimento (AAAA-MM-DD)", draft.dataNascimento?.toString() ?: "") { } }
        item { CampoPerfil("Altura (cm)", draft.alturaCm?.toString() ?: "") { } }
        item { CampoPerfil("Peso (kg)", draft.pesoKg?.toString() ?: "") { } }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Pré-visualização")
                    Text("${draft.nome} ${draft.apelido} - ${draft.sexo}")
                }
            }
        }

        item {
            Button(onClick = {
                vm.atualizarPerfil(
                    Perfil(
                        nome = draft.nome,
                        apelido = draft.apelido,
                        sexo = draft.sexo,
                        dataNascimento = perfil.dataNascimento ?: LocalDate.of(1990, 1, 1),
                        alturaCm = perfil.alturaCm,
                        pesoKg = perfil.pesoKg,
                        relogio = perfil.relogio
                    )
                )
            }) {
                Text("Guardar perfil")
            }
        }
    }
}

@Composable
private fun CampoPerfil(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth()
    )
}
