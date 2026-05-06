# Projeto integrador — Jakarta EE

Bem-vindo ao repositório do projeto integrador da disciplina de **Desenvolvimento com Jakarta EE**.

Este repositório é o ponto de partida para o seu trabalho. Aqui você vai encontrar os templates de documentação, as sugestões de projeto e a rubrica de avaliação. Ao longo das sprints, você irá preencher os templates, commitar o código e atualizar o diário de desenvolvimento — tudo neste mesmo repositório.

---

## Índice rápido

| O que você precisa | Onde encontrar |
|---|---|
| Escolher um tema | [`referencias/projetos-sugeridos.md`](referencias/projetos-sugeridos.md) |
| Entender como será avaliado | [`referencias/rubrica-avaliacao.md`](referencias/rubrica-avaliacao.md) |
| Escrever o Documento de Visão | [`docs/visao.md`](docs/visao.md) |
| Escrever o PRD | [`docs/prd.md`](docs/prd.md) |
| Atualizar o diário técnico | [`docs/relatorio.md`](docs/relatorio.md) |
| Responder à mudança de requisito | [`docs/rfc-001.md`](docs/rfc-001.md) _(preenchido pelo professor durante o projeto)_ |

---

## Estrutura do repositório

```
/
├── README.md                         ← este arquivo
├── docs/
│   ├── visao.md                      ← Documento de Visão (preencher na Sprint 0)
│   ├── prd.md                        ← PRD (preencher na Sprint 1)
│   ├── relatorio.md                  ← Diário técnico (atualizar a cada sprint)
│   └── rfc-001.md                    ← Mudança de requisito (criado pelo professor durante o projeto)
├── referencias/
│   ├── projetos-sugeridos.md         ← 8 opções de domínio com escopo detalhado
│   └── rubrica-avaliacao.md          ← Critérios e pesos de avaliação
└── src/                              ← seu código vai aqui (criado por você na Sprint 1)
```

> A pasta `src/` não existe ainda — você a criará ao inicializar o projeto Maven com Quarkus na Sprint 1.

---

## Visão geral do projeto

Você vai desenvolver um sistema web completo utilizando **Jakarta EE** com as tecnologias abaixo, passando por todas as etapas de um ciclo de desenvolvimento de produto: da concepção ao código funcional.

### Stack obrigatória

| Tecnologia | Papel |
|---|---|
| Jakarta EE | Plataforma base |
| JSF / Jakarta Faces | Camada de apresentação (telas XHTML) |
| JPA + Hibernate | Persistência de dados |
| CDI | Injeção de dependência |
| PostgreSQL | Banco de dados relacional |
| Maven + Quarkus | Build e servidor de aplicação |
| GitHub (este repositório) | Controle de versão obrigatório |

### O que é opcional

- Interface REST além das telas JSF
- Integração com LLM local via Ollama (disponível nos Projetos 7 e 8 — veja [`referencias/projetos-sugeridos.md`](referencias/projetos-sugeridos.md))

### Arquitetura esperada

O projeto deve seguir a **arquitetura em camadas** estudada em aula:

```
Apresentação   →   JSF / XHTML + Managed Beans (CDI)
Serviço        →   Services (@ApplicationScoped CDI)
Repositório    →   Repositories (JPA / EntityManager)
Domínio        →   Entities (@Entity JPA)
Banco          →   PostgreSQL
```

Você pode adotar uma arquitetura diferente, desde que justifique a escolha com argumentos técnicos no [`docs/relatorio.md`](docs/relatorio.md).

---

## Cronograma de sprints

| Sprint | Semana | Início | Commit até | O que fazer | Entregável |
|---|---|---|---|---|---|
| **Sprint 0** | 1 | 06/05 | 13/05 | Escolher o tema, entender o domínio, escrever o Documento de Visão | `docs/visao.md` commitado |
| **Sprint 1** | 2 | 13/05 | 20/05 | Escrever o PRD, definir arquitetura, inicializar o projeto Maven | `docs/prd.md` + projeto compilando |
| **Sprint 2** | 3 | 20/05 | 27/05 | _definido com base no seu PRD_ | Checkpoint — código commitado |
| **Sprint 3** | 4 | 27/05 | 03/06 | _definido com base no seu PRD_ | Checkpoint — código commitado |
| **Sprint 4** | 5 | 03/06 | 10/06 | _definido com base no seu PRD_ | Checkpoint — código commitado |
| **Sprint 5** | 6 | 10/06 | 17/06 | Finalizar o sistema, completar o relatório, gravar o vídeo | Entrega final completa |
| **Apresentação** | 7 | 17/06 | — | Demo ao vivo para a turma | Apresentação presencial |

> O conteúdo das Sprints 2 a 4 é definido por você no PRD, com base nas funcionalidades do seu projeto.

---

## Entregáveis e pesos

| Entregável | Quando | Peso na nota |
|---|---|---|
| Documento de Visão (`docs/visao.md`) | Sprint 0 | 5% |
| PRD (`docs/prd.md`) | Sprint 1 | 5% |
| Checkpoints de sprint (4 × 5%) | Sprints 1–4 | 20% |
| Código final | Sprint 5 | 25% |
| Relatório técnico (`docs/relatorio.md`) | Sprint 5 | 15% |
| Resposta ao RFC (`docs/rfc-001.md`) | Prazo definido no RFC | 10% |
| Vídeo de apresentação (8–10 min) | Sprint 5 | 10% |
| Apresentação presencial | Semana 7 | 10% |

Veja a [rubrica completa](referencias/rubrica-avaliacao.md)

---

## Regras do repositório

### Commits

