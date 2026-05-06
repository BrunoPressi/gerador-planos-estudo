# Rubrica de avaliação — Projeto integrador Jakarta EE

> Este documento define os critérios de avaliação para cada entregável do projeto. Leia com atenção antes de iniciar cada sprint — os descritores de cada nível indicam exatamente o que é esperado.

---

## Composição da nota final

| Componente | Entregável | Peso |
|---|---|---|
| Documento de Visão | `docs/visao.md` | 5% |
| PRD | `docs/prd.md` | 5% |
| Checkpoints de sprint (4 × 5%) | Código commitado + progresso | 20% |
| Código final | Repositório GitHub — Sprint 5 | 25% |
| Relatório técnico / diário | `docs/relatorio.md` | 15% |
| Resposta ao RFC | `docs/rfc-001.md` + PRD atualizado | 10% |
| Vídeo de apresentação | Link (10 min) | 10% |
| Apresentação presencial | Demo ao vivo | 10% |
| **Total** | | **100%** |

> Os checkpoints ocorrem ao final das Sprints 1, 2, 3 e 4. A Sprint 0 é avaliada pelo Documento de Visão. A Sprint 5 é avaliada pelo código final, relatório, vídeo e apresentação.

---

## Níveis de avaliação

Cada critério é avaliado em quatro níveis:

| Nível | Faixa | Descrição |
|---|---|---|
| **Insatisfatório** | 0 – 4 | Não atende ao critério. Entrega ausente, incompleta ou incoerente. |
| **Regular** | 5 – 6 | Atende parcialmente. Erros ou lacunas relevantes presentes. |
| **Bom** | 7 – 8 | Atende ao critério com pequenas ressalvas. |
| **Excelente** | 9 – 10 | Atende plenamente e demonstra domínio ou cuidado além do mínimo esperado. |

---

## 1. Documento de Visão — 5%

> Entrega: final da **Sprint 0** · Arquivo: `docs/visao.md`

### Critérios

| Critério | Peso no componente | Insatisfatório (0–4) | Regular (5–6) | Bom (7–8) | Excelente (9–10) |
|---|---|---|---|---|---|
| **Declaração do problema** | 25% | Problema não identificado ou trivial demais ("o sistema vai cadastrar X") | Problema identificado mas genérico, sem impacto claro | Problema claro com impacto descrito, mas stakeholder vago | Problema, impacto e quem sofre com ele descritos com precisão e coerência |
| **Escopo e capacidades** | 25% | Escopo ausente ou inviável para o prazo | Escopo listado mas sem distinção entre o que está dentro e fora | Capacidades listadas com escopo negativo parcial | Capacidades bem definidas, escopo negativo explícito e viável para 5 sprints |
| **Perfis de usuário** | 25% | Sem perfis ou perfis genéricos ("usuário do sistema") | Um perfil descrito superficialmente | Dois ou mais perfis com necessidades identificadas | Perfis com contexto, objetivos e critérios de sucesso distintos e coerentes com o domínio |
| **Restrições e qualidade** | 25% | Seções ausentes | Restrições técnicas copiadas do template sem adaptação | Restrições adaptadas ao projeto com atributos de qualidade listados | Restrições justificadas + atributos de qualidade relevantes para o domínio com argumentação |

---

## 2. PRD — 5%

> Entrega: final da **Sprint 1** · Arquivo: `docs/prd.md`

### Critérios

| Critério | Peso no componente | Insatisfatório (0–4) | Regular (5–6) | Bom (7–8) | Excelente (9–10) |
|---|---|---|---|---|---|
| **Requisitos funcionais** | 30% | Menos de 5 RFs ou todos são apenas CRUDs sem lógica | RFs listados mas sem prioridade ou módulos | RFs organizados por módulo com prioridade definida | RFs completos, priorizados, com módulos coerentes e lógica de negócio evidente |
| **Modelo de dados** | 25% | Sem modelo ou entidades sem relacionamentos | Entidades listadas sem diagrama ou relacionamentos superficiais | Diagrama ER presente com relacionamentos identificados | Diagrama ER correto, cardinalidades definidas, entidades com responsabilidades claras e sem redundâncias |
| **Arquitetura e pacotes** | 25% | Estrutura de pacotes ausente ou incompatível com Jakarta EE | Estrutura copiada do template sem adaptação ao domínio | Estrutura adaptada ao projeto com camadas identificadas | Estrutura bem justificada, camadas com responsabilidades distintas, coerente com o que será implementado |
| **Planejamento de sprints** | 20% | Sem planejamento ou todos os RFs na última sprint | RFs distribuídos sem critério de dependência ou prioridade | Distribuição razoável com progressão de complexidade | Distribuição que respeita dependências técnicas e entrega valor incremental em cada sprint |

