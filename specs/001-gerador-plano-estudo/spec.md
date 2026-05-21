# Feature Specification: Gerador de Planos de Estudo (MVP)

**Feature Branch**: `001-gerador-plano-estudo`

**Created**: 20/05/2026

**Status**: Draft

**Input**: Specification based on PRD v1.1 (20/05/2026)

---

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Criar Disciplina e Estruturar Tópicos (Priority: P1)

João é um estudante de Engenharia de Software com várias disciplinas simultâneas. Ele precisa estruturar suas disciplinas e seus tópicos de estudo no sistema para poder gerar um plano.

**Why this priority**: Foundational feature. Sem disciplinas e tópicos não há como gerar um plano de estudo. É a entrada de dados crítica para todo o fluxo.

**Independent Test**: Pode ser testado independentemente por: usuário cria 3 disciplinas com nomes, datas de prova e 3 tópicos cada, visualiza a estrutura criada, edita um tópico e o visualiza atualizado, e deleta uma disciplina (verificando que tópicos foram removidos). Entrega valor porque permite organizar conteúdo.

**Acceptance Scenarios**:

1. **Given** um usuário autenticado, **When** acessa a seção de disciplinas, **Then** visualiza um botão "Nova Disciplina" e uma lista vazia
2. **Given** um usuário criou uma disciplina com nome "Cálculo I", data de prova "30/06/2026", **When** acessa a lista de disciplinas, **Then** a disciplina aparece com seus dados
3. **Given** uma disciplina criada, **When** clica em "Adicionar Tópico", **Then** um formulário aparece pedindo nome e descrição
4. **Given** um tópico adicionado "Derivadas", **When** visualiza a disciplina, **Then** o tópico aparece na lista
5. **Given** um tópico criado, **When** clica em editar, **Then** consegue alterar nome/descrição e salvar
6. **Given** uma disciplina com tópicos, **When** clica em deletar disciplina, **Then** a disciplina e seus tópicos são removidos

---

### User Story 2 - Configurar Disponibilidade de Estudo (Priority: P1)

Maria estuda para um concurso público e precisa informar quantas horas por dia está disponível para estudar em cada dia da semana, para que o plano seja realista com sua agenda.

**Why this priority**: Crítico para geração correta do plano. Sem informar disponibilidade, o algoritmo não consegue distribuir os tópicos adequadamente.

**Independent Test**: Pode ser testado por: usuário define 2h de estudo de segunda a sexta e 4h no fim de semana, visualiza a configuração salva, altera para 3h/dia, e verifica a mudança. Entrega valor porque o plano gerado será mais preciso e alinhado à realidade.

**Acceptance Scenarios**:

1. **Given** um usuário autenticado, **When** acessa a seção "Configurar Disponibilidade", **Then** visualiza uma tabela com dias da semana e campos para horas
2. **Given** um usuário, **When** insere "2" horas para segunda-feira e salva, **Then** o sistema grava e exibe mensagem de sucesso
3. **Given** um usuário com disponibilidade já configurada, **When** altera segunda-feira de 2h para 3h, **Then** a mudança é salva
4. **Given** um usuário com disponibilidade configurada, **When** tenta gerar um plano, **Then** o sistema usa essas horas como base

---

### User Story 3 - Gerar Plano de Estudo (Priority: P1)

Carlos precisa gerar um plano que distribua automaticamente os tópicos de suas disciplinas ao longo dos dias até a data de prova, respeitando sua disponibilidade de estudo.

**Why this priority**: Core feature. É a funcionalidade principal que diferencia o sistema. Sem geração automática, volta-se ao problema de planejar manualmente.

**Independent Test**: Pode ser testado por: usuário com 3 disciplinas (10 tópicos total), 30 dias até a prova, 2h/dia; clica em "Gerar Plano"; valida que todas as sessões aparecem distribuídas nos 30 dias; verifica que sessões de revisão (D+1, D+7, D+15, D+30) são incluídas. Entrega valor porque organiza automaticamente o cronograma.

**Acceptance Scenarios**:

