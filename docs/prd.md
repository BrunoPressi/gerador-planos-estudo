# PRD — Product Requirements Document

---

## Identificação

| Campo | Valor                       |
|---|-----------------------------|
| **Nome do projeto** | Gerador de Planos de Estudo |
| **Aluno** | Bruno Pressi                |
| **Versão do documento** | 1.5                         |
| **Data de criação** | 14/05/2026                  |
| **Última atualização** | 11/06/2026                  |
| **Documento de Visão (ref.)** | `docs/visao.md`             |

---

## 1. Objetivo do produto

O Gerador de Planos de Estudo gera e organiza automaticamente cronogramas de estudo com base em
critérios e disponibilidade definidas por alunos, professores e estudantes autodidatas a fim de
eliminar o alto tempo gasto criando e organizando manualmente planos de estudos.

---

## 2. Personas

### Persona 1 — _(João, 19 anos, estudante de Engenharia de Software)_

- **Contexto: João é um estudante de Engenharia de Software que cursa várias disciplinas simultaneamente. Ele tem uma rotina agitada, com aulas, trabalhos e atividades extracurriculares**
- **Objetivo principal no sistema: Criar planos de estudo para suas disciplinas**
- **Maior frustração atual (sem o sistema): Dificuldade, falta de organização e tempo para criar manualmente seus planos de estudo**
- **Critério de sucesso: Auxiliar João na criação do seu cronograma de estudos e no aumento de sua produtividade**

### Persona 2 — _(Maria, 28 anos, estudante de concurso público)_

- **Contexto: Maria decidiu estudar para um concurso público de alta concorrência e com edital bastante extenso. Ela não trabalha e pode se dedicar integralmente aos estudos.**
- **Objetivo principal no sistema: Criar um cronograma de estudos para cobrir todo o edital antes da data da prova, com revisões periódicas.**
- **Maior frustração atual (sem o sistema): Não tem ideia por onde começar organizar um plano de estudos para um edital tão extenso**
- **Critério de sucesso: Organizar um cronograma de estudos correto, dinâmico e com revisões periódicas para facilitar a jornada de estudos de Maria.**

### Persona 3 — _(Carlos, 42 anos, autodidata em transição de carreira)_

- **Contexto: Carlos trabalha em uma área administrativa e deseja migrar para a área de tecnologia como Analista e Dados, ele se inscreveu em várias plataformas de cursos online de precisa de um plano para organizar o vasto conteúdo.**
- **Objetivo principal no sistema: Criar um roteiro de aprendizado de longo prazo em direção a seu objetivo de carreira.**
- **Maior frustração atual (sem o sistema): Concilia trabalho com estudos e tem pouca disponibilidade de horários para gastar com o planejamento de seu cronograma de estudos.**
- **Critérios de sucesso: Auxiliar Carlos em sua transição de carreira e fazer com que ele consiga um cronograma de estudos de longo prazo e com revisões periódicas para não esquecer o conteúdo estudado.**

### Persona 4 — _(Ana, 30 anos, Administradora do Sistema)_

- **Contexto: Ana é a desenvolvedora e mantenedora do sistema. Ela precisa de acesso para monitorar a saúde da aplicação e gerenciar dados em casos excepcionais (ex: um usuário que perdeu acesso à sua conta).**
- **Objetivo principal no sistema: Garantir o bom funcionamento do sistema e ter uma visão geral de uso.**
- **Maior frustração atual (sem o sistema): Falta de ferramentas para monitorar a aplicação e gerenciar usuários em um ambiente de produção.**
- **Critérios de sucesso: Ter acesso a uma área administrativa que permita visualizar estatísticas de uso e gerenciar contas de usuários sem violar a privacidade dos dados de planejamento.**

---

## 3. Requisitos funcionais

### 3.1 Gerenciamento de Acesso

