# Relatório Técnico de Desenvolvimento

---

## Identificação

| Campo | Valor                                                                        |
|---|------------------------------------------------------------------------------|
| **Nome do projeto** | Gerador de Planos de Estudo                                                  |
| **Aluno** | Bruno Pressi                                                                 |
| **Repositório** | `https://github.com/profdiegoinacio/ads175-26pl1-trabalho-final-BrunoPressi` |
| **Período** | Maio/2026 - Julho/2026                                                       |
| **Vídeo de apresentação** | _(link após entrega)_                                                        |

---

## 1. Ambiente de desenvolvimento

### 1.1 Hardware e sistema operacional

| Item | Descrição  |
|---|------------|
| Sistema operacional | Win11 25H2 |
| Memória RAM | 16GB       |

### 1.2 Ferramentas e versões

| Ferramenta        | Versão   | Finalidade                          |
|-------------------|----------|-------------------------------------|
| IntelliJ          | 2026.1.2 | Ambiente de desenvolvimento         |
| JDK               | 21       | Kit de desenvolvimento              |
| Maven             | 3.9.16   | Gerenciador do projeto/dependências |
| Quarkus CLI       | 3.35.3   | Ferramenta de linha de comando      |
| PostgreSQL        | 18.3     | Persistência de dados               |
| Git               | 2.54.0   | Versionar o código do projeto       |

### 1.3 Extensões e plugins relevantes

- Gemini Code Assist
- GitHub Copilot
- Spec-Kit 
- Maven

### 1.4 Configuração do banco de dados

```
Host: localhost
Porta: 5432
Banco: geradorplanoestudos
Usuário: postgres
```
---

## 2. Uso de Inteligência Artificial

### 2.1 Ferramentas de IA utilizadas

| Ferramenta             | Versão / Plano | Como foi usada                                 |
|------------------------|----------------|------------------------------------------------|
| _(Gemini CLI)_         | PRO            | Agente de IA para o Spec-Kit                   |
| _(Gemini Code Assist)_ | PRO            | Para perguntas e dúvidas gerais sobre o projeto |

---

### 2.2 Registro de uso por sprint

---

#### Sprint 0

**1. Contexto da tarefa**
- Objetivo da tarefa: Implementar a primeira versão do Documento de Visão, definindo o escopo, stakeholders, perfis de usuário e atributos de qualidade do projeto.
- Arquivos / artefatos impactados: docs/visao.md

**2. Evidência de prompt**
- Ferramenta: Gemini Code Assist
- Data: 13/05/2026
- Prompt utilizado:
  ```
  Gostaria de dicas de como preencher o documento de visao: visao.md
  ```
- Trecho da resposta aproveitado:
  ```
  A resposta da IA forneceu uma estrutura clara para o documento de visão, sugerindo seções como "Visão Geral do Projeto", "Stakeholders", "Perfis de Usuário" e "Atributos de Qualidade". Além disso, a IA sugeriu exemplos específicos para cada seção, como a criação de personas detalhadas para os usuários-alvo e a definição de atributos de qualidade relevantes para o projeto.
  ```

**3. Análise crítica da resposta**
- O que a IA acertou tecnicamente: A IA compreendeu perfeitamente a estrutura do `visao.md` e forneceu exemplos de preenchimento muito relevantes para cada seção, como a criação de 'personas' detalhadas e a definição de atributos de qualidade.
- O que estava incorreto ou incompleto: A resposta inicial continha uma pequena inconsistência nas datas do documento (ano passado), que foi facilmente identificada e corrigida manualmente.
- Riscos identificados (arquitetura, segurança, manutenção, performance): Nenhum risco técnico foi identificado, pois a interação se concentrou na elaboração de documentação e planejamento de alto nível.
- Decisão final e justificativa: Decidi aceitar a grande maioria das sugestões, pois elas estruturaram o documento de forma clara e profissional. As personas sugeridas, em particular, foram fundamentais para aprofundar a compreensão dos usuários-alvo.