1. **Given** um usuário com disciplinas, tópicos e disponibilidade configurados, **When** clica em "Gerar Plano", **Then** o sistema calcula e exibe um cronograma
2. **Given** disciplinas com data de prova em 30 dias e 10 tópicos, **When** o plano é gerado, **Then** cada tópico tem uma sessão inicial agendada
3. **Given** um tópico estudado em D, **When** o plano é gerado, **Then** aparecem 4 sessões de revisão em D+1, D+7, D+15 e D+30
4. **Given** uma disponibilidade de 2h/dia, **When** o plano é gerado, **Then** nenhum dia tem mais de 2h de estudo agendado
5. **Given** um plano gerado, **When** o usuário clica em "Visualizar Plano", **Then** aparece um cronograma navegável por dias

---

### User Story 4 - Visualizar e Navegar Plano (Priority: P2)

João quer ver seu plano de estudos gerado de forma clara, com sessões ordenadas e conseguir navegar entre dias para visualizar o que vem pela frente.

**Why this priority**: Essencial para usabilidade. O usuário precisa entender o plano e saber o que estudar hoje e nos próximos dias.

**Independent Test**: Pode ser testado por: visualizar plano para o dia, ver próximos 3 dias, clicar em botão "Próximo" e visualizar próximas sessões, clicar em botão "Anterior" e voltar. Entrega valor porque oferece boa experiência ao consultar o cronograma.

**Acceptance Scenarios**:

1. **Given** um plano gerado, **When** usuário visualiza "Plano para Hoje", **Then** sessões de hoje aparecem em ordem cronológica
2. **Given** um plano com múltiplos dias, **When** navega com "Próximo", **Then** aparecem as sessões do dia seguinte
3. **Given** um plano visualizado, **When** clica em uma sessão específica, **Then** vê nome do tópico, disciplina, horário e duração

---

### User Story 5 - Marcar Sessão como Concluída (Priority: P2)

Maria completa uma sessão de estudo e quer marcar como feita, para o sistema rastrear seu progresso e não contar essa sessão novamente.

**Why this priority**: Necessário para feedback ao usuário e rastreamento de progresso. Sem marcação, não há como saber o que foi estudado.

**Independent Test**: Pode ser testado por: marcar uma sessão como concluída, visualizar que estado mudou, desmarcar (se aplicável), marcar de novo. Entrega valor porque oferece feedback visual do progresso.

**Acceptance Scenarios**:

1. **Given** uma sessão de estudo em "Pendente", **When** usuário clica em "Concluir", **Then** muda para "Concluída"
2. **Given** uma sessão concluída, **When** visualiza o plano, **Then** aparece com visual diferente (ex: com checkbox marcado, cor verde)
3. **Given** múltiplas sessões, **When** marca algumas como concluídas, **Then** o progresso da disciplina é atualizado

---

### User Story 6 - Visualizar Dashboard de Progresso (Priority: P3)

João quer ver um painel que mostre seu progresso geral: quantos dias seguidos estudou, porcentagem de conclusão por disciplina e sessões de hoje.

**Why this priority**: Gamificação e motivação. Oferece visibilidade do progresso, mas não é bloqueador para MVP.

**Independent Test**: Pode ser testado por: visualizar dashboard com sessões do dia, percentual de conclusão por disciplina, dias consecutivos (streak). Entrega valor porque motiva o aluno.

**Acceptance Scenarios**:

1. **Given** um usuário no dashboard, **When** carrega a página, **Then** aparece seção "Sessões de Hoje" com tarefas agendadas
2. **Given** um usuário com algumas sessões concluídas numa disciplina, **When** visualiza dashboard, **Then** vê percentual de conclusão (ex: 45%)
3. **Given** um usuário que estudou 5 dias seguidos sem faltar, **When** visualiza dashboard, **Then** vê streak de 5 dias
4. **Given** um usuário que não estudou hoje, **When** visualiza dashboard, **Then** streak reseta para 0

---

### User Story 7 - Recalcular Plano em Caso de Atraso (Priority: P3)

Carlos atrasou 2 sessões de estudo. O sistema deve recalcular automaticamente para reajustar o cronograma, movendo tópicos pendentes para dias posteriores ou aumentando horas de estudo dos dias seguintes.

