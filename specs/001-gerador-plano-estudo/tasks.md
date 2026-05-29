# Tasks: Gerador de Planos de Estudo (MVP)

**Input**: Design documents from `specs/001-gerador-plano-estudo/`

**Prerequisites**: plan.md, spec.md, research.md, data-model.md

**Tests**: Testes de integração (Quarkus Integration Tests) são obrigatórios para lógica crítica e serviços conforme a Constituição.

**Organization**: Tarefas agrupadas por histórias de usuário para entrega incremental e testabilidade independente.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Pode rodar em paralelo (arquivos diferentes, sem dependências)
- **[Story]**: A qual história de usuário esta tarefa pertence (ex: US1, US2, US3)

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Inicialização do projeto e estrutura básica Quarkus/Maven.

- [x] T001 Criar estrutura de pacotes base `br.edu.geradorplanoestudos.[presentation,service,repository,entity,security,util]`
- [x] T002 Configurar pom.xml com dependências de MyFaces, PrimeFaces, Hibernate e Security JPA (verificado em pom.xml atual)
- [x] T003 [P] Configurar `application.properties` com dados de conexão PostgreSQL e tema PrimeFaces em `src/main/resources/application.properties`
- [x] T004 Criar `beans.xml` vazio para habilitar CDI em `src/main/resources/META-INF/beans.xml`
- [x] T005 [P] Criar template JSF base (layout) em `src/main/resources/META-INF/resources/templates/layout.xhtml`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Infraestrutura de segurança (RBAC) e persistência base.

- [ ] T006 Criar entidade `Usuario` para RBAC em `src/main/java/br/edu/geradorplanoestudos/model/entity/Usuario.java`
- [ ] T007 Configurar Quarkus Security JPA (Elytron) para autenticação baseada em banco de dados
- [ ] T008 [P] Implementar `UsuarioRepository` e `UsuarioService` para carga inicial de usuários (Seed)
- [ ] T009 [P] Criar tela de login `login.xhtml` e configurar filtros de segurança em `application.properties`
- [ ] T010 Implementar utilitário de log para conformidade com a Constituição em `src/main/java/br/edu/geradorplanoestudos/util/LoggerProducer.java`

---

## Phase 3: User Story 1 - Criar Disciplina e Estruturar Tópicos (Priority: P1) 🎯 MVP

**Goal**: Permitir que o aluno organize o conteúdo que precisa estudar.

**Independent Test**: Usuário logado cria disciplina, adiciona tópicos, edita e visualiza a lista.

### Tests for User Story 1

- [x] T011 [P] [US1] Criar teste de integração para fluxo de criação de Disciplina em `src/test/java/br/edu/geradorplanoestudos/integration/DisciplinaServiceTest.java`

### Implementation for User Story 1

- [X] T012 [P] [US1] Criar entidade `Disciplina` em `src/main/java/br/edu/geradorplanoestudos/model/entity/Disciplina.java`
- [X] T013 [P] [US1] Criar entidade `Topico` em `src/main/java/br/edu/geradorplanoestudos/model/entity/Topico.java` (FK para Disciplina)
- [x] T014 [US1] Implementar `DisciplinaRepository` e `DisciplinaService` com filtragem por usuário logado (Filtragem pendente da Phase 2)
- [x] T015 [US1] Implementar `TopicoRepository` e `TopicoService`
- [x] T016 [US1] Criar backing bean `DisciplinaBean` em `src/main/java/br/edu/geradorplanoestudos/presentation/DisciplinaBean.java`
- [x] T017 [US1] Criar página de listagem e formulário `disciplinas/lista.xhtml` usando PrimeFaces `p:dataTable` e `p:dialog`

---

## Phase 4: User Story 2 - Configurar Disponibilidade de Estudo (Priority: P1)

**Goal**: Definir a carga horária diária do aluno.

**Independent Test**: Configurar horas para segunda a domingo e validar persistência.

### Tests for User Story 2

- [x] T018 [P] [US2] Criar teste de validação para regra de "uma entrada por dia da semana" em `src/test/java/br/edu/geradorplanoestudos/validation/DisponibilidadeTest.java`

### Implementation for User Story 2

