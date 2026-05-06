# PRD — Product Requirements Document

> **Instruções:** Este documento detalha os requisitos do sistema definido no Documento de Visão. Deve ser entregue ao final da **Sprint 1** e atualizado conforme o projeto evolui. Remova os blocos `> instrução` após preenchê-los.

---

## Identificação

| Campo | Valor |
|---|---|
| **Nome do projeto** | |
| **Aluno** | |
| **Versão do documento** | 1.0 |
| **Data de criação** | |
| **Última atualização** | |
| **Documento de Visão (ref.)** | `docs/visao.md` |

---

## 1. Objetivo do produto

> Em no máximo 4 linhas, descreva o que o produto faz, para quem e qual problema resolve. Deve ser consistente com a seção 2.1 do Documento de Visão.

---

## 2. Personas

> Transforme os perfis de usuário da Visão em personas com mais detalhe. Ao menos 2.

### Persona 1 — _(nome fictício)_

> _(ex: Ana, 34 anos, coordenadora de eventos)_

- **Contexto:** 
- **Objetivo principal no sistema:** 
- **Maior frustração atual (sem o sistema):** 
- **Critério de sucesso:** 

### Persona 2 — _(nome fictício)_

- **Contexto:** 
- **Objetivo principal no sistema:** 
- **Maior frustração atual (sem o sistema):** 
- **Critério de sucesso:** 

---

## 3. Requisitos funcionais

> Liste todos os requisitos funcionais organizados por módulo/épico. Use o identificador RF-XXX. Prioridade: **Alta** (MVP), **Média** (importante mas não bloqueia), **Baixa** (desejável).

### 3.1 _(Nome do módulo, ex: Autenticação)_

| ID | Descrição | Prioridade | Persona |
|---|---|---|---|
| RF-001 | | Alta | |
| RF-002 | | | |

### 3.2 _(Nome do módulo)_

| ID | Descrição | Prioridade | Persona |
|---|---|---|---|
| RF-010 | | | |
| RF-011 | | | |

### 3.3 _(Nome do módulo)_

| ID | Descrição | Prioridade | Persona |
|---|---|---|---|
| RF-020 | | | |

> Adicione quantos módulos forem necessários. Renomeie os números conforme o projeto.

---

## 4. Requisitos não funcionais

| ID | Categoria | Descrição | Critério de aceitação |
|---|---|---|---|
| RNF-001 | Desempenho | | |
| RNF-002 | Segurança | | |
| RNF-003 | Usabilidade | | |
| RNF-004 | Manutenibilidade | | |
| RNF-005 | _(outro)_ | | |

---

## 5. Regras de negócio

> Liste as regras que governam o comportamento do sistema. Regras de negócio são diferentes de requisitos — elas descrevem restrições e políticas do domínio.

| ID | Regra |
|---|---|
| RN-001 | _(ex: Um cliente só pode ter uma reserva ativa por vez.)_ |
| RN-002 | |
| RN-003 | |

---

## 6. Modelo de dados

> Descreva as principais entidades do sistema, seus atributos e relacionamentos. Use texto e/ou diagrama ER em Mermaid.

### 6.1 Diagrama ER

```mermaid
erDiagram
  ENTIDADE_A {
    uuid id PK
    string nome
    timestamp criado_em
  }
  ENTIDADE_B {
    uuid id PK
    uuid entidade_a_id FK
    string descricao
  }
  ENTIDADE_A ||--o{ ENTIDADE_B : "possui"
```

> Substitua pelas entidades reais do seu domínio.

### 6.2 Descrição das entidades

| Entidade | Responsabilidade | Principais atributos |
|---|---|---|
| | | |
| | | |

---

## 7. Arquitetura da solução

### 7.1 Visão em camadas

> Descreva como o projeto está organizado em camadas. Adapte se usar arquitetura diferente (justifique no Relatório Técnico).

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

> Descreva a organização de pacotes do projeto Maven.

```
src/main/
├── java/
│   └── br/edu/<projeto>/
│       ├── entity/        # Entidades JPA
│       ├── repository/    # Repositórios (acesso a dados)
│       ├── service/       # Regras de negócio (CDI)
│       ├── controller/    # Managed Beans (JSF)
│       └── rest/          # Endpoints REST (opcional)
├── resources/
│   └── META-INF/
│       └── persistence.xml
└── webapp/
    ├── WEB-INF/
    └── pages/             # Arquivos XHTML
```

### 7.3 Tecnologias e versões

| Tecnologia | Versão | Papel |
|---|---|---|
| Quarkus | | Servidor / runtime |
| Jakarta EE | | Plataforma |
| JSF / Faces | | Camada de visão |
| JPA + Hibernate | | Persistência |
| CDI | | Injeção de dependência |
| PostgreSQL | | Banco de dados |
| Maven | | Build |

---

## 8. Planejamento de sprints

> Distribua os requisitos funcionais entre as 5 sprints de desenvolvimento. Atualize esta seção conforme o projeto avança.

| Sprint | Tema | Requisitos previstos | Entregáveis |
|---|---|---|---|
| Sprint 1 | | | |
| Sprint 2 | | | |
| Sprint 3 | | | |
| Sprint 4 | | | |
| Sprint 5 | | |  |

---

## 9. Critérios de aceite (MVP)

> Quais são as condições mínimas para considerar o projeto concluído? Liste os cenários principais.

- [ ] 
- [ ] 
- [ ] 
- [ ] 

---

## 10. Fora do escopo (explícito)

> Liste o que foi deliberadamente excluído para manter o escopo viável dentro do prazo.

- 
- 

---

## 11. Histórico de revisões

| Versão | Data | Descrição |
|---|---|---|
| 1.0 | | Versão inicial |
| | | |
