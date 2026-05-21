<!-- RELATÓRIO DE SINCRONIZAÇÃO
Versão: 0.1.0 → 1.0.0 (MENOR: Constituição inicializada para projeto Gerador de Planos de Estudo com Jakarta EE)
Princípios Modificados: N/A (Inicial)
Seções Adicionadas: 5 Princípios Fundamentais, Requisitos Técnicos, Processo de Desenvolvimento, Governança
Seções Removidas: N/A
Templates Atualizados: 
  - ✅ prd-template.md (alinhamento com princípio de arquitetura em camadas)
  - ✅ plan-template.md (alinha sprints com marcos da constituição)
  - ✅ tasks-template.md (tipos de tarefas refletem princípios de testes e documentação)
TODOs Pendentes: Nenhum
-->

# Gerador de Planos de Estudo — Constituição

**Projeto**: Gerador de Planos de Estudo (Jakarta EE)  
**Desenvolvedor**: Bruno Pressi  
**Disciplina**: Desenvolvimento com Jakarta EE

---

## Princípios Fundamentais

### I. Arquitetura em Camadas (NÃO-NEGOCIÁVEL)

Todo código DEVE aderir estritamente ao modelo de arquitetura em quatro camadas:
- **Camada de Apresentação**: beans JSF, templates XHTML, componentes PrimeFaces
- **Camada de Serviço**: beans CDI @ApplicationScoped contendo lógica de negócio
- **Camada de Repositório**: objetos de acesso a dados JPA/EntityManager
- **Camada de Entidade**: classes de domínio JPA anotadas com @Entity

Cada camada tem uma única responsabilidade e se comunica apenas com a camada diretamente abaixo dela. Nenhuma dependência horizontal entre camadas do mesmo nível. Violações resultam em rejeição do código durante revisão.

### II. Design Orientado à Segurança

Autenticação e autorização são **não-negociáveis**:
- Todos os dados do usuário DEVEM ser protegidos sob controle de acesso baseado em papéis (RBAC)
- Use `quarkus-elytron-security-jpa` para gerenciamento de credenciais
- Defina no mínimo dois papéis: `USER` (usuário padrão) e `ADMIN` (administrador do sistema)
- Todo endpoint que retorna dados específicos do usuário DEVE verificar autenticação e autorização
- Senhas DEVEM ser criptografadas usando algoritmos fortes (ex: bcrypt, PBKDF2)
- Sessões DEVEM ser gerenciadas de forma segura via cookies HTTP-only ou tokens JWT
- Justificativa: Os dados dos alunos (planos de estudo, informações disciplinares) são sensíveis; acesso não autorizado viola privacidade e integridade de dados

### III. Garantia de Qualidade Orientada a Testes

Testes são **obrigatórios** em dois níveis:
1. **Testes de Integração**: Testam fluxos completos através das camadas de serviço/repositório (ex: criar disciplina → adicionar tópicos → gerar plano de estudo)
2. **Validação de Entidades**: Restrições de entidades JPA (@Valid, @NotNull, etc.) DEVEM ser validadas antes da persistência

Expectativas de cobertura de testes:
- Lógica de negócio crítica (geração de plano de estudo, filtragem baseada em papéis) requer testes de integração
- Todos os novos métodos de serviço DEVEM vir acompanhados de pelo menos um teste de caso positivo
- Testes DEVEM rodar com sucesso antes dos commits

Justificativa: O gerador de planos de estudo é a funcionalidade central do sistema; geração incorreta de planos danífica diretamente a confiança do usuário. Testes previnem regressão.

### IV. Documentação Contínua

Documentação técnica DEVE ser atualizada incrementalmente, não adiada:
- **Diário de Sprint** (`docs/relatorio.md`): Atualizado ao final de cada sprint com decisões arquiteturais, mudanças de código e desafios
- **Log de Uso de IA**: Toda vez que ferramentas de IA (GitHub Copilot, ChatGPT) assistem na geração de código, o diário de sprint DEVE registrar:
  - Prompt exato utilizado
  - Trecho de código aprovado/adotado
  - Correções manuais realizadas
  - Justificativa para aceitar/rejeitar sugestões de IA
  - Hash do commit para rastreabilidade
- **Versionamento do PRD**: Qualquer mudança significativa de escopo DEVE ser documentada em `docs/prd.md` com entrada no histórico de revisões e justificada no diário
- Justificativa: Este projeto é avaliado tanto por código quanto por demonstração de compreensão das decisões de design. Desenvolvimento assistido por IA é permitido, mas DEVE ser transparente.

### V. Conformidade Jakarta EE e Pureza de Stack

O seguinte stack de tecnologia é **obrigatório** — sem substituições sem aprovação escrita:
- **Plataforma**: Jakarta EE (via Quarkus)
- **Apresentação**: JSF (via Quarkus) + XHTML + componentes PrimeFaces
- **Persistência**: JPA + Hibernate + PostgreSQL
- **Injeção de Dependência**: CDI (@ApplicationScoped, @RequestScoped, @Inject)
- **Build**: Maven + CLI Quarkus
- **Controle de Versão**: GitHub (este repositório)

Justificativa: Este é um projeto acadêmico em uma disciplina de Jakarta EE. O stack é fixo para garantir que os alunos aprendam os padrões da plataforma profundamente, em vez de substituir por alternativas familiares (ex: Spring Boot, Kotlin, SQLite).

---

## Requisitos Técnicos

### Banco de Dados e Persistência
- PostgreSQL é o único banco de dados relacional suportado
- Todas as entidades DEVEM usar anotações JPA e ser gerenciadas pelo Hibernate
- Schema de banco de dados DEVE ser gerado via DDL JPA ou scripts de migração explícitos
- Restrições de chave estrangeira DEVEM ser impostas no nível do banco de dados
- Justificativa: Garante integridade de dados e suporta a arquitetura de segurança