**Why this priority**: Robustez do plano. Importante para lidar com realidade (atrasos acontecem), mas pode ter implementação simplificada no MVP.

**Independent Test**: Pode ser testado por: marcar sessão como "Atrasada", clicar em "Recalcular", validar que outras sessões foram reajustadas ou tópicos redistribuídos. Entrega valor porque o plano permanece realista.

**Acceptance Scenarios**:

1. **Given** um usuário com sessões atrasadas, **When** clica em "Recalcular Plano", **Then** sistema distribui novamente os tópicos remanescentes
2. **Given** sessões remanescentes e dias reduzidos até prova, **When** recalcula, **Then** exibe aviso se o novo plano não for viável (ex: "Impossível cobrir todos os tópicos")

---

### Edge Cases

- Quando usuário cria disciplina sem data de prova? → Sistema deve exigir data de prova (campo obrigatório).
- Quando usuário tenta gerar plano sem configurar disponibilidade? → Sistema deve mostrar aviso e sugerir configurar antes.
- Quando usuário tenta gerar plano com data de prova já passada? → Sistema deve alertar e não permitir.
- Quando disciplina está com 0 tópicos? → Sistema avisa que precisa de pelo menos 1 tópico.
- Quando múltiplas disciplinas têm mesma data de prova? → Sistema deve agrupar no plano final com revisões separadas por disciplina.

---

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: Sistema DEVE permitir que usuário crie uma disciplina fornecendo nome, data de prova, professor (opcional), créditos (opcional), curso (opcional)
- **FR-002**: Sistema DEVE permitir que usuário visualize lista de todas suas disciplinas
- **FR-003**: Sistema DEVE permitir que usuário edite disciplina (alterar qualquer campo)
- **FR-004**: Sistema DEVE permitir que usuário delete uma disciplina (e todos seus tópicos associados)
- **FR-005**: Sistema DEVE permitir que usuário crie um tópico dentro de uma disciplina, fornecendo nome e descrição
- **FR-006**: Sistema DEVE permitir que usuário visualize lista de tópicos da disciplina
- **FR-007**: Sistema DEVE permitir que usuário edite tópico (nome e descrição)
- **FR-008**: Sistema DEVE permitir que usuário delete um tópico
- **FR-009**: Sistema DEVE permitir que usuário configure sua disponibilidade de horas de estudo para cada dia da semana (segunda a domingo)
- **FR-010**: Sistema DEVE persistir a configuração de disponibilidade e usar na geração de planos
- **FR-011**: Sistema DEVE gerar um plano de estudo que distribua tópicos ao longo dos dias até data de prova, respeitando disponibilidade configurada
- **FR-012**: Sistema DEVE incluir sessões de revisão utilizando espaçamento spaced repetition (D+1, D+7, D+15, D+30)
- **FR-013**: Sistema DEVE exibir o plano gerado com navegação por dias
- **FR-014**: Sistema DEVE permitir que usuário marque uma sessão como "Concluída"
- **FR-015**: Sistema DEVE exibir um dashboard com sessões de hoje, percentual de conclusão por disciplina e streak de dias consecutivos de estudo

### Key Entities

- **Disciplina**: Representa uma disciplina/matéria. Atributos: nome, data_prova, professor, créditos, curso. Relacionamento: possui múltiplos Tópicos; pertence a um Usuário.
- **Tópico**: Representa um tópico de estudo dentro de uma disciplina. Atributos: nome, descrição. Relacionamento: pertence a uma Disciplina; gera múltiplas SessõesEstudo (inicial + revisões).
- **Disponibilidade**: Representa a configuração de horas-dia do usuário. Atributos: dia_semana, horas_estudo. Relacionamento: pertence a um Usuário.
- **PlanoEstudo**: Representa um "cronograma" gerado ou em execução. Atributos: nome, data_inicio, porcentagem_conclusao, data_criacao. Relacionamento: pertence a um Usuário; contém múltiplas SessõesEstudo; referencia múltiplas Disciplinas.
- **SessaoEstudo**: Representa uma sessão de estudo agendada. Atributos: data_inicio, data_fim (ou duracao), is_concluido, is_atrasada, is_revisao, numero_sequencia_revisao. Relacionamento: referencia um Tópico; inclusa em um PlanoEstudo.

