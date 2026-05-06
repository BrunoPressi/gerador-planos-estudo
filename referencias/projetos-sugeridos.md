# Sugestões de projetos — Disciplina de Jakarta EE

> Este documento apresenta **8 opções de domínio** para o projeto integrador. Você pode escolher uma delas ou propor um tema próprio, desde que justifique o escopo e obtenha aprovação do professor.
>
> Todos os projetos funcionam **sem integração com IA no produto final**. Dois deles oferecem uma extensão opcional de integração com LLM local via [Ollama](https://ollama.com), indicada ao final do documento.

---

## Como escolher

Avalie os seguintes critérios ao escolher seu projeto:

- **Familiaridade com o domínio** — você entende as regras de negócio do problema?
- **Complexidade viável** — o escopo cabe em 5 sprints de desenvolvimento?
- **Lógica além do CRUD** — o sistema tem regras, cálculos ou fluxos que vão além de cadastrar e listar dados?
- **Interesse pessoal** — você vai passar semanas nesse projeto; escolha algo que te motive.

> Projetos marcados com `[Avançado]` exigem mais atenção ao design de fluxos e estados. São indicados para alunos com mais experiência prévia em desenvolvimento.

---

## Projetos disponíveis

| # | Projeto | Área | Dificuldade |
|---|---|---|---|
| 1 | [Gerador de planos de estudo](#1-gerador-de-planos-de-estudo) | Educação | Médio |
| 2 | [Central de suporte (helpdesk)](#2-central-de-suporte-helpdesk) | Negócios | Avançado |
| 3 | [Diário alimentar e metas nutricionais](#3-diário-alimentar-e-metas-nutricionais) | Saúde | Médio |
| 4 | [Plataforma de treinos progressivos](#4-plataforma-de-treinos-progressivos) | Saúde | Médio |
| 5 | [Sistema de inspeções e não conformidades](#5-sistema-de-inspeções-e-não-conformidades) | Negócios | Médio |
| 6 | [Avaliação de desempenho 360°](#6-avaliação-de-desempenho-360) | Negócios | Avançado |
| 7 | [Plataforma de flashcards com repetição espaçada](#7-plataforma-de-flashcards-com-repetição-espaçada--ia-local-opcional) ⚡ | Educação | Médio |
| 8 | [Relatório técnico gerado a partir de checklist](#8-relatório-técnico-gerado-a-partir-de-checklist--ia-local-opcional) ⚡ | Negócios | Médio |

> ⚡ Projetos com extensão opcional de IA local (Ollama).

---

## 1. Gerador de planos de estudo

**Resumo:** O aluno cadastra suas disciplinas, os tópicos de cada uma, a data da prova e quantas horas por dia tem disponíveis para estudar. O sistema distribui os tópicos ao longo dos dias até a prova, aplica uma lógica de revisão espaçada e exibe o cronograma diário. Conforme o aluno marca sessões como concluídas, o sistema recalcula o plano para os dias restantes.

### Funcionalidades esperadas

- Cadastro de disciplinas e seus tópicos
- Definição de meta (data da prova) e disponibilidade diária de horas
- Geração automática do cronograma de estudos
- Registro de sessões concluídas e cálculo do progresso
- Redistribuição automática do plano ao atrasar uma sessão
- Dashboard com sessões do dia, streak de dias consecutivos e % de conclusão por disciplina

### Entidades principais

| Entidade | Responsabilidade |
|---|---|
| `Disciplina` | Matéria a ser estudada |
| `Topico` | Subdivisão de conteúdo dentro de uma disciplina |
| `PlanoEstudo` | Configuração de meta e disponibilidade do aluno |
| `SessaoEstudo` | Bloco de tempo agendado para um tópico em uma data |
| `Progresso` | Registro de execução de cada sessão |

### Lógica além do CRUD

- Algoritmo de distribuição proporcional de tópicos por dias disponíveis
- Lógica de repetição espaçada: tópicos estudados há mais tempo voltam à fila de revisão
- Recálculo do plano ao detectar sessões atrasadas (não executadas no dia previsto)
- Cálculo de streak e projeção de conclusão antes da prova

---

## 2. Central de suporte (helpdesk)

> `[Avançado]`

**Resumo:** Usuários abrem chamados descrevendo seus problemas. Atendentes gerenciam uma fila de chamados organizados por categoria e prioridade. O sistema controla o SLA de cada categoria (tempo máximo para resolução), registra o histórico de todas as interações e expõe métricas de atendimento para gestores.

### Funcionalidades esperadas

- Abertura de chamados por usuários com título, descrição e categoria
- Fila de atendimento por prioridade e tempo de abertura
- Registro de interações (comentários internos e respostas ao usuário)
- Controle de SLA por categoria com alerta visual ao aproximar do vencimento
- Transição de estados: `Aberto → Em atendimento → Aguardando usuário → Resolvido → Fechado`
- Dashboard de métricas: tempo médio de resolução, % dentro do SLA, volume por categoria

### Entidades principais

| Entidade | Responsabilidade |
|---|---|
| `Chamado` | Registro do problema relatado pelo usuário |
| `Categoria` | Tipo de chamado com SLA configurado |
| `Atendente` | Usuário responsável por resolver chamados |
| `Interacao` | Mensagem trocada dentro de um chamado |
| `SLA` | Configuração de prazo por categoria |
| `BaseConhecimento` | Artigos de solução reutilizáveis |

### Lógica além do CRUD

- Máquina de estados para transições de status do chamado
- Cálculo de tempo decorrido vs. SLA configurado com status `dentro`, `em risco`, `vencido`
- Fila ordenada por prioridade + tempo de espera (não apenas por data de abertura)
- Métricas agregadas por período, por atendente e por categoria

---

## 3. Diário alimentar e metas nutricionais

**Resumo:** O usuário mantém um catálogo de alimentos com valores nutricionais e registra suas refeições diárias selecionando alimentos e quantidades. O sistema soma os macronutrientes e calorias do dia, compara com as metas configuradas pelo usuário e exibe um relatório semanal com os dias em que as metas foram cumpridas.

### Funcionalidades esperadas

- Catálogo de alimentos com calorias, proteínas, carboidratos e gorduras por 100g
- Registro de refeições diárias com alimentos e porções
- Cálculo automático dos totais nutricionais do dia
- Configuração de metas diárias de calorias e macros
- Indicador visual de cumprimento da meta (abaixo / dentro / acima da meta)
- Relatório semanal: dias cumpridos, média de calorias, macro mais deficiente

### Entidades principais

| Entidade | Responsabilidade |
|---|---|
| `Alimento` | Item do catálogo com valores nutricionais por 100g |
| `Refeicao` | Agrupamento de alimentos em um momento do dia |
| `ItemRefeicao` | Relação entre refeição e alimento com a quantidade em gramas |
| `RegistroDiario` | Consolidação de todas as refeições de um dia |
| `MetaNutricional` | Metas configuradas pelo usuário (calorias, proteína, etc.) |

### Lógica além do CRUD

- Cálculo proporcional de nutrientes pela quantidade informada (não apenas por 100g)
- Consolidação diária: soma dos itens de todas as refeições do dia
- Comparação percentual com a meta (`consumido / meta × 100`)
- Identificação dos macros mais frequentemente abaixo da meta na semana

---

## 4. Plataforma de treinos progressivos

**Resumo:** Personal trainer ou o próprio aluno monta fichas de treino com exercícios, séries, repetições e carga inicial. O sistema registra cada execução de treino, aplica progressão de carga automática (sobrecarga progressiva) e exibe a evolução histórica de carga por exercício.

### Funcionalidades esperadas

- Cadastro de exercícios com grupo muscular e instruções
- Montagem de fichas de treino com exercícios, séries e repetições-alvo
- Registro de execuções com a carga utilizada em cada série
- Aplicação de sobrecarga progressiva: sugestão de aumento de carga ao atingir as reps-alvo
- Histórico de carga por exercício com evolução ao longo do tempo
- Resumo semanal: volume total por grupo muscular e dias treinados

### Entidades principais

| Entidade | Responsabilidade |
|---|---|
| `Exercicio` | Movimento com grupo muscular associado |
| `Ficha` | Conjunto de exercícios que compõe um treino |
| `ItemFicha` | Exercício dentro de uma ficha com séries e reps-alvo |
| `ExecucaoTreino` | Registro de uma sessão de treino realizada |
| `SerieExecutada` | Carga e reps realizados em cada série da execução |
| `HistoricoCarga` | Visão consolidada da evolução de carga por exercício |

### Lógica além do CRUD

- Regra de sobrecarga progressiva: se todas as séries atingiram o alvo de repetições, sugerir aumento de X% na próxima sessão
- Cálculo de volume semanal por grupo muscular (séries × reps × carga)
- Detecção de regressão: alerta quando a carga cai em relação à sessão anterior

---

## 5. Sistema de inspeções e não conformidades

**Resumo:** Inspetores aplicam checklists parametrizáveis em objetos físicos (equipamentos, veículos, instalações). Cada item do checklist pode ser marcado como conforme, não conforme ou não aplicável. O sistema calcula o índice de conformidade da inspeção, registra as não conformidades encontradas e controla o prazo das ações corretivas.

### Funcionalidades esperadas

- Cadastro de modelos de checklist com itens e critérios
- Cadastro de objetos inspecionáveis (ex: equipamento, veículo, sala)
- Execução de inspeção: aplicar checklist a um objeto em uma data
- Registro de não conformidades com descrição e foto (opcional)
- Criação de ações corretivas com responsável e prazo
- Índice de conformidade por inspeção (`itens conformes / itens aplicáveis × 100`)
- Histórico comparativo: evolução do índice entre inspeções do mesmo objeto

### Entidades principais

| Entidade | Responsabilidade |
|---|---|
| `ModeloChecklist` | Template reutilizável de itens de inspeção |
| `ItemChecklist` | Critério individual de avaliação dentro de um modelo |
| `ObjetoInspecionado` | O que está sendo inspecionado (equipamento, veículo etc.) |
| `Inspecao` | Aplicação de um checklist a um objeto em uma data |
| `ResultadoItem` | Resposta (conforme / não conforme / N/A) para cada item |
| `NaoConformidade` | Problema identificado durante a inspeção |
| `AcaoCorretiva` | Tarefa com responsável e prazo para corrigir uma NC |

### Lógica além do CRUD

- Cálculo do índice de conformidade excluindo itens marcados como N/A
- Controle de prazo das ações corretivas com status `pendente`, `em andamento`, `concluída`, `vencida`
- Relatório comparativo entre inspeções do mesmo objeto ao longo do tempo

---

## 6. Avaliação de desempenho 360°

> `[Avançado]`

**Resumo:** Gestores configuram ciclos de avaliação com competências a serem avaliadas. Cada colaborador é avaliado por si mesmo, por seus pares e por seu gestor. As respostas dos pares são anonimizadas. O sistema calcula médias por competência e por tipo de avaliador, e gera um relatório individual com comparativo entre ciclos.

### Funcionalidades esperadas

- Cadastro de colaboradores, competências e ciclos de avaliação
- Configuração de quem avalia quem em cada ciclo
- Formulário de avaliação com escala Likert por competência e campo de comentário livre
- Anonimização das respostas de avaliadores pares (não do gestor)
- Cálculo de média por competência separado por tipo: autoavaliação, pares, gestor
- Relatório individual: radar de competências, destaques e pontos de atenção
- Comparativo de evolução entre ciclos anteriores

### Entidades principais

| Entidade | Responsabilidade |
|---|---|
| `Colaborador` | Pessoa avaliada e/ou avaliadora |
| `CicloAvaliacao` | Período de avaliação com data de início e fim |
| `Competencia` | Dimensão avaliada (ex: comunicação, entrega, colaboração) |
| `RelacaoAvaliacao` | Quem avalia quem em um ciclo, com o tipo (auto/par/gestor) |
| `Resposta` | Nota e comentário dado a uma competência por um avaliador |
| `RelatorioIndividual` | Consolidação calculada das respostas de um colaborador em um ciclo |

### Lógica além do CRUD

- Anonimização: respostas de pares são dissociadas da identidade do avaliador no relatório
- Cálculo de média ponderada separada por tipo de avaliador
- Bloqueio de envio enquanto nem todas as avaliações do ciclo foram preenchidas
- Delta entre ciclos: diferença de pontuação por competência entre o ciclo atual e o anterior

---

## 7. Plataforma de flashcards com repetição espaçada ⚡

> ⚡ **Extensão opcional de IA local disponível** — veja a seção ao final.

**Resumo:** Usuário cria baralhos (decks) de flashcards com frente e verso. O sistema agenda as revisões de cada card com base no desempenho declarado do usuário (algoritmo SM-2): cards que o usuário marcou como difíceis voltam em breve; cards fáceis ficam mais tempo sem aparecer. O dashboard exibe taxa de retenção e cards vencidos por deck.

### Funcionalidades esperadas

- Cadastro de decks e cards (frente / verso)
- Sessão de revisão: o sistema apresenta os cards vencidos do dia
- Ao revelar o verso, o usuário informa sua dificuldade: `esqueci`, `difícil`, `bom`, `fácil`
- O sistema recalcula o próximo intervalo de revisão com base na nota (algoritmo SM-2)
- Dashboard: taxa de retenção, cards para revisar hoje, streak de dias com revisão concluída
- Histórico de desempenho por card

### Entidades principais

| Entidade | Responsabilidade |
|---|---|
| `Deck` | Coleção temática de cards |
| `Card` | Par frente/verso a ser memorizado |
| `SessaoRevisao` | Sessão de estudo em uma data |
| `RespostaCard` | Nota dada ao card em uma sessão específica |
| `Agendamento` | Próxima data de revisão calculada para cada card |

### Lógica além do CRUD

- Algoritmo SM-2: cálculo do intervalo em dias e do fator de facilidade com base na nota (0–5)
- Seleção dos cards vencidos: todos os cards cuja data de revisão seja ≤ hoje
- Taxa de retenção: `respostas com nota ≥ 3 / total de respostas` nos últimos 30 dias

---

## 8. Relatório técnico gerado a partir de checklist ⚡

> ⚡ **Extensão opcional de IA local disponível** — veja a seção ao final.

**Resumo:** Inspetores preenchem checklists estruturados (similares ao Projeto 5, porém com foco na geração de um laudo textual). O sistema calcula o índice de conformidade e controla ações corretivas. Como diferencial, os dados estruturados da inspeção podem ser enviados a um LLM local para geração automática do texto do laudo técnico formal.

> Este projeto é deliberadamente próximo ao Projeto 5. A diferença está no foco da extensão: aqui, o objetivo principal é validar a **arquitetura de integração com LLM local**. O checklist é o dado de entrada; o laudo em linguagem formal é a saída que o modelo gera.

### Funcionalidades esperadas (base, sem IA)

- Todas as funcionalidades do Projeto 5 (inspeção, checklist, não conformidades, ações corretivas)
- Campo `texto_laudo` na entidade `Inspecao`, editável manualmente
- Botão "Gerar laudo" que aciona o serviço de IA (quando disponível) e preenche o campo

### Entidades principais

Iguais ao Projeto 5, com adição de:

| Entidade / campo | Responsabilidade |
|---|---|
| `Inspecao.texto_laudo` | Texto do laudo gerado ou redigido manualmente |
| `Inspecao.laudo_gerado_por_ia` | Flag indicando se o texto foi gerado por LLM |

### Lógica além do CRUD

Igual ao Projeto 5, com adição da arquitetura de integração descrita abaixo.

---

## Integração com IA local (Projetos 7 e 8)

> Esta seção é relevante apenas para os Projetos 7 e 8. Para os demais, pode ser ignorada.

A integração com IA é **totalmente opcional** e não afeta a nota base do projeto. Ela representa um diferencial técnico para alunos que queiram explorar a arquitetura de integração entre Jakarta EE e LLMs locais.

### O que é Ollama

[Ollama](https://ollama.com) é uma ferramenta que permite rodar modelos de linguagem localmente, expondo uma API REST em `localhost:11434`. Não requer GPU — modelos quantizados de 3–7 bilhões de parâmetros rodam em CPU com 8–16 GB de RAM.

### Modelos recomendados

| Modelo | Tamanho | RAM mínima | Adequado para |
|---|---|---|---|
| `llama3.2:3b` | ~2 GB | 8 GB | Geração de flashcards, laudos curtos |
| `phi3:mini` | ~2,3 GB | 8 GB | Tarefas de extração e formatação |
| `mistral:7b-q4` | ~4,1 GB | 8 GB | Textos mais longos e coerentes |

### Arquitetura de integração

```
[Página JSF]
     │
     │  chama
     ▼
[CardService / LaudoService]  ←── @ApplicationScoped CDI
     │
     │  chama via MicroProfile REST Client
     ▼
[OllamaClient]  ──►  POST localhost:11434/api/generate
     │
     │  retorna texto gerado
     ▼
[Persistência JPA]  ──►  salva o texto no banco
```

### Exemplo de chamada ao Ollama

```java
// OllamaRequest.java (record de entrada)
public record OllamaRequest(String model, String prompt, boolean stream) {}

// OllamaResponse.java (record de saída)
public record OllamaResponse(String response) {}

// OllamaClient.java (MicroProfile REST Client)
@RegisterRestClient(baseUri = "http://localhost:11434")
public interface OllamaClient {
    @POST
    @Path("/api/generate")
    OllamaResponse generate(OllamaRequest request);
}
```

### Exemplo de prompt para o Projeto 7 (flashcards)

```
Você é um assistente de estudo. A partir do texto abaixo, gere exatamente 5 flashcards
no formato JSON: [{"frente": "...", "verso": "..."}].
Responda APENAS com o JSON, sem texto adicional.

TEXTO:
{texto_colado_pelo_usuario}
```

### Exemplo de prompt para o Projeto 8 (laudo)

```
Você é um engenheiro de inspeção. Redija um laudo técnico formal em português
com base nos dados estruturados abaixo. Use linguagem técnica e objetiva.
Inclua: data, objeto inspecionado, índice de conformidade, não conformidades
identificadas e recomendações.

DADOS DA INSPEÇÃO:
{json_da_inspecao}
```

### Tratamento de falha (degradação graciosa)

O sistema deve funcionar normalmente mesmo sem o Ollama rodando:

```java
@ApplicationScoped
public class LaudoService {

    @Inject
    @RestClient
    OllamaClient ollamaClient;

    public Optional<String> gerarLaudo(Inspecao inspecao) {
        try {
            String prompt = buildPrompt(inspecao);
            OllamaResponse resp = ollamaClient.generate(
                new OllamaRequest("llama3.2:3b", prompt, false)
            );
            return Optional.of(resp.response());
        } catch (Exception e) {
            // Ollama indisponível — retorna vazio, UI desabilita o botão
            return Optional.empty();
        }
    }
}
```

### O que documentar no relatório técnico

Se você implementar a extensão de IA, documente no `relatorio.md`:

- Qual modelo utilizou e por quê
- Quantas iterações de prompt foram necessárias até a saída ficar satisfatória
- Exemplos de saídas ruins e como o prompt foi ajustado
- Comparação entre modelos testados (se testou mais de um)
- Limitações encontradas (coerência, alucinações, tempo de resposta)

---

## Proposta própria

Você pode propor um tema diferente dos listados acima. Para aprovação, a proposta deve:

- [ ] Ter escopo viável para 5 sprints de desenvolvimento
- [ ] Usar obrigatoriamente: Jakarta EE + JSF + JPA + CDI + PostgreSQL + Maven + Quarkus
- [ ] Conter lógica de negócio além de cadastros e listagens
- [ ] Ter pelo menos 5 entidades com relacionamentos não triviais
- [ ] Ser apresentada ao professor até o final da Sprint 0

---

*Documento gerado para a disciplina de Desenvolvimento com Jakarta EE.*