### Privacidade de Dados do Usuário
- Nenhum plano de estudo do usuário, disciplinas ou dados de progresso PODEM ser exibidos a outros usuários
- Consultas na camada de repositório DEVEM filtrar por ID de usuário autenticado
- Justificativa: Privacidade é uma promessa central da aplicação

### Estilo de Código e Manutenibilidade
- Siga convenções de nomenclatura padrão de Jakarta EE (ex: `ServicoAluno`, `RepositorioAluno`, `EntidadeAluno`)
- Código Java DEVE ser legível e bem comentado, particularmente na camada de serviço
- Queries JPQL com parâmetros nomeados (`:param`) — nunca concatenação de String
- Algoritmos complexos (ex: geração de plano de estudo, agendamento de revisão) DEVEM incluir comentários inline explicando a lógica
- `FetchType.LAZY` como padrão para coleções — `EAGER` requer justificativa explícita
- `equals()` e `hashCode()` baseados em `id` em todas as entidades
- Justificativa: Mantenedores futuros (incluindo o desenvolvedor durante revisão e apresentação) DEVEM entender o código sem ambiguidade

### O que este projeto NÃO usa
- Nenhum endpoint REST ou API externa
- Nenhum framework de frontend JavaScript
- Nenhuma dependência fora do `pom.xml` aprovado

### Regras absolutas
- Backing beans delegam para serviços — nunca acessam repositório ou EntityManager diretamente
- Serviços contêm toda a lógica de negócio — nunca expõem entidades JPA diretamente para as views
- Repositórios só executam queries — nenhuma lógica de negócio
- Serviços devem retornar DTOs para as views, não entidades JPA
- A criação de DTOs deve ser feita usando records Java para imutabilidade e simplicidade
- O mapeamento de entidades JPA para DTOs é responsabilidade exclusiva da camada de serviços
- Entidades são POJOs JPA — nenhum import de CDI ou de serviços

---

## Processo de Desenvolvimento

### Workflow de Sprint

1. **Fase de Planejamento**: Defina objetivos de sprint baseados nas funcionalidades do PRD; registre em `docs/prd.md` se o escopo mudar
2. **Fase de Desenvolvimento**: Implemente funcionalidades seguindo arquitetura em camadas; faça commits regularmente com mensagens descritivas
3. **Fase de Testes**: Execute testes de integração; verifique sem regressões
4. **Fase de Documentação**: 
   - Atualize `docs/relatorio.md` com decisões e uso de IA
   - Se IA assistiu desenvolvimento: documente prompts, aprovações e correções
   - Atualize histórico de revisões em `docs/prd.md` se escopo mudou
5. **Revisão de Código**: Auto-revise adequação à constituição antes do commit

### Disciplina de Commits

- Commits DEVEM ser **atômicos** (uma mudança lógica por commit)
- Mensagens de commit DEVEM estar em português e seguir o padrão: `<tipo>: <assunto>`
- Exemplos: `feat: adiciona algortimo de geração do plano de estudo`, `fix: corrige ordem dos tópicos no cronograma diário`, `docs: atualiza diário da sprint 2`
- O histórico de commits é avaliado; um único commit gigante ao final da sprint impacta negativamente a nota do checkpoint
- Justificativa: Histórico de commit claro demonstra progresso incremental e facilita revisão de código

### Checklist de Revisão de Código (Pré-Commit)

Antes de fazer commit, verifique:
- [ ] Todos os métodos residem na camada correta (Apresentação/Serviço/Repositório/Entidade)
- [ ] Se IA assistiu o código, documentação é adicionada em `docs/relatorio.md`
- [ ] Testes de integração passam para caminhos críticos
- [ ] Entidades JPA usam anotações apropriadas e têm mapeamentos de campo claros
- [ ] Nenhuma senha, chave de API ou dados sensíveis estão hardcoded

---

## Governança

### Constituição como Lei

Esta constituição supersede todas as práticas informais e decisões anteriores. Qualquer desvio DEVE ser explicitamente documentado em `docs/relatorio.md` com justificativa escrita e está sujeito a revisão durante a apresentação final.

### Procedimento de Emenda

1. **Proposta**: Qualquer mudança aos princípios fundamentais ou requisitos técnicos DEVE ser anotada em entrada de diário de sprint com justificativa
2. **Justificativa**: Explique por que o princípio original é insuficiente e o que a mudança alcança
3. **Documentação**: Atualize este arquivo de constituição com o novo texto
4. **Incremento de Versão**: Incremente a versão da constituição seguindo versionamento semântico:
   - **MAIOR**: Remoção ou redefinição de princípios existentes (ex: mudança de arquitetura obrigatória)
   - **MENOR**: Adição de novo princípio ou expansão significativa de orientação (ex: novo requisito de testes)
   - **PATCH**: Clarificações, correção de typos, refinamentos não-semânticos
5. **Revisão**: Apresente justificativa de emenda na apresentação final

### Revisão de Conformidade

Ao final de cada sprint (e antes da apresentação final), verifique:
- Todos os repositórios implementam a arquitetura em camadas
- Testes de integração existem para lógica de negócio crítica
- `docs/relatorio.md` foi atualizado com atividades de sprint e uso de IA
- PRD permanece alinhado com implementação real

---

## Histórico de Versões

| Versão | Data       | Autor        | Mudanças |
|--------|------------|----------------|---------|
| 1.0.0  | 20/05/2026 | Bruno Pressi   | Constituição inicial: 5 princípios fundamentais, requisitos técnicos, processo de desenvolvimento, governança |

---

**Versão**: 1.0.0 | **Ratificado**: 20/05/2026 | **Última Emenda**: 20/05/2025