---

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Um novo usuário consegue criar uma disciplina, definir 3 tópicos, configurar disponibilidade e gerar um plano em menos de 10 minutos sem tutoriais
- **SC-002**: Geração de plano para 10 disciplinas com 20 tópicos cada é concluída em menos de 5 segundos
- **SC-003**: Plano gerado cobre todos os tópicos pelo menos uma vez antes da data de prova
- **SC-004**: Plano gerado cumpre a restrição de disponibilidade: nenhum dia excede as horas configuradas
- **SC-005**: Usuário consegue navegar entre dias e visualizar todas as sessões do plano
- **SC-006**: Marcação de sessão como concluída é instantânea (sem delay perceptível)
- **SC-007**: Dashboard carrega em menos de 2 segundos
- **SC-008**: 95% de precisão: plano gerado está correto (todos tópicos, revisões nas datas certas, disponibilidade respeitada)

---

## Assumptions

- **Usuário único por sessão**: O MVP não implementa gerenciamento de acesso (RF-001 a RF-004 do PRD são fora de escopo). Haverá um usuário pré-configurado para demonstração.
- **Disponibilidade semanal**: Assumimos que a disponibilidade semanal do usuário não é fixa. Terá variações semanais por dia da semana e horários.
- **Duração configurável de sessão**: Cada disciplina terá uma duração padrão de sessão configurável (opções: 1h, 2h, 3h ou custom). Ao criar uma disciplina, o usuário escolhe qual duração preferida para seus tópicos.
- **Algoritmo de geração determinístico**: O sistema distribui sequencialmente os tópicos dos dias anteriores aos dias posteriores, sem busca de otimização avançada (algoritmos genéticos, etc.).
- **Sem conflitos de horários**: Cada dia é divido em "slots" de estudo, cada slot pode ter 1 ou mais sessões.
- **Tópicos são atômicos**: Um tópico não pode ser dividido em múltiplas sessões. Se um tópico requer 3h e a disponibilidade é 2h/dia, será agendado em múltiplos dias.
- **Revisões automáticas**: O sistema calcula automaticamente as 4 sessões de revisão após cada estudo inicial, sem opção de customização no MVP.
- **Timezone único**: Todos os usuários usam o mesmo timezone (Brasil/São Paulo).
- **Sem autenticação**: MVP não requer login. Dados são salvos localmente ou em sessão.

---

## Implementation Boundaries

### In Scope for MVP

- CRUD completo de disciplinas e tópicos
- Configuração de disponibilidade
- Geração de plano com spaced repetition
- Visualização de plano com navegação
- Marcação de conclusão de sessão
- Dashboard básico (sessões hoje + percentual + streak)

### Out of Scope Explicitly

- Gerenciamento de acesso e autenticação (fora do PRD sprint 1-5)
- Importação em massa de tópicos (ex: CSV)
- Integração com calendários (Google Calendar, Outlook)
- Notificações push
- Mobile app (versão web only)
- Exportação de plano em PDF
- Analytics avançadas
- Rede social / compartilhamento de planos

---

## Technical Context (from PRD)

- **Stack**: Quarkus 3.35.3, Jakarta EE 10, JSF 4.15.15 (MyFaces 4.1.3), JPA 7.1 (Hibernate), CDI 4.1, PostgreSQL 18.3
- **Code Organization**: Arquitetura em camadas (Controller JSF → Service CDI → Repository JPA → Entity JPA)
- **Development**: Maven 3.9.16, sprints de 1-2 semanas
- **Testing**: Testes de integração obrigatórios para lógica crítica
- **Documentation**: Diário técnico em `docs/relatorio.md`, rastreamento de IA

---

## Version History

| Version | Date       | Changes                           |
|---------|------------|-----------------------------------|
| 1.0     | 20/05/2026 | Initial specification from PRD v1.1 |