**4. Correções e adaptações realizadas**
- Mudanças feitas manualmente: O ajuste das datas para refletir o ano atual e a revisão final do texto para garantir que a linguagem estivesse alinhada com o tom desejado.
- Porque foram necessárias: A correção das datas era essencial para manter a credibilidade do documento, e a revisão final foi importante para garantir que o texto estivesse coeso e adequado ao público-alvo.
- Evidência no repositório (commit ou arquivo): Commit `f89c72f` - docs: adicionado documento de visão do projeto.
- Como validou (teste, execução, revisão de código): Revisão e aprimoramento das sugestões sugeridas e geradas pela IA.
---

#### Sprint 1

**1. Contexto da tarefa**
- Objetivo da tarefa: Preencher o Product Requirements Document (PRD) do projeto e adicionar o projeto quarkus compilando.
- Arquivos / artefatos impactados: docs/prd.md e adição do diretório src/ com o código inicial do projeto Quarkus.

**2. Evidência de prompt**
- Ferramenta: Gemini CodeAssist
- Data: 18/05/2026
- Prompt utilizado:
  ```
  Me ajude a preencher a seção de requisitos funcionais do @prd.md com base no meu documento de visão @visao.md
  ```
- Trecho da resposta aproveitado:
  ```
  Foi utilizado da resposta trechos que forneciam sugestões para a seção de requisitos funcionais do prd.md.
  ```

**3. Análise crítica da resposta**
- O que a IA acertou tecnicamente: A IA conseguiu extrair informações relevantes do `visao.md` e estruturá-las de forma coerente na seção de requisitos funcionais do `prd.md`, criando uma lista clara e organizada de funcionalidades esperadas para o sistema.
- O que estava incorreto ou incompleto: Algumas funcionalidades sugeridas estavam fora do escopo definido no documento de visão.
- Riscos identificados (arquitetura, segurança, manutenção, performance): Certas funcionalidades sugeridas estavam fora do escopo do projeto.
- Decisão final e justificativa: Decidi aceitar as sugestões relacionadas aos requisitos funcionais, pois elas estavam alinhadas com o escopo do projeto, mas rejeitei as sugestões de funcionalidades fora do escopo.

**4. Correções e adaptações realizadas**
- Mudanças feitas manualmente: Remoção de funcionalidades sugeridas que estavam fora do escopo do projeto e revisão geral do documento para garantir que os requisitos fossem claros, completos e alinhados com a visão definida.
- Porque foram necessárias: Para garantir que o documento de requisitos fosse completo e realista, abrangendo as funcionalidades importantes para o projeto.
- Evidência no repositório (commit ou arquivo): Commit `c0844d4` - docs: adicionado documento PRD(Product Requirements Document) do projeto.
- Como validou (teste, execução, revisão de código): Revisão do documento para garantir que os requisitos estivessem completos e alinhados com o escopo definido no documento de visão, além de garantir que as funcionalidades sugeridas fossem relevantes e viáveis para o projeto.
---

#### Sprint 2

**1. Contexto da tarefa**
- Objetivo da tarefa: Revisão completa e refinamento da Phase 3 (Gerenciamento Acadêmico), garantindo conformidade com a Constituição e Especificação Técnica.
- Arquivos / artefatos impactados: `Disciplina.java`, `Topico.java`, `DisciplinaRepository.java`, `TopicoRepository.java`, `DisciplinaService.java`, `TopicoService.java`, `DisciplinaBean.java`, `lista.xhtml` e `DisciplinaServiceTest.java`.

**2. Evidência de prompt**
- Ferramenta: Gemini CLI Agent
- Data: 21/05/2026
- Prompt utilizado:
  ```
  Eu gostaria que fosse feita uma revisão da implementação "T012 [P] [US1] Criar entidade Disciplina..."; "...T014 [US1] Implementar DisciplinaRepository e DisciplinaService"; "...T016 [US1] Criar backing bean DisciplinaBean"; "...T011 [P] [US1] Criar teste de integração..."
  ```
- Trecho da resposta aproveitado:
  Foram aproveitados trechos para a padronização das entidades JPA (inclusão de equals/hashCode e construtores padrão), lógica de persistência idiomática nos repositórios (uso de em.find), adição de campos de suporte a segurança (usuarioId) e a implementação de limpeza de cache L1 (em.clear) para garantir a integridade dos testes de integração.

