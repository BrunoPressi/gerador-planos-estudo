# Documento de Visão

---

## Identificação

| Campo | Valor                          |
|---|--------------------------------|
| **Nome do projeto** | Gerador de Planos de Estudo    |
| **Aluno** | Bruno Pressi                   |
| **Disciplina** | Desenvolvimento com Jakarta EE |
| **Data de criação** | 07/05/2026                     |
| **Última atualização** | 13/05/2026                     |
| **Versão** | 1.2                            |

---

## 1. Introdução

### 1.1 Propósito do documento

Este documento descreve a visão do projeto Gerador de Planos de Estudo, seu contexto de negócio, os principais usuários
e o escopo de alto nível. Destina-se ao professor orientador e serve como base para o PRD.

### 1.2 Escopo do produto

**O sistema irá:**
- Permitir o registro de novos usuários com e-mail e senha.
- Permitir a autenticação (login) de usuários registrados.
- Garantir que cada usuário só possa ver e gerenciar seus próprios planos de estudo.
- Permitir que o aluno cadastre as suas disciplinas.
- Permitir que o aluno cadastre tópicos da respectiva disciplina.
- Permitir que o aluno cadastre datas de provas.
- Permitir que o aluno cadastre a sua disponibilidade de horas diárias.
- Organizar automaticamente os tópicos das disciplinas ao longo dos dias até a prova.
- Implementar lógica de ciclo de revisão de tópicos já estudados anteriormente.
- Gerar plano dinâmico de estudos.
- Permitir que o aluno marque sessões de estudo como concluídas.
- Recalcular o plano de estudos conforme o progresso ou em caso de atraso de sessões.
- Exibir num dashboard informações como: sessões do dia, dias de estudo consecutivos e % de conclusão por disciplina.

**O sistema não irá (fora do escopo):**
- Permitir que um usuário (role `USER`) veja ou edite os planos de estudo de outro usuário.
- Permitir que o aluno organize o seu cronograma de estudos manualmente.
- Permitir que o aluno faça resumos de tópicos de disciplinas.
- Permitir a edição da estrutura do dashboard.
- Fornecer dicas de estudo sobre tópicos cadastrados.
- Cronometrar o tempo de cada sessão de estudo.
- Avaliar a evolução do aprendizado do aluno.

### 1.3 Definições e siglas

| Termo | Definição |
|---|---|
| **Sessão de Estudo** | Um bloco de tempo dedicado ao estudo de um tópico específico, gerado pelo sistema. |
| **Role** | Perfil de permissão de um usuário no sistema, definindo o que ele pode acessar e fazer. |
| **USER** | Role padrão para usuários que gerenciam seus próprios planos de estudo. |
| **ADMIN** | Role com permissões elevadas para gerenciamento e monitoramento do sistema. |
| **Plano Dinâmico** | O cronograma de estudos que se ajusta automaticamente com base no progresso do aluno e em imprevistos. |
| **Ciclo de Revisão** | Lógica do sistema que agenda novamente tópicos já estudados em intervalos específicos para reforçar o aprendizado. |

---

## 2. Posicionamento

### 2.1 Declaração do problema

| Campo | Descrição                                                                                                                             |
|---|---------------------------------------------------------------------------------------------------------------------------------------|
| **O problema de** | _Alto tempo gasto criando e organizando manualmente planos de estudo_                                                                 |
| **Afeta** | _Alunos, professores, estudantes de concurso/vestibulares e autodidatas_                                                              |
| **Cujo impacto é** | _Desorganização, baixa produtividade e dificuldade para estudar, afetando o desempenho acadêmico do estudante_                        |
| **Uma solução adequada seria** | _Um sistema que gere e organize automaticamente cronogramas de estudo com base em critérios e disponibilidade definidos pelo usuário_ |

### 2.2 Declaração de posição do produto

- **Para** _Alunos, professores, estudantes de concurso/vestibulares e autodidatas_
- **Que** _Buscam automatizar o processo de criar e organizar os seus planos de estudos_
- **O** _Gerador de Planos de Estudos_
- **É** _Para a área da educação_
- **Que** _Elimina o alto tempo gasto criando e gerenciando manualmente planos de estudos, permitindo foco maior no aprendizado_
- **Diferente de** _Métodos manuais (papel/planilhas) e agendas estáticas que não se adaptam a imprevistos_
- **Nosso produto** _Oferece a criação e organização de planos de estudos personalizados e dinâmicos para cada usuário_