| ID     | Descrição                                                                          | Prioridade | Personas      |
|--------|--------------------------------------------------------------------------------------|------------|---------------|
| RF-001 | O usuário deve poder se registrar no sistema fornecendo nome, e-mail e senha.        | Baixa      | Todas         |
| RF-002 | O sistema deve permitir que um usuário registrado faça login (autenticação).         | Baixa      | Todas         |
| RF-003 | O sistema deve garantir que um usuário com a role 'USER' só possa acessar seus próprios dados. | Baixa      | Todas         |
| RF-004 | Um usuário com a role 'ADMIN' deve poder visualizar uma lista de todos os usuários cadastrados. | Baixa      | Ana           |

### 3.2 Gerenciamento Acadêmico

| ID     | Descrição                                                                          | Prioridade | Personas      |
|--------|--------------------------------------------------------------------------------------|------------|---------------|
| RF-005 | O usuário deve poder criar, visualizar, editar e excluir suas disciplinas.           | Alta       | Todas         |
| RF-006 | O usuário deve poder criar, visualizar, editar e excluir tópicos de estudo para cada disciplina. | Alta       | Todas         |

### 3.3 Configuração, Geração e Visualização do Plano

| ID     | Descrição                                                                                            | Prioridade | Personas      |
|--------|------------------------------------------------------------------------------------------------------|------------|---------------|
| RF-007 | O usuário deve poder configurar sua disponibilidade de horas de estudo para cada dia da semana. | Alta       | Todas         |
| RF-008 | O sistema deve gerar um plano de estudos distribuindo os tópicos nos dias e horários disponíveis até a data da prova. | Alta       | Todas         |
| RF-009 | O sistema deve incluir sessões de revisão para tópicos já estudados em seu algoritmo de geração.     | Alta       | Todas         |
| RF-010 | O usuário deve poder visualizar o plano de estudos gerado, com as sessões do dia e dos dias seguintes. | Alta       | Todas         |

### 3.4 Acompanhamento de Progresso e Dashboard

| ID     | Descrição                                                                                                                                                                                             | Prioridade | Personas      |
|--------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|------------|---------------|
| RF-011 | O usuário deve poder marcar uma sessão de estudo como "concluída".                                                                                                                                    | Alta       | Todas         |
| RF-012 | O sistema deve recalcular o plano dinamicamente caso o usuário atrase uma ou mais sessões, classificando sessões que não foram possíveis alocar defido a falta de disponibilidade como 'SEM_ALOCACAO' | Alta       | Todas         |
| RF-013 | O sistema deve apresentar um dashboard com as sessões de estudo agendadas para o dia.                                                                                                                 | Alta       | Todas         |
| RF-014 | O dashboard deve exibir o percentual de conclusão para cada disciplina.                                                                                                                               | Média      | Todas         |
| RF-015 | O dashboard deve exibir a contagem de dias de estudo consecutivos (streak).                                                                                                                           | Média      | Todas         |

---

## 4. Requisitos não funcionais

| ID | Categoria | Descrição | Critério de aceitação |
|---|---|---|---|
| RNF-001 | Desempenho | A geração do plano de estudos deve ser concluída em tempo hábil. | A geração de um plano para 10 disciplinas com 20 tópicos cada deve levar menos de 5 segundos. |
| RNF-002 | Segurança | Os dados de cada usuário devem ser isolados. Apenas o usuário autenticado pode acessar seus próprios dados. Senhas devem ser armazenadas de forma segura. | - Testes de API devem falhar com status 403 (Forbidden) ao tentar acessar recursos de outro usuário. <br>- As senhas no banco de dados devem estar em formato hash (ex: bcrypt). |
| RNF-003 | Usabilidade | O fluxo de cadastro de disciplinas e tópicos deve ser intuitivo, minimizando o número de cliques. | Um novo usuário deve ser capaz de cadastrar 3 disciplinas e gerar seu primeiro plano em menos de 10 minutos sem precisar de um tutorial. |
| RNF-004 | Manutenibilidade | O código deve seguir a arquitetura em camadas e ter nomes claros para classes e métodos. | O código deve ser organizado nos pacotes definidos na arquitetura. A complexidade ciclomática dos métodos de serviço deve ser mantida baixa. |

---

## 5. Regras de negócio