---

## 3. Checkpoints de sprint — 20% (4 × 5%)

> Avaliados ao final das **Sprints 1, 2, 3 e 4** · Código no repositório GitHub

> O mesmo conjunto de critérios é aplicado em cada checkpoint. O que varia é o **volume esperado** de progresso, que deve ser coerente com o planejamento do PRD.

### Critérios por checkpoint

| Critério | Peso no checkpoint | Insatisfatório (0–4) | Regular (5–6) | Bom (7–8) | Excelente (9–10) |
|---|---|---|---|---|---|
| **Progresso em relação ao PRD** | 35% | Nenhum commit relevante ou código não compila | Código commitado mas muito abaixo do planejado para a sprint | Maioria das tarefas da sprint concluída com pequenas pendências | Todas as tarefas da sprint entregues ou desvio justificado no relatório |
| **Qualidade dos commits** | 20% | Sem commits ou um único commit com tudo | Commits presentes mas com mensagens sem significado ("update", "fix") | Commits frequentes com mensagens descritivas | Commits frequentes, mensagens claras no padrão `tipo: descrição`, histórico legível |
| **Estrutura e arquitetura** | 25% | Código em camada única, sem separação de responsabilidades | Separação iniciada mas inconsistente (lógica de negócio na view ou no repositório) | Camadas separadas com a maioria das responsabilidades no lugar correto | Arquitetura em camadas respeitada em todo o código commitado, sem vazamento de responsabilidades |
| **Execução local** | 20% | Código não sobe ou não conecta ao banco | Sobe mas com erros evidentes na funcionalidade principal | Funcionalidade principal da sprint operacional com pequenos bugs | Sprint funciona end-to-end conforme descrito no PRD, sem erros críticos |

---

## 4. Código final — 25%

> Entrega: final da **Sprint 5** · Repositório GitHub — branch principal

### Critérios

| Critério | Peso no componente | Insatisfatório (0–4) | Regular (5–6) | Bom (7–8) | Excelente (9–10) |
|---|---|---|---|---|---|
| **Completude funcional** | 30% | Menos de 50% dos RFs de prioridade Alta implementados | 50–74% dos RFs Alta implementados | 75–89% dos RFs Alta implementados ou todos com pequenas falhas | 90%+ dos RFs Alta implementados e funcionais; RFs Média parcialmente presentes |
| **Arquitetura em camadas** | 25% | Sem separação de camadas reconhecível | Camadas nomeadas mas responsabilidades misturadas | Camadas separadas com raros desvios | Entity / Repository / Service / Controller separados corretamente; CDI, JPA e JSF usados nas camadas adequadas |
| **Qualidade do código** | 20% | Código duplicado extenso, nomes sem significado, classes gigantes | Duplicação moderada ou nomes confusos em partes críticas | Código legível com poucos problemas de organização | Código limpo: nomes significativos, métodos coesos, sem duplicação evidente, tratamento de exceções presente |
| **Persistência e banco** | 15% | JPA não configurado ou queries diretas em SQL sem JPA | JPA configurado mas mapeamentos incorretos ou sem uso de relacionamentos | Entidades mapeadas corretamente com relacionamentos funcionais | Mapeamentos corretos, relacionamentos com fetch adequado, sem N+1 evidente, esquema coerente com o modelo do PRD |
| **Interface JSF** | 10% | Telas ausentes ou não conectadas ao backend | Telas conectadas mas com erros de validação ou navegação quebrada | Fluxo principal navegável com validações presentes | Interface funcional, validações de formulário, mensagens de erro ao usuário, navegação coerente com os casos de uso |

---

## 5. Relatório técnico / diário — 15%

> Entrega: final da **Sprint 5** · Arquivo: `docs/relatorio.md` · deve ser atualizado a cada sprint

### Critérios

