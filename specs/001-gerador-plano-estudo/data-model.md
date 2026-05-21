# Data Model: Gerador de Planos de Estudo

Este documento descreve as entidades e relacionamentos para o sistema de gerenciamento de estudos.

## Diagrama de Entidades (Lógico)

### 1. Usuario
Representa o estudante autenticado no sistema.
- `id`: Long (PK)
- `nome`: String' (Unique)
- `email`: String (Unique, Indexed)
- `role`: String (ex: "USER")
- `senha_hash`: String (BCrypt hash)
- `data_criacao`: Timestamp
- `data_atualizacao`: Timestamp

### 2. Disciplina
Representa uma matéria de estudo cadastrada pelo usuário.
- `id`: Long (PK)
- `nome`: String
- `data_prova`: LocalDate
- `professor`: String (Optional)
- `creditos`: Integer (Optional)
- `curso`: String (Optional)
- `usuario_id`: Long (FK -> Usuario)
- `data_criacao`: Timestamp
- `data_atualizacao`: Timestamp

### 3. Topico
Assuntos específicos numa disciplina.
- `id`: Long (PK)
- `nome`: String
- `descricao`: String (Text) (Optional)
- `disciplina_id`: Long (FK -> Disciplina)
- `ordem`: Integer (Para sequenciamento na geração)

### 4. Disponibilidade
Configuração de horas disponíveis para estudo por dia da semana.
- `id`: Long (PK)
- `dia_semana`: Enum (MONDAY...SUNDAY)
- `horas_disponiveis`: Double
- `usuario_id`: Long (FK -> Usuario)

### 5. PlanoEstudo
O cronograma consolidado gerado pelo sistema.
- `id`: Long (PK)
- `nome`: String
- `data_inicio`: LocalDate
- `ativo`: Boolean
- `porcentagem_conclusao`: Double (0.0 a 100.0)
- `data_criacao`: Timestamp
- `data_atualizacao`: Timestamp
- `usuario_id`: Long (FK -> Usuario)

### 6. SessaoEstudo
Uma entrada individual no cronograma.
- `id`: Long (PK)
- `data_agendada`: LocalDate
- `status`: Enum (PENDENTE, CONCLUIDA, ATRASADA)
- `tipo`: Enum (INICIAL, REVISAO_1, REVISAO_2, REVISAO_3, REVISAO_4)
- `duracao_minutos`: Integer
- `topico_id`: Long (FK -> Topico)
- `plano_id`: Long (FK -> PlanoEstudo)

## Relacionamentos

- **Usuario (1) <-> (N) Disciplina**: Um usuário gerencia suas matérias.
- **Disciplina (1) <-> (N) Topico**: Uma matéria é composta por vários assuntos.
- **Usuario (1) <-> (7) Disponibilidade**: Um usuário tem um perfil de horas para a semana.
- **Usuario (1) <-> (N) PlanoEstudo**: Um usuário pode ter vários planos (histórico).
- **PlanoEstudo (1) <-> (N) SessaoEstudo**: O plano é a agregação das sessões.
- **PlanoEstudo (N) <-> (N) Disciplina**: Um plano inclui múltiplas disciplinas, e uma disciplina pode estar em vários planos
- **Topico (1) <-> (N) SessaoEstudo**: Um tópico gera múltiplas sessões ao longo do tempo (estudo inicial + revisões).

## Regras de Negócio de Persistência

- **Exclusão em Cascata**: Ao excluir uma `Disciplina`, todos os seus `Topicos`, `SessoesEstudo` e `PlanosEstudo` associados devem ser removidos.
- **Unicidade de Disponibilidade**: Um `Usuario` não pode ter mais de uma entrada para o mesmo `dia_semana`.
- **Validação de Data**: `data_agendada` de uma `SessaoEstudo` não pode ser anterior a `PlanoEstudo.data_inicio`.
- **Senha do usuário**: Deve ser armazenada como hash (BCrypt) e nunca em texto plano e ter um comprimento mínimo de 6 caracteres.
- **Email do usuário**: Deve ser único e seguir o formato de email válido.
- **Nome das tabelas**: Devem ser em minúsculas, no plural e usar snake_case (ex: `usuarios`, `disciplinas`, `sessoes_estudo`, `planos_estudo`).
- **Nome das colunas**: Devem ser em minúsculas, usar snake_case e refletir o nome do atributo da entidade (ex: `data_criacao`, `usuario_id`).
