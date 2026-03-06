package com.runsync.tomtomsports.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.runsync.tomtomsports.data.Atividade
import com.runsync.tomtomsports.data.EstadoCorporal
import com.runsync.tomtomsports.data.EstadoSincronizacao
import com.runsync.tomtomsports.data.FakeRepository
import com.runsync.tomtomsports.data.Perfil
import com.runsync.tomtomsports.data.ResumoMensal
import com.runsync.tomtomsports.sync.SyncManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val syncManager = SyncManager()

    private val _atividades = MutableStateFlow(FakeRepository.ultimasAtividades())
    val atividades: StateFlow<List<Atividade>> = _atividades.asStateFlow()

    private val _mensal = MutableStateFlow(FakeRepository.resumoMensal())
    val mensal: StateFlow<List<ResumoMensal>> = _mensal.asStateFlow()

    private val _corporal = MutableStateFlow(FakeRepository.estadoCorporal())
    val corporal: StateFlow<EstadoCorporal> = _corporal.asStateFlow()

    private val _perfil = MutableStateFlow(FakeRepository.perfil())
    val perfil: StateFlow<Perfil> = _perfil.asStateFlow()

    private val _estadoSync = MutableStateFlow(
        EstadoSincronizacao(
            relogioConectado = false,
            ultimaSincronizacao = null,
            sincronizacaoAutomaticaAtiva = false
        )
    )
    val estadoSync: StateFlow<EstadoSincronizacao> = _estadoSync.asStateFlow()

    init {
        sincronizacaoInicial()
    }

    private fun sincronizacaoInicial() {
        viewModelScope.launch {
            _estadoSync.value = syncManager.sincronizarInicialmente()
        }
    }

    fun treinoFinalizado(atividade: Atividade) {
        viewModelScope.launch {
            _estadoSync.value = syncManager.sincronizarQuandoTreinoFinaliza(atividade)
            _atividades.value = listOf(atividade) + _atividades.value.take(4)
        }
    }

    fun atualizarPerfil(novoPerfil: Perfil) {
        _perfil.value = novoPerfil
    }
}