| ID     | Regra                                                                                                                                                                         |
|--------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| RN-001 | Cada e-mail pode ser usado para registrar apenas uma conta de usuário.                                                                                                        |
| RN-002 | Um usuário com a role 'USER' não pode visualizar, editar ou excluir dados de outros usuários.                                                                                 |
| RN-003 | A lógica de revisão espaçada deve agendar a primeira revisão de um tópico em D+1, a segunda em D+7, a terceira em D+15 e a quarta em D+30, onde D é o dia do estudo original. |
---

## 6. Modelo de dados

### 6.1 Diagrama ER

```mermaid
erDiagram
  Usuario {
    long id PK
    string nome
    string email
    string role
    string senha_hash
    timestamp criado_em
    timestamp atualizado_em
  }
  PlanoEstudo {
    long id PK
    long usuario_id FK
    string nome
    timestamp data_inicio
    integer porcentagem_conclusao
    timestamp criado_em
    timestamp atualizado_em
  }
  Disponibilidade {
    long id PK
    long usuario_id FK
    enum dia_semana
    double horas_disponiveis
  }
  Disciplina {
    long id PK
    long usuario_id FK
    string nome
    timestamp data_prova
    string professor
    integer creditos
    string curso
    timestamp criado_em
    timestamp atualizado_em
  }
  Topico {
    long id PK
    long disciplina_id FK
    string nome
    string descricao
    timestamp criado_em
    timestamp atualizado_em
  }
  SessaoEstudo {
    long id PK
    long topico_id FK
    long plano_estudo_id FK
    timestamp data_inicio
    timestamp data_fim
    boolean is_concluido
    boolean is_atrasada
    boolean is_revisao
  }
  Usuario ||--o{ Disciplina : "cadastra"
  Usuario ||--o{ Disponibilidade : "define"
  Usuario ||--o{ PlanoEstudo : "cria"
  PlanoEstudo }o--o{ Disciplina : "inclui"
  Disciplina ||--o{ Topico : "possui"
  Topico ||--o{ SessaoEstudo : "agendado_em"
  PlanoEstudo ||--|{ SessaoEstudo : "contém"
```

### 6.2 Descrição das entidades

| Entidade   | Responsabilidade                                                                      | Principais atributos                                             |
|------------|---------------------------------------------------------------------------------------|------------------------------------------------------------------|
| Usuario    | Representar um usuario no sistema                                                     | nome, email, senha e role                                        |
| Disciplina | Representar uma disciplina no sistema, com sua data de avaliação final.               | nome, data_prova, professor, créditos, curso                     |
| Topico      | Representar um tópico de estudo para uma disciplina                                   | nome e descrição                                                 |
| PlanoEstudo | Representar uma "campanha" de estudos que agrupa uma ou mais disciplinas.             | nome, data_inicio, porcentagem_conclusao, dias_horas_disponiveis |
| SessaoEstudo | Representar uma sessão de estudo agendada para um tópico dentro de um plano de estudo | data_inicio, data_fim, is_concluido, is_atrasada e is_revisao    |
 | Disponibilidade | Representar a disponibilidade de um usuário para estudos em cada dia da semana. | dia_semana e horas_disponiveis |
---

## 7. Arquitetura da solução

### 7.1 Visão em camadas

```mermaid
flowchart TD
  A["🖥️ Apresentação\nJSF / XHTML + Managed Beans (CDI)"]
  B["⚙️ Serviço\nServices CDI (@ApplicationScoped)"]
  C["🗄️ Repositório\nRepositories JPA (EntityManager)"]
  D["📦 Domínio\nEntities JPA (@Entity)"]
  E["🐘 Banco de Dados\nPostgreSQL"]
  A --> B --> C --> D --> E
```

### 7.2 Estrutura de pacotes