**3. Análise crítica da resposta**
- O que a IA acertou tecnicamente: Identificou violações da Constituição (falta de `equals/hashCode` e construtores JPA), detectou a ausência do campo de segurança `usuario_id` exigido no modelo de dados, e diagnosticou corretamente uma falha intermitente nos testes de integração causada pelo cache de primeiro nível do Hibernate, sugerindo o uso de `em.clear()`.
- O que estava incorreto ou incompleto: As implementações iniciais das entidades não contemplavam todos os campos do modelo de dados (como o `usuarioId`), exigindo revisões iterativas.
- Riscos identificados: A decisão de manter o `usuarioId` como `Long` com um TODO (em vez de um relacionamento `@ManyToOne`) é um débito técnico necessário enquanto a entidade `Usuario` não existe, mas deve ser monitorado.
- Decisão final e justificativa: Aceitar todas as refatorações propostas, pois garantiram a integridade dos dados e a confiabilidade dos testes automáticos.

**4. Correções e adaptações realizadas**
- Mudanças feitas manualmente: Nenhuma. As correções foram aplicadas via comandos de substituição (replace) após análise e aprovação.
- Por que foram necessárias: Para elevar o código ao padrão de qualidade exigido pelo projeto acadêmico.
- Evidência no repositório (commit ou arquivo): Mudanças em todas as camadas do pacote `br.edu.geradorplanoestudos.model` e `br.edu.geradorplanoestudos.service`.
- Como validou: Compilação via `mvn compile` e execução de testes de integração com sucesso.

---

#### Sprint 3

**1. Contexto da tarefa**
- Objetivo da tarefa: Configuração de Disponibilidade (US2), Algoritmo de Geração de Plano de Estudo via Spaced Repetition (US3) e Geração da Página XHTML referente a visualização do plano de estudo gerado.
- Arquivos / artefatos impactados: `DisponibilidadeTest.java`, `Disponibilidade.java`, `DisponibilidadeDTO.java`, `DisponibilidadeRepository.java`, `DisponibilidadeService.java`, `DisponibilidadeBean.java`, `disponibilidade.xhtml`, `GeradorPlanoServiceTest.java`, `PlanoEstudo.java`, `SessaoEstudo.java`, `StatusSessao.java`, `TipoSessao.java`, `PlanoEstudoDTO.java`, `SessaoEstudoDTO.java`, `PlanoEstudoMapper.java`, `PlanoEstudoRepository.java`, `GeradorPlanoService.java`, `GerarPlanoBean.java`, `VisualizarPlanoBean.java`, `SessaoEstudoService.java`, `SessaoEstudoRepository.java`, `gerar.xhtml`, `visualizar.xhtml`, `styles.css`.

**2. Evidência de prompt**
- Ferramenta: Gemini CLI Agent
- Data: 28/05/2026
- Prompt utilizado:
    ```
  Você é um desenvolvedor sênior operando este repositório através do método spec-kit. Antes de escrever qualquer linha de código, você deve obrigatoriamente seguir esta ordem de leitura para carregar o contexto:
  1. Leia o `constitution.md` localizado em `.specify/memory/constitution.md` e internalize nossas regras arquiteturais globais
  2. Leia o `spec.md`, `plan.md` e `data-model.md` da funcionalidade atual localizada em: `specs/001-gerador-plano-estudo/`.
  3. Leia o arquivo `tasks.md` da mesma pasta para entender o progresso atual.
  4. OBS: Não estamos implementando a Phase 2 do `tasks.md` no momento, desconsidere essa fase.
  Não gere nenhum código ainda. Apenas confirme que leu os documentos e internalizou as regras dizendo: "Contexto e regras globais carregados. Aguardando a próxima tarefa."
  ```
  ```
  Execute a próxima tarefa pendente listada no `tasks.md`.
  Escreva o código necessário garantindo que ele não viole as regras da nossa constituição. Pare a execução assim que terminar esta única tarefa e aguarde minha revisão...
  ```
  
- Trecho da resposta aproveitado:
  O assistente orquestrou em etapas, iniciando com a implementação de um teste de validação TDD e finalizando com a criação de um algoritmo Guloso (*Greedy Approach*) em `GeradorPlanoService` para agendar os tópicos obedecendo aos dias e limites de horas configurados pelo usuário, juntamente da técnica de repetição espaçada.

