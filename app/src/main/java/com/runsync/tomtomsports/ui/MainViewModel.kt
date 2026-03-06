package com.runsync.tomtomsports.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.runsync.tomtomsports.data.Atividade
import com.runsync.tomtomsports.data.EstadoCorporal
import com.runsync.tomtomsports.data.EstadoSincronizacao
import com.runsync.tomtomsports.data.Perfil
import com.runsync.tomtomsports.data.RepositorioTreinos
import com.runsync.tomtomsports.data.ResumoMensal
import com.runsync.tomtomsports.sync.SyncManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val syncManager = SyncManager()
    private val repositorio = RepositorioTreinos()

    private val _atividades = MutableStateFlow(emptyList<Atividade>())
    val atividades: StateFlow<List<Atividade>> = _atividades.asStateFlow()

    private val _mensal = MutableStateFlow(emptyList<ResumoMensal>())
    val mensal: StateFlow<List<ResumoMensal>> = _mensal.asStateFlow()

    private val _corporal = MutableStateFlow(repositorio.corporal.value)
    val corporal: StateFlow<EstadoCorporal> = _corporal.asStateFlow()

    private val _perfil = MutableStateFlow(repositorio.perfil.value)
    val perfil: StateFlow<Perfil> = _perfil.asStateFlow()

    private val _estadoSync = MutableStateFlow(
        EstadoSincronizacao(
            relogioConectado = false,
            ultimaSincronizacao = null,
            sincronizacaoAutomaticaAtiva = false,
            origemDados = "Sem sincronização real"
        )
    )
    val estadoSync: StateFlow<EstadoSincronizacao> = _estadoSync.asStateFlow()

    init {
        sincronizacaoInicial()
    }

    private fun sincronizacaoInicial() {
        viewModelScope.launch {
            _estadoSync.value = syncManager.sincronizarInicialmente()
            publicarEstado()
        }
    }

    fun treinoFinalizado(atividade: Atividade) {
        viewModelScope.launch {
            _estadoSync.value = syncManager.sincronizarQuandoTreinoFinaliza(atividade)
            repositorio.guardarAtividadeRecebida(atividade)
            publicarEstado()
        }
    }

    fun atualizarPerfil(novoPerfil: Perfil) {
        repositorio.atualizarPerfil(novoPerfil)
        publicarEstado()
    }

    fun limparDadosNaoReais() {
        repositorio.limparDados()
        _estadoSync.value = _estadoSync.value.copy(origemDados = "Sem sincronização real")
        publicarEstado()
    }

    private fun publicarEstado() {
        _atividades.value = repositorio.atividades.value
        _mensal.value = repositorio.resumoMensal()
        _corporal.value = repositorio.corporal.value
        _perfil.value = repositorio.perfil.value
        if (!repositorio.temDadosReais()) {
            _estadoSync.value = _estadoSync.value.copy(origemDados = "Sem sincronização real")
        }
    }
}