```
src/main/
├── java/
│   └── br/edu/<geradorplanoestudos>/
│       ├── model/
│           └── entity/    # Entidades JPA (@Entity)
│           └── dto/       # Data Transfer Objects
│           └── mapper/    # MapStruct
│       ├── repository/    # Repositórios (acesso a dados)
│       ├── service/       # Regras de negócio (CDI)
│       ├── presentation/  # Managed Beans (JSF)
│       ├── util/          # Métodos utilitários
│       ├── security/      # Configuração de segurança (Elytron/RBAC)
├── resources/
│   └── META-INF/
│       └── resources/
│           └── css/        # Arquivos CSS
│           └── pages/      # Arquivos XHTML
│           └── templates/  # Templates JSF (ex: layout comum)
│       └── persistence.xml
│       └── web.xml 
│       └── beans.xml
│   └── application.properties.example # Exemplo de configuração para o banco de dados, primefaces e segurança

src/test/
├── java/
│   └── br/edu/<geradorplanoestudos>/
│       ├── integration/     # Testes de fluxo completo
│       └── validation/      # Testes de regras de negócio
```

### 7.3 Tecnologias e versões

| Tecnologia      | Versão  | Papel                               |
|-----------------|---------|-------------------------------------|
| Quarkus         | 3.35.3  | Servidor / runtime                  |
| Jakarta EE      | 10      | Plataforma                          |
| JSF / Faces     | 4.15.15 | Camada de visão (via MyFaces 4.1.3) |
| JPA + Hibernate | 7.1     | Persistência                        |
| CDI             | 4.1     | Injeção de dependência              |
| Mapstruct       | 1.1.0   | Mapeamento de DTOs                  |
| PostgreSQL      | 18.3    | Banco de dados                      |
| Maven           | 3.9.16  | Build                               |

---

## 8. Planejamento de sprints

| Sprint   | Tema                                                               | Requisitos previstos                   | Entregáveis                      |
|----------|--------------------------------------------------------------------|----------------------------------------|----------------------------------|
| Sprint 0 | Escolher o tema, entender o domínio, escrever o Documento de Visão | Nenhum                                 | docs/visao.md                    |
| Sprint 1 | Escrever o PRD, definir arquitetura, inicializar o projeto Maven   | Nenhum                                 | docs/prd.md + projeto compilando |
| Sprint 2 | Gerenciamento Acadêmico                                            | RF-005 e RF-006                        | Checkpoint - código commitado    |
| Sprint 3 | Configuração, Geração e Visualização do Plano                      | RF-007, RF-008, RF-009 e RF-010        | Checkpoint - código commitado    |
| Sprint 4 | Acompanhamento de Progresso e Dashboard                            | RF-011, RF-012, RF-013, RF-014, RF-015 | Checkpoint - código commitado    |
| Sprint 5 | Finalizar o sistema, completar o relatório, gravar o vídeo         | RFC-001                                | Entrega final completa           |

---

## 9. Critérios de aceite (MVP)

- [X] O usuário deve ser capaz de criar um plano de estudos para uma ou mais disciplinas com pelo menos 3 tópicos e uma data de prova definida, e visualizar o cronograma gerado.
- [X] O usuário deve ser capaz de atualizar o status de conclusão de uma sessão de estudo.
- [X] O usuário deve ser capaz de visualizar o progresso de um plano de estudos.
- [X] O usuário deve ser capaz de acessar o dashboard para acompanhar seu progresso e visualizar seus demais planos de estudos.

---

## 10. Fora do escopo (explícito)

- A seção de gerenciamento de acesso (cadastro, login e roles) inicialmente não será implementada, o sistema terá um usuário pré-configurado para fins de demonstração.

---

## 11. Histórico de revisões

| Versão | Data       | Descrição                                          |
|--------|------------|----------------------------------------------------|
| 1.0    | 18/05/2026 | Versão inicial                                     |
| 1.1    | 20/05/2026 | Atualização da estrutura de pacotes                |
| 1.2    | 20/05/2026 | Atualização do planejamento de sprints             |
| 1.3    | 21/05/2026 | Atualização do diagrama ER                         |
| 1.4    | 22/05/2026 | Atualização da estrutura de pacotes                |
| 1.5    | 11/06/2026 | Atualização do planejamento de sprints e do RF-012 |


