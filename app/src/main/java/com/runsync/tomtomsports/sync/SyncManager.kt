package com.runsync.tomtomsports.sync

import com.runsync.tomtomsports.data.Atividade
import com.runsync.tomtomsports.data.EstadoSincronizacao
import java.time.LocalDateTime
import kotlinx.coroutines.delay

class SyncManager {
    private var estado = EstadoSincronizacao(
        relogioConectado = false,
        ultimaSincronizacao = null,
        sincronizacaoAutomaticaAtiva = false
    )

    suspend fun sincronizarInicialmente(): EstadoSincronizacao {
        delay(500)
        estado = estado.copy(relogioConectado = true)

        sincronizarDataHoraRelogio()
        ativarMonitorizacaoContinua()
        sincronizarDadosPendentes()

        return estado
    }

    private suspend fun sincronizarDataHoraRelogio() {
        delay(250)
        estado = estado.copy(ultimaSincronizacao = LocalDateTime.now())
    }

    private fun ativarMonitorizacaoContinua() {
        estado = estado.copy(sincronizacaoAutomaticaAtiva = true)
    }

    suspend fun sincronizarQuandoTreinoFinaliza(atividade: Atividade): EstadoSincronizacao {
        if (!estado.relogioConectado) {
            sincronizarInicialmente()
        }
        enviarAtividadeParaTelemovel(atividade)
        estado = estado.copy(ultimaSincronizacao = LocalDateTime.now())
        return estado
    }

    private suspend fun enviarAtividadeParaTelemovel(atividade: Atividade) {
        delay(400)
        atividade.id
    }

    private suspend fun sincronizarDadosPendentes() {
        delay(300)
    }
}