---

## 3. Partes interessadas (Stakeholders)

| Stakeholder | Papel | Interesse no sistema |
|---|---|---|
| **Estudantes** | Usuário Final | Organizar seus estudos de forma eficiente, melhorar o desempenho e reduzir o tempo gasto com planejamento. |
| **Professor da Disciplina** | Avaliador | Avaliar a aplicação dos conceitos de Jakarta EE e a qualidade do software desenvolvido. |
| **Bruno Pressi** | Desenvolvedor | Aplicar os conhecimentos da disciplina, construir um portfólio e entregar um projeto funcional e de qualidade. |
| **Administrador do Sistema** | Gestor do Sistema | Monitorar o uso do sistema, gerenciar usuários (se necessário) e garantir a integridade dos dados. |

---

## 4. Descrição dos usuários

### 4.1 Perfil: Estudante Universitário

| Campo | Descrição |
|---|---|
| **Descrição** | João é um estudante de Engenharia de Software que cursa várias disciplinas complexas simultaneamente. Ele tem uma rotina agitada, com aulas, trabalhos e atividades extracurriculares. |
| **Responsabilidades** | Precisa ser aprovado em todas as disciplinas, entregar projetos no prazo e se preparar para provas e exames. |
| **Nível técnico** | Intermediário (confortável com o uso de aplicativos web e mobile). |
| **Frequência de uso** | Diário (para consultar o plano do dia e marcar tarefas como concluídas). |
| **Principal necessidade** | Uma ferramenta que organize seus estudos de forma automática, considerando as datas das provas de múltiplas disciplinas e sua pouca disponibilidade de tempo. |

### 4.2 Perfil: Concurseiro

| Campo | Descrição |
|---|---|
| **Descrição** | Maria decidiu estudar para um concurso público de alta concorrência. Ela não trabalha e pode se dedicar integralmente aos estudos, mas o edital é extenso e ela não sabe por onde começar a organizar o conteúdo. |
| **Responsabilidades** | Cobrir todo o conteúdo do edital antes da data da prova, realizando revisões periódicas para não esquecer a matéria. |
| **Nível técnico** | Básico (usa a internet para pesquisa e redes sociais, mas não tem muita familiaridade com ferramentas complexas). |
| **Frequência de uso** | Diário (o plano de estudos é o guia principal para o seu dia). |
| **Principal necessidade** | Um plano estruturado que distribua um grande volume de tópicos ao longo do tempo e que inclua uma metodologia de revisão para garantir a fixação do conteúdo. |

### 4.3 Perfil: O Autodidata em Transição de Carreira

| Campo | Descrição |
|---|---|
| **Descrição** | Carlos trabalha em uma área administrativa, mas deseja migrar para a área de tecnologia como Analista de Dados. Ele se inscreveu em várias plataformas de cursos online (Alura, Coursera) e precisa de um plano para organizar o vasto conteúdo que precisa aprender (SQL, Python, Power BI, Estatística). |
| **Responsabilidades** | Conciliar o trabalho atual com os estudos, manter a disciplina sem a pressão de um prazo externo e construir um portfólio de projetos para comprovar suas novas habilidades. |
| **Nível técnico** | Intermediário (acostumado a usar plataformas de e-learning e ferramentas digitais). |
| **Frequência de uso** | Diário (para manter o ritmo e a motivação, já que não há um professor ou prova cobrando-o). |
| **Principal necessidade** | Uma ferramenta que transforme uma lista de tópicos e habilidades desejadas em um roteiro de aprendizado de longo prazo. Ele precisa de um sistema que crie uma estrutura e o ajude a medir o progresso em direção a um objetivo de carreira, não a uma data de prova. |

### 4.4 Perfil: Administrador

| Campo | Descrição |
|---|---|
| **Descrição** | Ana é a desenvolvedora e mantenedora do sistema. Ela precisa de acesso para monitorar a saúde da aplicação e gerenciar dados em casos excepcionais (ex: um usuário que perdeu acesso à sua conta). |
| **Responsabilidades** | Garantir o bom funcionamento do sistema, visualizar estatísticas de uso agregado (sem ver dados privados) e, eventualmente, desativar contas problemáticas. |
| **Nível técnico** | Avançado. |
| **Frequência de uso** | Eventual (para tarefas de manutenção ou suporte). |
| **Principal necessidade** | Uma visão geral do sistema e ferramentas para gerenciar usuários e configurações globais, sem interferir na privacidade dos usuários comuns. |