- [x] T019 [P] [US2] Criar entidade `Disponibilidade` com Enum `DayOfWeek` em `src/main/java/br/edu/geradorplanoestudos/model/entity/Disponibilidade.java`
- [x] T020 [US2] Implementar `DisponibilidadeService` para salvar o perfil semanal do usuário
- [x] T021 [US2] Criar página `configuracao/disponibilidade.xhtml` com grid de edição PrimeFaces

---

## Phase 5: User Story 3 - Gerar Plano de Estudo (Priority: P1)

**Goal**: O core do sistema: distribuir tópicos e revisões automaticamente.

**Independent Test**: Clicar em "Gerar" e validar se as sessões iniciais e revisões (D+1, 7, 15, 30) foram criadas respeitando as horas.

### Tests for User Story 3

- [x] T022 [P] [US3] Criar teste de integração para o algoritmo de Spaced Repetition em `src/test/java/br/edu/geradorplanoestudos/integration/GeradorPlanoServiceTest.java`

### Implementation for User Story 3

- [x] T023 [P] [US3] Criar entidades `PlanoEstudo` e `SessaoEstudo`
- [x] T024 [US3] Implementar algoritmo de agendamento (Greedy Approach) em `GeradorPlanoService`
- [x] T025 [US3] Criar página de gatilho `plano/gerar.xhtml` com resumo das disciplinas e botão de ação

---

## Phase 6: User Story 4 - Visualizar e Navegar Plano (Priority: P2)

**Goal**: Consultar o cronograma gerado.

**Independent Test**: Navegar pelos dias do plano e ver sessões agendadas.

### Implementation for User Story 4

- [x] T026 [US4] Implementar consulta de sessões por data no `SessaoEstudoService`
- [x] T027 [US4] Criar página `plano/visualizar.xhtml` com componentes de navegação de data (PrimeFaces `p:schedule` ou custom)

---

## Phase 7: User Story 5 - Marcar Sessão como Concluída (Priority: P2)

**Goal**: Rastrear o progresso real do aluno.

**Independent Test**: Marcar sessão e ver mudança de status/cor na visualização.

### Implementation for User Story 5

- [ ] T028 [US5] Implementar método de conclusão no `SessaoEstudoService` (atualizando status para CONCLUIDA)
- [ ] T029 [US5] Integrar botão de conclusão na visualização do plano (AJAX update)

---

## Phase 8: User Story 6 - Visualizar Dashboard de Progresso (Priority: P3)

**Goal**: Visão geral e motivação.

**Independent Test**: Ver percentual de conclusão e streak no index.

### Implementation for User Story 6

- [ ] T030 [US6] Implementar lógica de cálculo de progresso e streak no `DashboardService`
- [ ] T031 [US6] Criar página inicial `index.xhtml` com indicadores PrimeFaces

---

## Phase 9: User Story 7 - Recalcular Plano (Priority: P3)

**Goal**: Flexibilidade em caso de imprevistos.

**Independent Test**: Disparar recálculo e ver tópicos atrasados redistribuídos.

### Implementation for User Story 7

- [ ] T032 [US7] Implementar lógica de redistribuição de sessões pendentes/atrasadas no `GeradorPlanoService`

---

## Phase 10: Polish & Cross-Cutting Concerns

- [ ] T033 [P] Finalizar diário técnico em `docs/relatorio.md` com logs de IA
- [ ] T034 Revisar aderência à Constituição (Arquitetura em 4 camadas) em todo o código
- [ ] T035 [P] Executar validação final via `quickstart.md`

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup & Foundational**: Devem ser concluídos primeiro para garantir segurança e banco.
- **US1 & US2**: Podem ser feitas em paralelo, mas ambas bloqueiam a **US3** (Geração).
- **US3**: Bloqueia Visualização (**US4**) e Conclusão (**US5**).
- **US6 & US7**: Tarefas de refinamento final.

### Parallel Opportunities

- T003, T005, T008, T009 (Infra e UI inicial)
- Entidades de diferentes histórias (T012, T013, T019, T023)
- Testes de integração (T011, T018, T022)

---

## Implementation Strategy

### MVP First (Sprint 1)
1. Setup e Foundation (T001-T010)
2. Gestão de Conteúdo (US1: T011-T017)
3. Disponibilidade (US2: T018-T021)
4. Motor de Geração (US3: T022-T025)

**Checkpoint**: Sistema funcional capaz de gerar um plano de estudos básico.
