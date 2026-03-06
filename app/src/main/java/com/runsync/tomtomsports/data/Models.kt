package com.runsync.tomtomsports.data

import java.time.LocalDate
import java.time.LocalDateTime

enum class TipoDesporto {
    CORRIDA,
    CAMINHADA,
    CICLISMO,
    TREINO_LIVRE
}

data class Atividade(
    val id: String,
    val tipo: TipoDesporto,
    val dataHoraInicio: LocalDateTime,
    val dataHoraFim: LocalDateTime,
    val distanciaKm: Double,
    val passos: Int,
    val tempoMinutos: Int,
    val kcal: Int,
    val mapaResumo: String
)

data class ResumoMensal(
    val data: LocalDate,
    val kms: Double,
    val tempoMinutos: Int
)

data class EstadoCorporal(
    val vo2Max: Double?,
    val idadeFitness: Int?,
    val ritmoCardiacoRepouso: Int?,
    val pesoKg: Double?,
    val sonoHoras: Double?
)

data class Perfil(
    val nome: String,
    val apelido: String,
    val sexo: String,
    val dataNascimento: LocalDate?,
    val alturaCm: Int?,
    val pesoKg: Double?,
    val relogio: String
)

data class EstadoSincronizacao(
    val relogioConectado: Boolean,
    val ultimaSincronizacao: LocalDateTime?,
    val sincronizacaoAutomaticaAtiva: Boolean,
    val origemDados: String
)