**3. Análise crítica da resposta**
- O que a IA acertou tecnicamente: Compreensão impecável de TDD (escrevendo testes que forçam falhas primeiro e implementando o código para passar) e estrita obediência ao padrão de camadas exigido na Constituição. Na lógica complexa do motor (`GeradorPlanoService`), a IA converteu horas em minutos e implementou adequadamente o fluxo guloso e mapeamento bidirecional JPA.
- O que estava incorreto ou incompleto: Na classe `DisponibilidadeService`, o filtro na criação da lista para os dias já agendados demandou uma breve explicação do motivo pelo qual uma checagem (para ignorar a si mesmo na atualização) era necessária, mas não havia erro funcional no código.
- Riscos identificados: A abordagem gulosa tem a desvantagem de que sessões poderiam ser empurradas sistematicamente para a data da prova caso o aluno configure uma disponibilidade incompatível com a carga de conteúdo.
- Decisão final e justificativa: As soluções fornecidas pela IA para o núcleo de negócio do sistema foram precisas e mantiveram a qualidade.

**4. Correções e adaptações realizadas**
- Mudanças feitas manualmente: Requisitada uma refatoração no `DisponibilidadeBean.java` para adicionar `validationFailed()` em retornos de exceptions, a fim de impedir que o modal PrimeFaces fechasse indevidamente durante um erro de validação. Além disso, foram guiadas alterações sucessivas na interface de calendário (`p:schedule`) via refinamento de CSS e JPA Repositories (ordenando pela prioridade da tarefa).
- Por que foram necessárias: Garantir uma boa experiência de usuário na UI, evitar corte de texto nos nomes das sessões agendadas, e garantir que a visualização espelhasse uma agenda diária limpa.
- Evidência no repositório: Modificações ao longo dos pacotes `.validation`, `.integration`, `.model`, `.repository`, `.service`, e dos recursos `.presentation`, `visualizar.xhtml`, `style.css`.
- Como validou: Todos os testes `DisponibilidadeTest` e `GeradorPlanoServiceTest` passaram com sucesso, o layout da agenda e navegação validaram as diretrizes estéticas e o Maven foi compilado na totalidade da estrutura.

---

#### Sprint 4

**1. Contexto da tarefa**
- Objetivo da tarefa: Implementação da lógica de conclusão de sessões (US5) e Dashboard de progresso (US6)
- Arquivos / artefatos impactados: `SessaoEstudoService.java`, `VisualizarPlanoBean.java`, `DashboardService.java`, `DashboardBean.java`, `GeradorPlanoService.java`, `index.xhtml`, `visualizar.xhtml`.

**2. Evidência de prompt**
- Ferramenta: Gemini CLI Agent
- Data: 04/06/2026
- Prompt utilizado:
  ```
  Execute a próxima tarefa pendente listada no tasks.md. Escreva o código necessário garantindo que ele não viole as regras da nossa constituição. Pare a execução assim que terminar esta única tarefa e aguarde minha revisão.
  ```

- Trecho da resposta aproveitado:
  Lógica de cálculo de *streak* em `DashboardService`, estrutura do `index.xhtml` do dashboard e estilização da página por meio de CSS.

**3. Análise crítica da resposta**
- O que a IA acertou tecnicamente: A IA manteve a separação de responsabilidades exigida na Constituição, utilizando DTOs para comunicação entre camadas.
- O que estava incorreto ou incompleto: Foram omitidos imports cruciais como `StatusSessao` e `GeradorPlanoService` em alguns arquivos.
- Riscos identificados: Nenhum
- Decisão final e justificativa: Aceitar a implementação e corrigir a falta dos imports nos arquivos.

**4. Correções e adaptações realizadas**
- Mudanças feitas manualmente: Adição manual dos pacotes de importação faltantes e ajuste fino no CSS da página de dashboard para garantir a responsividade dos cartões de indicadores.
- Porque foram necessárias: Para corrigir erros de compilação imediata e garantir a qualidade visual da interface em diferentes resoluções.
- Evidência no repositório (commit ou arquivo): `GeradorPlanoService.java`, `VisualizarPlanoBean.java`, `DashboardBean.java`, `visualizar.xhtml`, `index.xhtml`.
- Como validou (teste, execução, revisão de código): Execução e revisão de código.


