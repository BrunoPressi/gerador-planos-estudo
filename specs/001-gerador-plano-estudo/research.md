# Research: Gerador de Planos de Estudo

Este documento consolida as decisões técnicas e padrões de implementação para o Gerador de Planos de Estudo (MVP).

## 1. Algoritmo de Geração (Spaced Repetition)

### Definição das Janelas
Seguindo o requisito de Repetição Espaçada, cada tópico terá no máximo 5 sessões caso caibam dentro do cronograma até a data da prova:

1. **Sessão Inicial (D0)**: Primeiro contato com o conteúdo.
2. **Revisão 1 (D+1)**: 24h após o estudo inicial.
3. **Revisão 2 (D+7)**: 1 semana após (caso possível).
4. **Revisão 3 (D+15)**: ~2 semanas após (caso possível).
5. **Revisão 4 (D+30)**: ~1 mês após (caso possível).

### Estratégia de Agendamento (Greedy Approach)
Para o MVP, utilizaremos um algoritmo determinístico ganancioso:
- **Entrada**: Lista de Tópicos (ordenados por prioridade/ordem de criação), Disponibilidade Diária (horas), Data de Prova.
- **Passos**:
  1. Criar um mapa de ocupação por data: `Map<LocalDate, Double currentHours>`.
  2. Para cada Tópico:
     a. Encontrar a primeira data `D_init` que tenha espaço para a duração do tópico (ex: 1h ou 2h).
     b. Agendar **Estudo Inicial** em `D_init`.
     c. Calcular as datas ideais das revisões: `R1 = D_init + 1`, `R2 = D_init + 7`, etc.
     d. Para cada Revisão `Ri`:
        - Encontrar a primeira data `D_actual >= Ri` que tenha disponibilidade.
        - Agendar **Revisão i** em `D_actual`.
  3. **Conflito de Disponibilidade**: Se uma revisão não couber na data ideal, ela "empurra" o cronograma para o próximo dia livre.
  4. **Validação**: Se qualquer sessão ultrapassar a `Data da Prova`, o sistema emite um alerta de "Plano Inviável".

## 2. Integração JSF 4.1 + PrimeFaces 15 no Quarkus

### Configuração
- **Namespace**: `xmlns:h="jakarta.faces.html"`, `xmlns:p="http://primefaces.org/ui"`.
- **Escopos**: Utilizar `@jakarta.faces.view.ViewScoped` para beans que mantêm estado na página (formulários de CRUD) e `@RequestScoped` para ações simples.
- **Recursos Estáticos**: Localizados em `src/main/resources/META-INF/resources/`.
- **Tema**: Utilizar o tema padrão `saga` ou `lara-light-blue` via `application.properties`.

### Padrão de Componentes PrimeFaces
- `p:dataTable` com `lazy="true"` para listagens (opcional para MVP, mas recomendado).
- `p:dialog` para formulários de criação/edição rápidos.
- `p:confirmDialog` para exclusões.
- `p:messages` para feedback global.

## 3. Segurança (RBAC) com Security JPA

### Modelo de Dados
- Entidade `Usuario` com campos `email`, `senha_hash` (BCrypt), e `roles` (ex: "USER").
- Filtro de consultas: Todo repositório DEVE receber o `email` do usuário logado para filtrar os dados:
  `SELECT d FROM Disciplina d WHERE d.usuario.email = :email`

### Fluxo de Autenticação
- Login via Form Authentication padrão do Quarkus interceptando `j_security_check`.
- Redirecionamento configurado em `application.properties`.
- Bean de Sessão: Injetar `SecurityIdentity` para obter detalhes do usuário logado e injetar no fluxo de serviço.

## 4. Estrutura de Testes (Quarkus Integration)

- **Testes de Serviço**: Utilizar `@QuarkusTest` para injetar serviços e testar a lógica de geração de plano sem depender de UI.
- **H2 Database (Testes)**: Utilizar banco em memória para testes rápidos, mas garantindo compatibilidade com PostgreSQL.
- **Cenário Crítico**: Testar a distribuição de um tópico com 4 revisões em um cenário de disponibilidade limitada (ex: apenas 1h/dia).

---
**Status**: Pesquisa concluída. Pronto para Phase 1.
