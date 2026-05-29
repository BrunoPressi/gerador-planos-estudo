package br.edu.geradorplanoestudos.integration;

import br.edu.geradorplanoestudos.service.GeradorPlanoService;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;

@QuarkusTest
public class GeradorPlanoServiceTest {

    @Inject
    GeradorPlanoService geradorPlanoService;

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
}