| Critério | Peso no componente | Insatisfatório (0–4) | Regular (5–6) | Bom (7–8) | Excelente (9–10) |
|---|---|---|---|---|---|
| **Continuidade do registro** | 20% | Documento não atualizado ou preenchido somente na entrega final | Atualizações em apenas 1–2 sprints, entradas muito genéricas | Atualizações em 3–4 sprints com relatos específicos | Entradas em todas as 5 sprints, redigidas durante a sprint, com eventos concretos registrados |
| **Registro de dificuldades** | 25% | Sem relato de dificuldades ou apenas "foi difícil" | Dificuldades listadas sem descrever o problema técnico real | Problemas técnicos descritos com a solução adotada | Problemas com contexto, tentativas frustradas documentadas, solução explicada com clareza técnica |
| **Decisões de arquitetura** | 25% | Sem registro de decisões técnicas | Decisões listadas sem justificativa | Decisões com justificativa técnica mínima | Decisões explicadas com alternativas consideradas e razão da escolha; desvios do padrão de aula justificados |
| **Uso de IA no desenvolvimento** | 20% | Seção ausente ou descrição genérica sem evidências ("usei o ChatGPT para tudo") | Ferramenta e tarefa identificadas, mas sem prompt, sem análise crítica nem correções documentadas | Prompt registrado por sprint, trecho aproveitado indicado, pelo menos uma análise crítica com decisão justificada | Prompt + análise crítica (acertos, erros, riscos) + correções com referência ao commit em todas as sprints; reflexão madura sobre o processo |
| **Reflexão final** | 10% | Ausente ou de uma linha | Reflexão genérica sem conexão com o projeto | Aprendizados concretos identificados com o projeto como referência | Reflexão madura: o que mudaria, o que funcionou, autoavaliação honesta com nota justificada |

---

## 6. Resposta ao RFC — 10%

> Avaliado após o prazo de implementação definido no RFC · Arquivos: `docs/rfc-001.md` + `docs/prd.md` atualizado

> Esta seção avalia não apenas se a mudança foi implementada, mas **como o aluno gerenciou** a mudança — o processo de decisão, a atualização da documentação e a reflexão sobre o impacto.

### Critérios

| Critério | Peso no componente | Insatisfatório (0–4) | Regular (5–6) | Bom (7–8) | Excelente (9–10) |
|---|---|---|---|---|---|
| **Análise de impacto** | 30% | Seção 2 do RFC não preenchida ou preenchida após a implementação | Impacto identificado de forma superficial, sem detalhar camadas afetadas | Camadas afetadas identificadas com estimativa de esforço | Análise detalhada com camadas, impacto no cronograma, ambiguidades levantadas e decisão justificada |
| **Implementação da mudança** | 35% | Mudança não implementada ou critério de aceite ignorado | Implementação parcial sem justificativa para o que ficou de fora | Implementação que atende o critério de aceite com pequenas ressalvas | Implementação completa, funcional, coerente com a decisão documentada na Seção 2 |
| **Atualização do PRD** | 20% | PRD não atualizado após o RFC | PRD atualizado mas sem registrar a versão ou o histórico de revisões | PRD atualizado com versão e histórico, mas modelo de dados ou sprint plan desatualizados | PRD completamente consistente com a mudança: RFs, modelo de dados, sprint plan e histórico de revisões atualizados |
| **Reflexão documentada** | 15% | Seção 3.4 do RFC e seção 5 do diário não preenchidas | Reflexão genérica sem conexão com o projeto concreto | Ao menos um aprendizado técnico concreto sobre planejamento ou arquitetura | Reflexão madura: identifica o que no PRD ou na arquitetura original facilitou ou dificultou a absorção da mudança |

---

## 7. Vídeo de apresentação — 10%

> Entrega: final da **Sprint 5** · Link no `relatorio.md` · Duração: **8 a 10 minutos**

### Critérios

| Critério | Peso no componente | Insatisfatório (0–4) | Regular (5–6) | Bom (7–8) | Excelente (9–10) |
|---|---|---|---|---|---|
| **Demonstração do sistema** | 40% | Sistema não demonstrado ou não funciona durante a gravação | Demonstração parcial, apenas telas estáticas ou fluxo incompleto | Fluxo principal demonstrado com o sistema funcionando | Demonstração completa, cobre os casos de uso principais, sistema evidentemente funcional |
| **Explicação da arquitetura** | 30% | Arquitetura não mencionada | Menciona as tecnologias mas não explica como estão conectadas | Explica a estrutura em camadas com referência ao código | Navega pelo código explicando as camadas, mostra um fluxo completo da tela ao banco |
| **Duração e ritmo** | 15% | Abaixo de 5 min ou acima de 12 min | Entre 5–7 min ou 11–12 min com ritmo irregular | Entre 8–10 min com boa distribuição de tempo | Entre 8–10 min, bem distribuído entre demo, arquitetura e reflexão |
| **Reflexão sobre o processo** | 15% | Sem reflexão sobre dificuldades ou aprendizados | Menção superficial ("foi difícil mas aprendi") | Ao menos um aprendizado técnico concreto relatado | Reflexão clara sobre dificuldades reais, como foram superadas e o que faria diferente |

