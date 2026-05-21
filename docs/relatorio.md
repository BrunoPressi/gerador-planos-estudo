# Relatório Técnico de Desenvolvimento

> **Instruções:** Este documento é um diário técnico atualizado ao longo de todas as sprints. Registre decisões, dificuldades, ferramentas e uso de IA à medida que o projeto avança — não deixe para preencher tudo no final. O processo importa tanto quanto o resultado.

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
| IntelliJ          | 2024.1.2 | Ambiente de desenvolvimento         |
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
| _(GitHub Copilot)_     | Education      | Agente de IA para o Spec-Kit                   |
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
- Objetivo da tarefa:
- Arquivos / artefatos impactados:

**2. Evidência de prompt**
- Ferramenta:
- Data:
- Prompt utilizado:
  ```
  (cole aqui o prompt principal)
  ```
- Trecho da resposta aproveitado:
  ```
  (cole o trecho de código ou texto gerado que foi usado)
  ```

**3. Análise crítica da resposta**
- O que a IA acertou tecnicamente:
- O que estava incorreto ou incompleto:
- Riscos identificados:
- Decisão final e justificativa:

**4. Correções e adaptações realizadas**
- Mudanças feitas manualmente:
- Por que foram necessárias:
- Evidência no repositório (commit ou arquivo):
- Como validou:

---

#### Sprint 3

**1. Contexto da tarefa**
- Objetivo da tarefa:
- Arquivos / artefatos impactados:

**2. Evidência de prompt**
- Ferramenta:
- Data:
- Prompt utilizado:
  ```
  (cole aqui o prompt principal)
  ```
- Trecho da resposta aproveitado:
  ```
  (cole o trecho de código ou texto gerado que foi usado)
  ```

**3. Análise crítica da resposta**
- O que a IA acertou tecnicamente:
- O que estava incorreto ou incompleto:
- Riscos identificados:
- Decisão final e justificativa:

**4. Correções e adaptações realizadas**
- Mudanças feitas manualmente:
- Por que foram necessárias:
- Evidência no repositório (commit ou arquivo):
- Como validou:

---

#### Sprint 4

**1. Contexto da tarefa**
- Objetivo da tarefa:
- Arquivos / artefatos impactados:

**2. Evidência de prompt**
- Ferramenta:
- Data:
- Prompt utilizado:
  ```
  (cole aqui o prompt principal)
  ```
- Trecho da resposta aproveitado:
  ```
  (cole o trecho de código ou texto gerado que foi usado)
  ```

**3. Análise crítica da resposta**
- O que a IA acertou tecnicamente:
- O que estava incorreto ou incompleto:
- Riscos identificados:
- Decisão final e justificativa:

**4. Correções e adaptações realizadas**
- Mudanças feitas manualmente:
- Por que foram necessárias:
- Evidência no repositório (commit ou arquivo):
- Como validou:

---

#### Sprint 5

**1. Contexto da tarefa**
- Objetivo da tarefa:
- Arquivos / artefatos impactados:

**2. Evidência de prompt**
- Ferramenta:
- Data:
- Prompt utilizado:
  ```
  (cole aqui o prompt principal)
  ```
- Trecho da resposta aproveitado:
  ```
  (cole o trecho de código ou texto gerado que foi usado)
  ```

**3. Análise crítica da resposta**
- O que a IA acertou tecnicamente:
- O que estava incorreto ou incompleto:
- Riscos identificados:
- Decisão final e justificativa:

**4. Correções e adaptações realizadas**
- Mudanças feitas manualmente:
- Por que foram necessárias:
- Evidência no repositório (commit ou arquivo):
- Como validou:

---

### 2.3 Reflexão final sobre o uso de IA

> Em um parágrafo, reflita: a IA acelerou o desenvolvimento? Em quais partes ela foi mais útil? Onde ela atrapalhou ou gerou código que precisou ser refeito? O que você aprendeu sobre como usar IA de forma eficiente e responsável?

