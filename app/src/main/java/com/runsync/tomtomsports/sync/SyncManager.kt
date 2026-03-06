package com.runsync.tomtomsports.sync

import com.runsync.tomtomsports.data.Atividade
import com.runsync.tomtomsports.data.EstadoSincronizacao
import java.time.LocalDateTime
import kotlinx.coroutines.delay

class SyncManager {
    private var estado = EstadoSincronizacao(
        relogioConectado = false,
        ultimaSincronizacao = null,
        sincronizacaoAutomaticaAtiva = false,
        origemDados = "Sem sincronização real"
    )

    suspend fun sincronizarInicialmente(): EstadoSincronizacao {
        delay(500)
        estado = estado.copy(
            relogioConectado = true,
            origemDados = "Relógio TomTom ligado"
        )

        sincronizarDataHoraRelogio()
        ativarMonitorizacaoContinua()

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
        estado = estado.copy(
            ultimaSincronizacao = LocalDateTime.now(),
            origemDados = "Atividade recebida do relógio"
        )
        return estado
    }

    private suspend fun enviarAtividadeParaTelemovel(atividade: Atividade) {
        delay(400)
        atividade.id
    }
}
