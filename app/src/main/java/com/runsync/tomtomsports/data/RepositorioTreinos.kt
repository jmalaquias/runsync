package com.runsync.tomtomsports.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RepositorioTreinos {
    private val _atividades = MutableStateFlow<List<Atividade>>(emptyList())
    val atividades: StateFlow<List<Atividade>> = _atividades.asStateFlow()

    private val _corporal = MutableStateFlow(
        EstadoCorporal(
            vo2Max = null,
            idadeFitness = null,
            ritmoCardiacoRepouso = null,
            pesoKg = null,
            sonoHoras = null
        )
    )
    val corporal: StateFlow<EstadoCorporal> = _corporal.asStateFlow()

    private val _perfil = MutableStateFlow(
        Perfil(
            nome = "",
            apelido = "",
            sexo = "",
            dataNascimento = null,
            alturaCm = null,
            pesoKg = null,
            relogio = "TomTom GPS Watch"
        )
    )
    val perfil: StateFlow<Perfil> = _perfil.asStateFlow()

    fun guardarAtividadeRecebida(atividade: Atividade) {
        _atividades.value = (listOf(atividade) + _atividades.value).sortedByDescending { it.dataHoraInicio }
    }

    fun resumoMensal(): List<ResumoMensal> {
        return _atividades.value
            .groupBy { it.dataHoraInicio.toLocalDate() }
            .map { (dia, lista) ->
                ResumoMensal(
                    data = dia,
                    kms = lista.sumOf { it.distanciaKm },
                    tempoMinutos = lista.sumOf { it.tempoMinutos }
                )
            }
            .sortedByDescending { it.data }
    }

    fun atualizarCorporal(estado: EstadoCorporal) {
        _corporal.value = estado
    }

    fun atualizarPerfil(perfil: Perfil) {
        _perfil.value = perfil
    }

    fun temDadosReais(): Boolean {
        return _atividades.value.isNotEmpty() ||
            _corporal.value.vo2Max != null ||
            _perfil.value.nome.isNotBlank()
    }

    fun limparDados() {
        _atividades.value = emptyList()
        _corporal.value = EstadoCorporal(null, null, null, null, null)
        _perfil.value = _perfil.value.copy(
            nome = "",
            apelido = "",
            sexo = "",
            dataNascimento = null,
            alturaCm = null,
            pesoKg = null
        )
    }
}