### 2.3 Reflexão final sobre o uso de IA

O uso da IA (Gemini CLI) não apenas acelerou o desenvolvimento vertiginosamente, mas garantiu a aplicação coesa de um padrão arquitetural estrito ao longo de todos os artefatos. 
A capacidade do agente de internalizar a Constituição do projeto (`constitution.md`) evitou desvios comuns. Ela foi indispensável ao traduzir os requisitos complexos 
(repetição espaçada e algoritmos de escalonamento) diretamente em código testável de alta qualidade. Houve pouco ou nenhum atrapalho técnico; no entanto, 
exigiu do desenvolvedor uma revisão criteriosa e um direcionamento atômico (tarefa a tarefa) para evitar over-engineering. Aprendi que orquestrar a IA em 
passos incrementais com testes validadores resulta em um software extremamente sólido.

---

## 3. Diário de desenvolvimento por sprint

---

### Sprint 0

**Período:** de 06/05/2026 a 13/05/2026  
**Objetivo da sprint:** Escolher o tema, entender o domínio, escrever o Documento de Visão.

#### 3.1.1 O que foi desenvolvido

- Elaboração do Documento de Visão e entendimento do domínio do projeto escolhido. 
- Análise do documento projetos-sugeridos.md e escolha do tema "Gerador de Planos de Estudo".
- Elaboração da primeira versão do docs/visao.md, definindo o problema, escopo, stakeholders, perfis de usuário e restrições. 
- Utilização do assistente de IA para refinar as seções do Documento de Visão, especialmente na criação de personas detalhadas e na definição de um escopo negativo claro.

#### 3.1.2 Decisões técnicas tomadas

| Decisão                                                                    | Alternativas consideradas                                                            | Justificativa | Risco ou consequência |
|----------------------------------------------------------------------------|--------------------------------------------------------------------------------------|---|-----------------------|
| Escolha do projeto "Gerador de Planos de Estudo"                           | Outros 7 projetos sugeridos, como "Central de Suporte" ou "Plataforma de Flashcards" | Interesse no domínio de educação, complexidade de lógica de negócio (algoritmo de agendamento) além do CRUD e escopo viável para 5 sprints. | A lógica de agendamento e recálculo dinâmico é o núcleo do projeto e apresenta o maior risco técnico, exigindo um bom design na camada de serviço.                      |
| Definir o sistema como multi-usuário desde o início, incluindo segurança. |  Começar como um sistema de usuário único e adicionar segurança depois. |Modelar o relacionamento das entidades com o Usuario desde o início evita refatorações complexas no futuro e alinha o projeto com práticas de mercado. |Aumenta a complexidade inicial, pois exige a criação de entidades de segurança (Usuario) e a configuração do quarkus-elytron-security-jpa antes mesmo da lógica principal. |

#### 3.1.3 Dificuldades encontradas

| Problema | Como foi resolvido                                 |
|----------|----------------------------------------------------|
| Dificuldade em criar perfis de usuário (personas) que fossem distintos e representassem necessidades diferentes.| Sugestões da IA e pesquisa de projetos semelhantes |

#### 3.1.4 O que ficou para a próxima sprint

- Preencher o PRD com base na visão definida.
- Configurar o projeto Quarkus com as dependências necessárias para iniciar a implementação.

### Sprint 1

**Período:** de 13/05/2026 a 20/05/2026  
**Objetivo da sprint:** Detalhar os requisitos no PRD, definir a arquitetura e inicializar o projeto Quarkus.

#### 3.1.1 O que foi desenvolvido

- Elaboração completa do `docs/prd.md`, incluindo a definição detalhada das personas, requisitos funcionais (RFs), requisitos não funcionais (RNFs) e o modelo de dados inicial.
- Criação do projeto Maven/Quarkus (`geradorplanoestudos`) com a estrutura de pacotes e configuração do `pom.xml`, incluindo as dependências para JSF (MyFaces), PrimeFaces, JPA e Segurança.
- Definição do Diagrama de Entidade-Relacionamento.