---

## 3. Diário de desenvolvimento por sprint

> Para cada sprint, registre o que foi feito, as decisões tomadas e os problemas enfrentados. Seja específico — evite entradas genéricas como "trabalhei no sistema".

---

### Sprint 1

**Período:** de ___ a ___  
**Objetivo da sprint:**

#### 3.1.1 O que foi desenvolvido

> Liste as tarefas concluídas com uma breve descrição do que cada uma envolveu.

- 
- 

#### 3.1.2 Decisões técnicas tomadas

> Para cada decisão relevante, registre o que foi decidido e **por quê**. Se a decisão desviou do padrão de aula, justifique com argumento técnico.

| Decisão | Alternativas consideradas | Justificativa | Risco ou consequência |
|---|---|---|---|
| | | | |

#### 3.1.3 Dificuldades encontradas

> Descreva os problemas técnicos enfrentados. Para cada um, registre também a solução adotada.

| Problema | Como foi resolvido |
|---|---|
| | |

#### 3.1.4 O que ficou para a próxima sprint

- 
- 

---

### Sprint 2

**Período:** de ___ a ___  
**Objetivo da sprint:**

#### 3.2.1 O que foi desenvolvido

- 
- 

#### 3.2.2 Decisões técnicas tomadas

| Decisão | Alternativas consideradas | Justificativa | Risco ou consequência |
|---|---|---|---|
| | | | |

#### 3.2.3 Dificuldades encontradas

| Problema | Como foi resolvido |
|---|---|
| | |

#### 3.2.4 O que ficou para a próxima sprint

- 
- 

---

### Sprint 3

**Período:** de ___ a ___  
**Objetivo da sprint:**

#### 3.3.1 O que foi desenvolvido

- 
- 

#### 3.3.2 Decisões técnicas tomadas

| Decisão | Alternativas consideradas | Justificativa | Risco ou consequência |
|---|---|---|---|
| | | | |

#### 3.3.3 Dificuldades encontradas

| Problema | Como foi resolvido |
|---|---|
| | |

#### 3.3.4 O que ficou para a próxima sprint

- 
- 

---

### Sprint 4

**Período:** de ___ a ___  
**Objetivo da sprint:**

#### 3.4.1 O que foi desenvolvido

- 
- 

#### 3.4.2 Decisões técnicas tomadas

| Decisão | Alternativas consideradas | Justificativa | Risco ou consequência |
|---|---|---|---|
| | | | |

#### 3.4.3 Dificuldades encontradas

| Problema | Como foi resolvido |
|---|---|
| | |

#### 3.4.4 O que ficou para a próxima sprint

- 
- 

---

### Sprint 5

**Período:** de ___ a ___  
**Objetivo da sprint:**

#### 3.5.1 O que foi desenvolvido

- 
- 

#### 3.5.2 Decisões técnicas tomadas

| Decisão | Alternativas consideradas | Justificativa | Risco ou consequência |
|---|---|---|---|
| | | | |

#### 3.5.3 Dificuldades encontradas

| Problema | Como foi resolvido |
|---|---|
| | |

## 4. Arquitetura — decisões e evolução

> Registre aqui as decisões de arquitetura mais importantes do projeto e como a arquitetura evoluiu ao longo das sprints.

### 4.1 Estrutura de pacotes adotada

> Descreva a organização final do projeto e se ela mudou em relação ao planejado no PRD.

### 4.2 Decisões que desviaram do padrão de aula

> Se você adotou alguma abordagem diferente da arquitetura em camadas ensinada em aula, descreva aqui e **justifique com argumentos técnicos**.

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

| Versão | Data | Descrição |
|---|---|---|
| 0.1 | | Criação do documento (Sprint 1) |
| 0.2 | | Atualizado após Sprint 2 |
| 0.3 | | Atualizado após Sprint 3 |
| 0.4 | | Atualizado após Sprint 4 |
| 1.0 | | Versão final |