- Faça commits **ao longo de toda a sprint** — não acumule tudo para o último dia.
- Use mensagens de commit descritivas. Exemplos de boas mensagens:

```
feat: adiciona entidade Aluno com mapeamento JPA
fix: corrige cálculo de média no ServiçoAvaliacao
docs: atualiza diário com decisões da Sprint 2
refactor: extrai lógica de validação para camada de serviço
```

- O histórico de commits é avaliado. Um único commit gigante no dia da entrega impacta negativamente a nota do checkpoint.

### Branches

- Trabalhe na branch `main`.
- Se quiser experimentar algo sem risco, crie uma branch auxiliar (`feature/nome-da-feature`) e faça merge quando estiver estável.

### O que não versionar

Crie um arquivo `.gitignore` adequado para projetos Maven/Quarkus. Não versione:

```
target/
*.class
*.war
*.jar
.env
application.properties com senhas
```

---

## Documentação — instruções gerais

### Documento de Visão (`docs/visao.md`)

Descreve o **problema** que o sistema resolve, **quem** são os usuários e **o que** o sistema fará em alto nível. Não é especificação técnica — é visão de produto.

Prazo: final da **Sprint 0**.

### PRD (`docs/prd.md`)

Detalha os **requisitos funcionais e não funcionais**, o **modelo de dados** (diagrama ER em Mermaid), a **arquitetura** e o **plano de sprints**. É o contrato do que você vai construir.

Prazo: final da **Sprint 1**. Pode ser atualizado ao longo do projeto — registre as mudanças no histórico de revisões.

### Relatório técnico (`docs/relatorio.md`)

É um **diário de desenvolvimento**. Deve ser atualizado ao longo de cada sprint — não deixe para preencher tudo no final. Registre:

- O que foi feito
- Decisões técnicas tomadas e por quê
- Dificuldades e como foram resolvidas
- Como você usou IA para gerar código (ferramentas, prompts, o que foi aproveitado, o que foi corrigido)

O processo importa tanto quanto o resultado.

---

## Vídeo de apresentação

- **Duração:** 8 a 10 minutos
- **Conteúdo sugerido:**

| Parte | Conteúdo | Tempo |
|---|---|---|
| Introdução | Problema e solução | ~1 min |
| Demonstração | Sistema funcionando, fluxo principal | ~5 min |
| Arquitetura | Estrutura do código, camadas | ~2 min |
| Reflexão | Aprendizados e dificuldades | ~2 min |

- Publique no YouTube (não listado) ou Google Drive com acesso por link.
- Inclua o link no campo correspondente em `docs/relatorio.md`.

---

## Uso de IA no desenvolvimento

O uso de ferramentas de IA (ChatGPT, Claude, GitHub Copilot, etc.) para **geração de código** é **permitido e encorajado**. O que é avaliado não é se você usou IA, mas:

1. Se você **entende** o código gerado.
2. Se você documentou o uso com **evidência estruturada** no `docs/relatorio.md` — prompt utilizado, análise crítica da resposta e correções realizadas.
3. Se consegue **explicar e defender** as escolhas técnicas na apresentação.

### O que registrar por sprint (obrigatório)

Para cada sprint em que IA foi usada de forma relevante, o `docs/relatorio.md` deve conter:

| Campo | O que é esperado |
|---|---|
| **Prompt** | Texto exato do prompt, ferramenta usada e data |
| **Trecho aproveitado** | Excerto do código ou texto gerado que foi inserido |
| **Análise crítica** | O que estava correto, o que estava errado, riscos identificados |
| **Correções** | O que foi modificado manualmente e por quê, com referência ao commit |

Gerar código com IA e não saber explicar o que ele faz é equivalente a copiar sem entender — e fica evidente na apresentação presencial.

---

## Mudança de requisitos (RFC)

Em algum momento entre a Sprint 2 e a Sprint 4, o professor irá adicionar o arquivo `docs/rfc-001.md` ao seu repositório com uma solicitação de mudança de requisito. Isso simula uma situação real de desenvolvimento: um cliente revendo o escopo no meio do projeto.

**O que fazer quando o RFC chegar:**

1. Leia com atenção a Seção 1 do arquivo — ela descreve o que o cliente está pedindo.
2. **Antes de escrever qualquer código**, preencha a Seção 2 (análise de impacto): o que muda na arquitetura, no planejamento, e qual é a sua decisão.
3. Implemente a mudança dentro do prazo indicado no RFC.
4. Atualize o `docs/prd.md` — versione o documento e registre a mudança no histórico de revisões.
5. Preencha a Seção 3 do RFC após concluir a implementação.
6. Registre a experiência na seção 5 do `docs/relatorio.md`.

> A análise de impacto **antes do código** é avaliada separadamente. Não pule essa etapa.

---

## Dúvidas frequentes

**Posso usar um tema diferente dos sugeridos?**
Sim, desde que seja aprovado pelo professor até o final da Sprint 0. Veja os critérios em [`referencias/projetos-sugeridos.md`](referencias/projetos-sugeridos.md).

**Preciso implementar tudo do PRD?**
Foque nos requisitos de prioridade **Alta** (MVP). Requisitos de prioridade Média e Baixa são diferenciais.

**E se eu atrasar um checkpoint?**
Entregue o que tiver commitado e registre o atraso no diário. Commits após o prazo do checkpoint não contam para a nota daquele checkpoint, mas contribuem para a entrega final.

**Posso mudar o escopo após o PRD?**
Sim, com moderação. Qualquer mudança relevante de escopo deve ser registrada no histórico de revisões do `docs/prd.md` e justificada no `docs/relatorio.md`.
