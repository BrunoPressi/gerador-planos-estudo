# Implementation Plan: Gerador de Planos de Estudo (MVP)

**Branch**: `main` | **Date**: 21/05/2026 | **Spec**: [specs/001-gerador-plano-estudo/spec.md](specs/001-gerador-plano-estudo/spec.md)

## Summary

O sistema automatiza a geração de cronogramas de estudo personalizados utilizando a técnica de Spaced Repetition (Repetição Espaçada) nas janelas D+1, D+7, D+15 e D+30. O projeto utiliza Jakarta EE 10 com Quarkus, apresentando uma interface rica em JSF/PrimeFaces e persistência robusta em PostgreSQL via JPA/Hibernate. A arquitetura segue rigorosamente o modelo em quatro camadas (Presentation, Service, Repository, Entity) e incorpora segurança via RBAC.

## Technical Context

**Language/Version**: Java 21 (Maven 3.9.16)

**Primary Dependencies**: Jakarta EE 10 (Quarkus 3.35.3), JSF 4.1 (MyFaces 4.1.3), PrimeFaces 15, Hibernate ORM, CDI 4.1, MapStruct 1.1.0

**Storage**: PostgreSQL 18.3 (JPA/Hibernate)

**Testing**: JUnit 5, Quarkus Integration Tests (Failsafe)

**Target Platform**: Docker / JVM / Native (Quarkus)

**Project Type**: Web Application (JSF + Quarkus)

**Performance Goals**: Geração de plano < 5s, carregamento de dashboard < 2s

**Constraints**: Arquitetura em 4 camadas, RBAC obrigatório, janelas de revisão fixas (D+1, 7, 15, 30), filtragem de dados por usuário

**Scale/Scope**: MVP focado em CRUD de disciplinas/tópicos, configuração de disponibilidade e motor de geração de cronograma

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Rule | Status | Notes |
|------|--------|-------|
| Arquitetura em 4 Camadas | ✅ | Estrutura br.edu.geradorplanoestudos.[presentation,service,repository,entity] |
| Segurança (RBAC) | ⚠️ | PRD sugere usuário único, mas Constituição exige RBAC. Será implementado com um usuário mockado inicial, mas seguindo a arquitetura de segurança. |
| Testes de Integração | ✅ | Obrigatórios para a lógica de geração de plano e serviços |
| Documentação Contínua | ✅ | Diário técnico em docs/relatorio.md e log de IA |
| Pureza de Stack | ✅ | Jakarta EE / JSF / JPA / PostgreSQL via Quarkus |

## Project Structure

### Documentation (this feature)

```text
specs/001-gerador-plano-estudo/
├── plan.md              # This file
├── research.md          # Phase 0 output
├── data-model.md        # Phase 1 output
├── quickstart.md        # Phase 1 output
├── contracts/           # Phase 1 output (N/A for internal UI)
└── tasks.md             # Phase 2 output
```

### Source Code (repository root)

```text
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

**Structure Decision**: Utilizada a arquitetura em camadas definida na Constituição, adaptada para o pacote base `br.edu.geradorplanoestudos`.

## Complexity Tracking

| Violation | Why Needed | Simpler Alternative Rejected Because |
|-----------|------------|-------------------------------------|
| N/A | N/A | N/A |