#### 3.1.2 Decisões técnicas tomadas

| Decisão | Alternativas consideradas | Justificativa | Risco ou consequência |
|---|---|---|---|
| Modelar a relação entre `PlanoEstudo` e `Disciplina` como Muitos-para-Muitos (N-N). | Relação 1-N (um plano por disciplina). | Permite que um único plano (ex: "Semestre 2024.1") englobe múltiplas disciplinas, que é o caso de uso principal. A alternativa 1-N limitaria o sistema e forçaria o usuário a gerenciar múltiplos planos independentes, perdendo a inteligência de agendamento unificado. | A implementação da tabela associativa é um pouco mais complexa, mas o benefício na flexibilidade do sistema é muito maior. |
| Unificar `SessaoEstudo` e `SessaoRevisao` em uma única entidade `SessaoEstudo` com um campo booleano `isRevisao`. | Manter duas entidades separadas com a mesma estrutura. | Evita redundância de dados, simplifica as consultas (um `SELECT` em vez de dois) e torna a camada de serviço mais limpa e fácil de manter, alinhado com as boas práticas de modelagem. | Nenhum risco significativo. É uma prática de modelagem de dados padrão e recomendada. |
#### 3.1.3 Dificuldades encontradas

| Problema | Como foi resolvido |
|---|---|
| Erros de `BUILD FAILURE` ao tentar adicionar extensões do Quarkus (`mvn quarkus:add-extension`). | A análise do `pom.xml` revelou que as versões do Quarkus, plugins e dependências estavam incorretas (erros de digitação/versões inexistentes). A solução foi corrigir todas as versões para um conjunto estável e compatível, o que resolveu os erros de build. |
| Dificuldade em modelar a disponibilidade de horários do usuário. | Após análise, foi criada a entidade `Disponibilidade` para armazenar as horas disponíveis por dia da semana, separando essa configuração do `PlanoEstudo` para maior flexibilidade e reutilização. |

#### 3.1.4 O que ficou para a próxima sprint

- Desenvolvimento dos requisitos funcionais relacionados ao Gerenciamento Acadêmico (US1 e US2), incluindo a implementação das entidades, repositórios, serviços e testes de integração para as disciplinas.

---

### Sprint 2

**Período:** de 20/05/2026 a 27/05/2026  
**Objetivo da sprint:** Implementação do Gerenciamento Acadêmico (US1 e US2).

#### 3.2.1 O que foi desenvolvido

- Implementação das entidades `Disciplina`, `Topico`.
- Desenvolvimento dos Repositórios e Serviços com MapStruct para conversão de DTOs.
- Criação do `DisciplinaBean` e página `lista.xhtml` para gestão de conteúdos.
- Implementação e correção de testes de integração para o fluxo de disciplinas.

#### 3.2.2 Decisões técnicas tomadas

| Decisão | Alternativas consideradas | Justificativa | Risco ou consequência |
|---|---|---|---|
| Inclusão de `usuarioId` (Long) nas entidades | Aguardar a Phase 2 | Necessário para garantir que a estrutura de dados já suporte o RBAC futuro | Refatoração para `@ManyToOne` será necessária depois |
| Uso de `em.clear()` nos testes | `em.flush()` apenas | O flush sincroniza com o banco, mas o clear garante que o `buscarPorId` ignore o cache L1 | Testes um pouco mais lentos, mas muito mais confiáveis |

#### 3.2.3 Dificuldades encontradas

| Problema | Como foi resolvido |
|---|---|
| Teste de integração retornando objeto deletado | Identificado cache do EntityManager (L1); resolvido chamando `em.clear()` após exclusões nos testes |
| Construtores JPA ausentes em entidades com construtores customizados | Adicionados construtores `protected` sem argumentos para satisfazer o Hibernate |

#### 3.2.4 O que ficou para a próxima sprint

- Configuração e geração automática do plano de estudos (US3).

---

### Sprint 3

**Período:** de 27/05/2026 a 03/06/2026  
**Objetivo da sprint:** Implementação da Configuração de Disponibilidade (US2), Motor de Geração do Plano (US3) e Criação da Página XHTML para visualização do plano de estudos gerado.

