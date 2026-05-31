package br.edu.geradorplanoestudos.integration;

import br.edu.geradorplanoestudos.model.entity.Disciplina;
import br.edu.geradorplanoestudos.model.entity.Disponibilidade;
import br.edu.geradorplanoestudos.model.entity.SessaoEstudo;
import br.edu.geradorplanoestudos.model.entity.Topico;
import br.edu.geradorplanoestudos.repository.DisciplinaRepository;
import br.edu.geradorplanoestudos.repository.DisponibilidadeRepository;
import br.edu.geradorplanoestudos.repository.PlanoEstudoRepository;
import br.edu.geradorplanoestudos.repository.SessaoEstudoRepository;
import br.edu.geradorplanoestudos.service.GeradorPlanoService;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@QuarkusTest
public class GeradorPlanoServiceTest {

    @Inject
    GeradorPlanoService geradorPlanoService;
    @Inject
    DisciplinaRepository disciplinaRepository;
    @Inject
    DisponibilidadeRepository disponibilidadeRepository;
    @Inject
    SessaoEstudoRepository sessaoEstudoRepository;
    @Inject
    PlanoEstudoRepository planoEstudoRepository;
    @Inject
    EntityManager em;

    // --- Test Setup ---
    private static final Long USUARIO_ID = 1L;
    private static final LocalDate DATA_INICIO = LocalDate.of(2026, 6, 1);

    @BeforeEach
    @Transactional
    void setupDatabase() {
        // Clean up database before each test to ensure isolation
        em.createQuery("DELETE FROM SessaoEstudo").executeUpdate();
        em.createQuery("DELETE FROM PlanoEstudo").executeUpdate();
        em.createQuery("DELETE FROM Topico").executeUpdate();
        em.createQuery("DELETE FROM Disciplina").executeUpdate();
        em.createQuery("DELETE FROM Disponibilidade").executeUpdate();
    }


    @Test
    public void testCalcularDatasRevisao_SpacedRepetition() {
        // Arrange
        LocalDate dataInicial = LocalDate.of(2026, 6, 1); // 01/06/2026

        // Act
        List<LocalDate> revisoes = geradorPlanoService.calcularDatasRevisao(dataInicial);

        // Assert
        Assertions.assertEquals(4, revisoes.size(), "Devem ser geradas exatas 4 datas de revisão");

        // Verifica a projeção das janelas de repetição espaçada (D+1, D+7, D+15, D+30)
        Assertions.assertEquals(LocalDate.of(2026, 6, 2), revisoes.get(0), "Primeira revisão deve ser D+1");
        Assertions.assertEquals(LocalDate.of(2026, 6, 8), revisoes.get(1), "Segunda revisão deve ser D+7");
        Assertions.assertEquals(LocalDate.of(2026, 6, 16), revisoes.get(2), "Terceira revisão deve ser D+15");
        Assertions.assertEquals(LocalDate.of(2026, 7, 1), revisoes.get(3), "Quarta revisão deve ser D+30");
    }

    @Test
    @Transactional
    public void testGerarPlano_ComPlanoExistente_NaoDeveSobreporSessoes() {
        // Arrange

        // 1. Criar disponibilidade: 2h por dia (120 min)
        final double horasPorDia = 2.0;
        Stream.of(DayOfWeek.values()).forEach(dia -> {
            disponibilidadeRepository.persist(new Disponibilidade(dia, horasPorDia, USUARIO_ID));
        });

        // 2. Criar disciplina e tópicos
        Disciplina disciplina = new Disciplina("Cálculo I", DATA_INICIO.plusMonths(2));
        
        Topico topico1 = new Topico("Limites", disciplina);
        topico1.setOrdem(1);
        disciplina.addTopico(topico1);

        Topico topico2 = new Topico("Derivadas", disciplina);
        topico2.setOrdem(2);
        disciplina.addTopico(topico2);
        
        disciplinaRepository.persist(disciplina);
        List<Long> disciplinaIds = List.of(disciplina.getId());

        // Act

        // 3. Gerar o primeiro plano
        geradorPlanoService.gerarPlano("Plano de Estudos A", DATA_INICIO, disciplinaIds, USUARIO_ID);

        // 4. Gerar o segundo plano
        geradorPlanoService.gerarPlano("Plano de Estudos B", DATA_INICIO, disciplinaIds, USUARIO_ID);

        // Assert

        // 5. Verificar se a capacidade diária não foi excedida
        List<SessaoEstudo> todasAsSessoes = sessaoEstudoRepository.findAllByUsuarioId(USUARIO_ID);
        Assertions.assertFalse(todasAsSessoes.isEmpty(), "Deveriam existir sessões de estudo para o usuário.");

        // Agrupar sessoes por data e somar as durações
        Map<LocalDate, Integer> minutosOcupadosPorDia = todasAsSessoes.stream()
                .collect(Collectors.groupingBy(
                        SessaoEstudo::getDataAgendada,
                        Collectors.summingInt(SessaoEstudo::getDuracaoMinutos)
                ));

        // Verificar cada dia agendado
        int capacidadeDiariaMinutos = (int) (horasPorDia * 60);
        for (Map.Entry<LocalDate, Integer> entry : minutosOcupadosPorDia.entrySet()) {
            LocalDate dia = entry.getKey();
            int minutosNoDia = entry.getValue();
            Assertions.assertTrue(minutosNoDia <= capacidadeDiariaMinutos,
                    String.format("Excedeu a capacidade no dia %s. Agendado: %d min, Capacidade: %d min",
                            dia, minutosNoDia, capacidadeDiariaMinutos));
        }

        // 6. Verificar a quantidade de sessoes.
        // 2 tópicos -> 2 sessoes iniciais + 8 revisoes = 10 sessoes por plano
        // 2 planos -> 20 sessoes no total.
        final int sessoesPorTopico = 1 + 4; // 1 inicial + 4 revisões
        final int totalTopicos = 2;
        final int totalPlanos = 2;
        final int expectedSessoes = totalTopicos * sessoesPorTopico * totalPlanos;
        Assertions.assertEquals(expectedSessoes, todasAsSessoes.size(), "O número total de sessões geradas para os dois planos está incorreto.");
    }
}
