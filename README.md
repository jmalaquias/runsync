# RunSync (substituto da TomTom Sports)

App Android em Kotlin para substituir a antiga TomTom Sports para relógios TomTom GPS Watch.

## Fluxo principal implementado
1. Ao abrir a app, é feita **sincronização inicial** com o relógio.
2. Em seguida, a app sincroniza **data e hora** do relógio com o telemóvel.
3. A ligação fica ativa para sincronização contínua.
4. Quando um treino termina, a atividade é sincronizada para o telemóvel.

## Menus implementados
- **Menu Principal**
  - Últimas 5 atividades reais sincronizadas
  - Métricas: kms, passos, tempo, kcal
  - Campo de resumo do percurso (mapa)
- **Menu Mensal**
  - Histórico por dia/mês com dia, kms e tempo
- **Menu Corporal**
  - VO2Max, idade fitness, ritmo cardíaco, peso e sono
- **Menu Perfil**
  - Nome, relógio associado e edição de perfil

## Importante sobre dados
A app já **não usa dados fake pré-carregados**. Enquanto o relógio não enviar dados reais, os menus mostram estado "sem dados".

## Arquitetura (MVP inicial)
- `sync/SyncManager.kt`: lógica de sincronização inicial/contínua.
- `data/Models.kt`: modelos de domínio.
- `data/RepositorioTreinos.kt`: armazenamento em memória apenas com dados recebidos na sincronização.
- `ui/MainViewModel.kt`: estado da UI + orquestração de sync.
- `MainActivity.kt` + `ui/Menus.kt`: interface Compose com 4 menus.

## Próximos passos recomendados
1. Integrar BLE real com protocolo do TomTom GPS Watch.
2. Persistência local (Room) para atividades/perfil.
3. Mapa real com Google Maps ou Mapbox.
4. Sincronização em background com WorkManager.
5. Testes unitários de parsing/sync e testes instrumentados de UI.