#### 3.3.1 O que foi desenvolvido

- Implementação da entidade, repositório e serviços para `Disponibilidade`.
- Criação da interface gráfica (JSF/PrimeFaces) para cadastro da disponibilidade de dias e horas da semana do usuário.
- Escrita de testes de validação via TDD garantindo que cada usuário só pudesse ter um registro por dia da semana.
- Implementação das entidades principais de agendamento: `PlanoEstudo` e `SessaoEstudo`.
- Desenvolvimento do algoritmo do motor core `GeradorPlanoService`, que consome os dados de disponibilidade, as datas limites das disciplinas e os tópicos para gerar e persistir sessões de estudo baseadas em técnicas de "Spaced Repetition" utilizando a abordagem gulosa (Greedy Approach).
- Realização de testes de integração sobre o algoritmo para validação cronológica correta das janelas D+1, D+7, D+15 e D+30.
- Implementação da visualização e navegação do plano gerado (`visualizar.xhtml`), integrando o componente `p:schedule` do PrimeFaces para prover uma interface rica de calendário. Sessões de estudo foram configuradas como eventos de dia inteiro e ordenadas pela prioridade dos tópicos.

#### 3.3.2 Decisões técnicas tomadas

| Decisão | Alternativas consideradas | Justificativa | Risco ou consequência |
|---|---|---|---|
| Algoritmo com abordagem Gulosa (Greedy Approach). | Algoritmos Genéticos ou Constraint Programming. | O projeto visa validar os padrões Jakarta EE. Um solver matemático exigiria bibliotecas de terceiros complexas. A abordagem gulosa é iterativa, atende bem a necessidade e é performática em pequenos volumes de dados. | Se os tópicos ou disciplinas tiverem limites inviáveis de dias ou horas, o agendamento os "comprime" no dia da prova, podendo estourar o limite de tempo ideal. |
| Uso de Enumeração (`DayOfWeek` do java.time) em Disponibilidade. | Criar Enumeração customizada ou Int. | O Java 8+ já traz nativamente as enumerações de tempo, reduzindo o esforço na conversão em cálculos no algoritmo. | Requer um método Helper adicional no Bean para traduzir o DayOfWeek para exibição na UI. |

#### 3.3.3 Dificuldades encontradas

| Problema | Como foi resolvido |
|---|---|
| A checagem de "dias da semana únicos" barrava o usuário ao editar a própria disponibilidade. | Modificação no filtro do algoritmo do Service para não validar a colisão de nomes contra o próprio ID que está sendo modificado na base. |
| O modal de edição no PrimeFaces fechava mesmo ao ocorrer um erro de validação (IllegalArgumentException). | Refatoração no catch da exception no `DisponibilidadeBean` forçando uma chamada nativa `FacesContext.getCurrentInstance().validationFailed()` ao JSF. |
| A visualização original em tabela não era intuitiva para um cronograma temporal. A adoção do `p:schedule` expôs conflitos visuais: textos sendo cortados no Grid e exibição irrelevante de horas, confundindo a interface focada em duração. | Modificações no `visualizar.xhtml` (alterando o modo de visualização para "Day Grids" ao invés de grades temporais) associadas à inserção de regras CSS globais estritas no `style.css` garantindo o *word-wrap* dos eventos do calendário. |

#### 3.3.4 O que ficou para a próxima sprint

- Desenvolvimento do dashboard e evolução de progresso de um plano de estudo.

---

### Sprint 4

**Período:** de 03/06/2026 a 10/06/2026  
**Objetivo da sprint:** Conclusão de sessões de estudo (US5) e Dashboard de progresso (US6).

#### 3.4.1 O que foi desenvolvido

- Implementação da lógica de conclusão de sessões de estudo com persistência de status e integração AJAX no calendário.
- Desenvolvimento do `DashboardService` para cálculo de progresso por plano e sistema de *streak* baseado em frequência de estudos.
- Criação da página inicial (`index.xhtml`) com indicadores de desempenho e lista de tarefas pendentes para o dia atual.

#### 3.4.2 Decisões técnicas tomadas