---

## 5. Visão geral do produto

### 5.1 Perspectiva do produto

O Gerador de Planos de Estudo é um sistema web **multi-usuário**, desenvolvido para ser uma solução moderna e automatizada para o planejamento de estudos. Cada usuário possui uma área isolada, garantindo a privacidade e a segregação de seus dados. Ele substitui processos manuais e ineficientes, como o uso de agendas de papel ou planilhas, que não se adaptam dinamicamente às necessidades do estudante. O sistema não depende de integrações com sistemas externos em sua versão inicial.

### 5.2 Capacidades principais

| #   | Capacidade | Descrição resumida |
|-----|---|---|
| C01 | **Gerenciamento de Acesso** | Permite o registro, login e gerenciamento de perfis de usuário (USER, ADMIN), garantindo que os dados sejam acessados apenas por usuários autorizados. |
| C02 | **Gerenciamento Acadêmico** | Permite ao usuário cadastrar e gerenciar suas disciplinas, os tópicos de estudo de cada uma e as datas de avaliação. |
| C03 | **Configuração do Plano** | Permite ao usuário definir sua disponibilidade de horários para estudo em cada dia da semana. |
| C04 | **Geração e Visualização do Plano** | Gera e exibe um cronograma diário de estudos de forma inteligente, distribuindo os tópicos e incluindo revisões. |
| C05 | **Acompanhamento de Progresso** | Permite ao usuário marcar sessões como concluídas, recalcular o plano em caso de atrasos e visualizar seu progresso em um dashboard. |

### 5.3 Suposições e dependências

**Suposições:**
- O usuário possui acesso à internet e a um navegador web moderno para utilizar o sistema.
- O usuário fornecerá informações precisas sobre suas disciplinas, tópicos e disponibilidade, pois a qualidade do plano gerado depende desses dados.

**Dependências:**
- O sistema depende da disponibilidade do servidor de hospedagem (nuvem ou local) para estar acessível.
- O funcionamento correto do sistema depende das tecnologias do ecossistema Jakarta EE (CDI, JPA, JSF) e do Quarkus.

---

## 6. Restrições

| Tipo | Restrição |
|---|---|
| Tecnologia | Jakarta EE + JSF + JPA + CDI + PostgreSQL + Maven + Quarkus |
| Arquitetura | Arquitetura em camadas (Presentation / Service / Repository / Entity) |
| Controle de versão | GitHub Classroom obrigatório |
| Prazo | 5 sprints de desenvolvimento + apresentação |
| Documentação | Markdown |
| UI | Uso obrigatório da biblioteca de componentes PrimeFaces para a construção da interface de usuário. |
| Segurança | Autenticação e autorização devem ser gerenciadas com `quarkus-elytron-security-jpa`, garantindo o controle de acesso baseado em roles. |

---

## 7. Qualidade

| Atributo | Relevância para este sistema                                                                                                                                                                                     |
|---|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Segurança** | Como o sistema armazenará dados pessoais de planejamento, é fundamental garantir que apenas o usuário autenticado possa acessar suas próprias informações. A segurança protege a privacidade do usuário e a integridade dos dados contra acessos não autorizados. |
| **Usabilidade** | O sistema deve ser intuitivo e fácil de usar. O processo de cadastrar disciplinas, tópicos e disponibilidade deve ser simples, para que o usuário não gaste mais tempo configurando o plano do que estudando.    |
| **Confiabilidade / Correção** | A lógica de geração do plano é o coração do sistema. Ele deve ser confiável e gerar um cronograma correto e factível, distribuindo os tópicos e as revisões de forma inteligente, sem falhas ou inconsistências. |
| **Manutenibilidade** | O código deve ser limpo, bem documentado e seguir a arquitetura em camadas definida. Isso facilita futuras manutenções ou evoluções.                                                                             |

---

## 8. Histórico de revisões

| Versão | Data       | Autor        | Descrição da alteração               |
|--------|------------|--------------|--------------------------------------|
| 1.0    | 11/05/2026 | Bruno Pressi | Versão inicial do documento.         |
| 1.1    | 13/05/2026 | Bruno Pressi | Adição de um novo perfil de usuário. |
| 1.2    | 13/05/2026 | Bruno Pressi | Adição de requisitos de segurança (login, registro, roles) e transformação para sistema multi-usuário. |
