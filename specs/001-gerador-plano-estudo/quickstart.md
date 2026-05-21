# Quickstart: Gerador de Planos de Estudo

Este guia descreve como configurar e executar o projeto localmente.

## Pré-requisitos
- **Java 21**
- **Maven 3.9+**
- **Docker** (opcional, para rodar o PostgreSQL via container)
- **PostgreSQL 15+** (se não usar Docker)

## 1. Configuração do Banco de Dados

### Via Docker (Recomendado)
```bash
docker run --name pg-estudos -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=estudos_db -p 5432:5432 -d postgres:18.3
```

### Via Instalação Local
Crie um banco de dados chamado `geradorplanoestudos` e ajuste as credenciais em `src/main/resources/application.properties`.

## 2. Executando em Modo Desenvolvimento

Execute o comando abaixo para iniciar o Quarkus em modo de desenvolvimento (com hot-reload):

```bash
mvn quarkus:dev
```

A aplicação estará disponível em: [http://localhost:8080](http://localhost:8080)

## 3. Credenciais Padrão (Seed)

O sistema inicializa com os seguintes usuários para teste:
- **Username**: `aluno@teste.com` | **Password**: `123456` | **Role**: `USER`
- **Username**: `admin@teste.com` | **Password**: `admin123` | **Role**: `ADMIN`

## 4. Comandos Úteis

### Gerar Artefatos (Build)
```bash
mvn package
```

### Executar Testes
```bash
mvn test              # Testes unitários
mvn verify            # Testes de integração
```

### Gerar Imagem Nativa (GraalVM)
```bash
mvn package -Dnative
```

## 5. Estrutura da UI
- `/login.xhtml`: Tela de autenticação.
- `/index.xhtml`: Dashboard e resumo de progresso.
- `/disciplinas/lista.xhtml`: CRUD de matérias e tópicos.
- `/plano/gerar.xhtml`: Configuração e gatilho do motor de geração.
- `/plano/visualizar.xhtml`: Cronograma interativo.