| Decisão | Alternativas consideradas | Justificativa | Risco ou consequência |
|---|---|---|---|
| Cálculo dinâmico de *streak* via SQL. | Incrementar contador no perfil do usuário. | Garante integridade e auditabilidade dos dados, refletindo sempre o estado real do banco de dados em vez de depender de uma variável volátil. | Exige índices eficientes na coluna de data para manter a performance do dashboard. |

#### 3.4.3 Dificuldades encontradas

| Problema | Como foi resolvido |
|----------|--------------------|
| Falta de imports automáticos em trechos de código gerados por IA. | Inserção manual dos pacotes necessários após análise das mensagens de erro do compilador. |

#### 3.4.4 O que ficou para a próxima sprint

- Polimento final de interface, revisão de conformidade arquitetural estrita e gravação do vídeo.


## 4. Arquitetura — decisões e evolução

### 4.1 Estrutura de pacotes adotada

O sistema foi estruturado seguindo um mapeamento restrito em 4 camadas, isolando a regra de negócios (`.service`) dos adaptadores web (`.presentation`) e dados (`.repository`), comunicando-se sempre por meio de DTOs imutáveis via Records, acoplados a MapStruct.

### 4.2 Decisões que desviaram do padrão de aula

Nenhum desvio foi adotado até o momento. A arquitetura exigida através do `constitution.md` mantém conformidade estrita aos princípios discutidos de injeção de dependência via CDI, ciclo de vida de beans com anotações e escopo persistente restrito ao controle do JPA Hibernate.

---

## 5. Resposta ao RFC

> **Preencha esta seção quando o professor publicar o arquivo `docs/rfc-001.md`.** Registre aqui sua experiência com a mudança de requisito antes de commitar qualquer código novo.

### 5.1 Análise de impacto (antes do código)

| Aspecto | Descrição |
|---|---|
| **O que o RFC pede** | |
| **Camadas afetadas** | |
| **Entidades / tabelas impactadas** | |
| **Esforço estimado** | |
| **Decisão** | _(aceitar integralmente / aceitar parcialmente / recusar — com justificativa)_ |

### 5.2 Estratégia de implementação

> Como você vai absorver a mudança sem comprometer o que já funciona?

- 
- 

### 5.3 Reflexão após a implementação

> O que o PRD ou a arquitetura original facilitou ou dificultou a absorção da mudança?

-
-



---

## 6. Reflexão final

### 6.1 O que funcionou bem

> O que você faria da mesma forma se recomeçasse o projeto?

- 
- 

### 6.2 O que faria diferente

> Quais decisões técnicas ou de processo você mudaria?

- 
- 

### 6.3 Principais aprendizados

> Quais conceitos, ferramentas ou práticas você não dominava antes e agora se sente confortável usando?

- 
- 

### 6.4 Avaliação do próprio projeto

> De 1 a 10, como você avalia o resultado final do seu projeto? Justifique.

**Nota:** ___/10

**Justificativa:**

---

## 7. Vídeo de apresentação

| Campo | Valor |
|---|---|
| **Link do vídeo** | |
| **Duração** | _(deve ser entre 8 e 10 minutos)_ |
| **Plataforma** | _(YouTube, Google Drive, etc.)_ |
| **Data de publicação** | |

### 7.1 Roteiro do vídeo

> Descreva brevemente o que foi coberto no vídeo, seguindo a estrutura recomendada.

| Parte | Conteúdo | Tempo aproximado |
|---|---|---|
| Introdução | Apresentação do problema e da solução | ~1 min |
| Demonstração | Navegação pelo sistema em funcionamento | ~5 min |
| Arquitetura | Explicação da estrutura do código | ~2 min |
| Reflexão | Aprendizados e dificuldades | ~2 min |

---

## 8. Histórico de revisões do documento

| Versão | Data  | Descrição                       |
|--------|-------|---------------------------------|
| 0.1    | 06/05 | Criação do documento (Sprint 0) |
| 0.2    | 13/05 | Criação do documento (Sprint 1) |
| 0.3    | 20/05 | Atualizado após Sprint 2        |
| 0.4    | 29/05 | Atualizado após Sprint 3        |
| 0.5    | 08/06 | Atualizado após Sprint 4        |
| 1.0    |       | Versão final                    |
