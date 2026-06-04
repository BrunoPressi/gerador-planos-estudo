insert into usuarios (id, email, nome, roles, senha_hash) values (1, 'user@email.com', 'user', 'user', '$2a$12$lFfDyFA1p/RRHVpXGMbYkOF1YwV/U4.IgfcO0ZIrIzG2mqbXW7.qe');
insert into usuarios (id, email, nome, roles, senha_hash) values (2, 'admin@email.com', 'admin', 'admin', '$2a$12$A4r79k0I4qXKtsfPdA1l5uawnbsM36WEciTGT9SNwUkoyDsMajggm');
ALTER SEQUENCE usuarios_id_seq RESTART WITH 3;

insert into disciplinas (id, nome, data_prova, professor, creditos, curso, usuario_id, data_criacao) values (1, 'Desenvolvimento com Jakarta EE', '2026-06-30', 'Prof. Roberto', 4, 'Sistemas de Informação', 1, current_timestamp);
insert into disciplinas (id, nome, data_prova, professor, creditos, curso, usuario_id, data_criacao) values (2, 'Cálculo I', '2026-06-25', 'Prof. Carlos', 4, 'Sistemas de Informação', 1, current_timestamp);
insert into disciplinas (id, nome, data_prova, professor, creditos, curso, usuario_id, data_criacao) values (3, 'Engenharia de Software', '2026-07-10', 'Profa. Maria', 4, 'Sistemas de Informação', 1, current_timestamp);
ALTER SEQUENCE disciplinas_id_seq RESTART WITH 4;

insert into topicos (id, nome, descricao, disciplina_id, ordem) values (1, 'JPA e Hibernate', 'Mapeamento objeto-relacional', 1, 1);
insert into topicos (id, nome, descricao, disciplina_id, ordem) values (2, 'JSF e PrimeFaces', 'Desenvolvimento de interfaces', 1, 2);
insert into topicos (id, nome, descricao, disciplina_id, ordem) values (3, 'CDI', 'Injeção de dependências', 1, 3);
insert into topicos (id, nome, descricao, disciplina_id, ordem) values (4, 'Segurança com Elytron', 'Autenticação e autorização', 1, 4);

insert into topicos (id, nome, descricao, disciplina_id, ordem) values (5, 'Limites', 'Conceito e cálculo de limites', 2, 1);
insert into topicos (id, nome, descricao, disciplina_id, ordem) values (6, 'Derivadas', 'Regras de derivação', 2, 2);
insert into topicos (id, nome, descricao, disciplina_id, ordem) values (7, 'Integrais', 'Integrais definidas e indefinidas', 2, 3);

insert into topicos (id, nome, descricao, disciplina_id, ordem) values (8, 'Requisitos', 'Engenharia de requisitos', 3, 1);
insert into topicos (id, nome, descricao, disciplina_id, ordem) values (9, 'Design Patterns', 'Padrões de projeto', 3, 2);
insert into topicos (id, nome, descricao, disciplina_id, ordem) values (10, 'Testes de Software', 'Testes unitários e de integração', 3, 3);
ALTER SEQUENCE topicos_id_seq RESTART WITH 11;

insert into disponibilidades (id, horas_disponiveis, dia_semana, usuario_id) values (1, 2.0, 'MONDAY', 1);
insert into disponibilidades (id, horas_disponiveis, dia_semana, usuario_id) values (2, 2.0, 'TUESDAY', 1);
insert into disponibilidades (id, horas_disponiveis, dia_semana, usuario_id) values (3, 3.5, 'WEDNESDAY', 1);
insert into disponibilidades (id, horas_disponiveis, dia_semana, usuario_id) values (4, 2.5, 'THURSDAY', 1);
insert into disponibilidades (id, horas_disponiveis, dia_semana, usuario_id) values (5, 2.5, 'FRIDAY', 1);
ALTER SEQUENCE disponibilidades_id_seq RESTART WITH 99;