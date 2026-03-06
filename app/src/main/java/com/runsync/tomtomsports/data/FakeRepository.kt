package com.runsync.tomtomsports.data

import java.time.LocalDate
import java.time.LocalDateTime

object FakeRepository {
    fun ultimasAtividades(): List<Atividade> = listOf(
        Atividade("1", TipoDesporto.CORRIDA, LocalDateTime.now().minusDays(1), LocalDateTime.now().minusDays(1).plusMinutes(52), 9.8, 11234, 52, 680, "Parque da Cidade"),
        Atividade("2", TipoDesporto.CAMINHADA, LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(2).plusMinutes(45), 4.2, 6730, 45, 230, "Marginal"),
        Atividade("3", TipoDesporto.CICLISMO, LocalDateTime.now().minusDays(3), LocalDateTime.now().minusDays(3).plusMinutes(63), 21.0, 0, 63, 740, "Serra"),
        Atividade("4", TipoDesporto.CORRIDA, LocalDateTime.now().minusDays(5), LocalDateTime.now().minusDays(5).plusMinutes(38), 6.7, 8230, 38, 490, "Praia"),
        Atividade("5", TipoDesporto.TREINO_LIVRE, LocalDateTime.now().minusDays(7), LocalDateTime.now().minusDays(7).plusMinutes(30), 2.0, 3000, 30, 190, "Ginásio")
    )

    fun resumoMensal(): List<ResumoMensal> = listOf(
        ResumoMensal(LocalDate.now().minusDays(1), 9.8, 52),
        ResumoMensal(LocalDate.now().minusDays(2), 4.2, 45),
        ResumoMensal(LocalDate.now().minusDays(3), 21.0, 63),
        ResumoMensal(LocalDate.now().minusDays(5), 6.7, 38),
        ResumoMensal(LocalDate.now().minusDays(7), 2.0, 30)
    )

    fun estadoCorporal(): EstadoCorporal = EstadoCorporal(
        vo2Max = 49.2,
        idadeFitness = 31,
        ritmoCardiacoRepouso = 56,
        pesoKg = 74.1,
        sonoHoras = 7.2
    )

    fun perfil(): Perfil = Perfil(
        nome = "Utilizador",
        apelido = "TomTom",
        sexo = "Masculino",
        dataNascimento = LocalDate.of(1992, 4, 15),
        alturaCm = 178,
        pesoKg = 74.1,
        relogio = "TomTom GPS Watch"
    )
}