---

## 8. Apresentação presencial — 10%

> Data: aula de encerramento · Demo ao vivo obrigatória

### Critérios

| Critério | Peso no componente | Insatisfatório (0–4) | Regular (5–6) | Bom (7–8) | Excelente (9–10) |
|---|---|---|---|---|---|
| **Demonstração ao vivo** | 40% | Sistema não funciona ou não é demonstrado | Sistema demonstrado com falhas graves ou fluxo incompleto | Fluxo principal demonstrado sem erros críticos | Demonstração fluente, cobre múltiplos cenários, sistema evidentemente testado antes |
| **Domínio técnico** | 35% | Não consegue responder perguntas básicas sobre o próprio código | Responde com dificuldade, recorre a consultar o código para perguntas simples | Responde perguntas sobre as decisões tomadas com segurança | Explica as camadas, as decisões de design e os desafios com naturalidade e precisão |
| **Clareza da comunicação** | 25% | Apresentação desorganizada, sem contexto do problema | Contexto apresentado mas conexão com a solução confusa | Apresenta o problema, a solução e o resultado com clareza | Narrativa coesa do problema → solução → aprendizado; linguagem técnica adequada sem jargão desnecessário |

---

## Resumo: penalidades e bonificações

### Penalidades

| Situação | Desconto |
|---|---|
| Entrega de checkpoint sem commit no período da sprint | −2 pontos no checkpoint |
| Documento entregue fora do prazo (por sprint) | −1 ponto por dia de atraso, até −5 |
| Vídeo fora do intervalo de 5–12 minutos | −3 pontos no componente vídeo |
| Vídeo não entregue | Zero no componente vídeo |
| Apresentação presencial não realizada | Zero no componente + perda de 5% da nota final |
| Repositório privado ou fora do GitHub Classroom | Checkpoint não avaliado até regularização |
| Código que não compila na entrega final | Máximo 5,0 no componente código final |

### Bonificações

| Situação | Acréscimo |
|---|---|
| Implementação da extensão com Ollama (Projetos 7 ou 8) documentada no relatório com análise crítica dos prompts e limitações | Até +1,0 na nota final |
| Endpoint REST funcional além da interface JSF, documentado no PRD | Até +0,5 na nota final |

> Bonificações não ultrapassam a nota máxima de 10,0.

---

## Checklist do aluno — antes de cada entrega

Use esta lista para revisar seu trabalho antes de submeter.

### Sprint 0 — Documento de Visão
- [ ] Problema declarado com impacto e stakeholder identificados
- [ ] Capacidades listadas com escopo negativo explícito
- [ ] Dois ou mais perfis de usuário com necessidades distintas
- [ ] Restrições técnicas adaptadas ao meu projeto
- [ ] Arquivo commitado em `docs/visao.md` no repositório do Classroom

### Sprint 1 — PRD
- [ ] Personas derivadas dos perfis da Visão com mais detalhe
- [ ] Pelo menos 8 requisitos funcionais com prioridade definida
- [ ] Diagrama ER com todas as entidades e relacionamentos
- [ ] Estrutura de pacotes adaptada ao meu domínio
- [ ] Distribuição de RFs pelas 5 sprints coerente com dependências
- [ ] Projeto Maven com estrutura inicial commitado e compilando

### Checkpoints (Sprints 1–4)
- [ ] Commits frequentes ao longo da sprint (não apenas um no último dia)
- [ ] Mensagens de commit descritivas
- [ ] Progresso compatível com o planejado no PRD
- [ ] Camadas separadas corretamente no código commitado
- [ ] Entrada do diário atualizada para esta sprint em `docs/relatorio.md`
- [ ] Seção de IA da sprint preenchida com prompt, análise crítica e correções (se IA foi usada)

### Sprint 5 — Entrega final
- [ ] Todos os RFs de prioridade Alta implementados e funcionais
- [ ] Arquitetura em camadas respeitada em todo o projeto
- [ ] `docs/relatorio.md` com entradas de todas as 5 sprints
- [ ] Seção de IA preenchida com evidências (prompt, análise crítica, correções) para cada sprint relevante
- [ ] Seção 5 do relatório preenchida (resposta ao RFC, se publicado)
- [ ] Reflexão final e autoavaliação preenchidas no relatório
- [ ] Link do vídeo (8–10 min) incluído no relatório
- [ ] `README.md` com instruções de como rodar o projeto localmente
- [ ] Repositório público (ou compartilhado com o professor)

---

*Rubrica elaborada para a disciplina de Desenvolvimento com Jakarta EE.*
