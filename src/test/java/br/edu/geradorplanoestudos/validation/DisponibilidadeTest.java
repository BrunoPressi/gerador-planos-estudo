package br.edu.geradorplanoestudos.validation;

import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DisponibilidadeTest {

    @Test
    public void testValidarUnicidadeDiaDaSemana_Valido() {
        // Arrange
        List<DayOfWeek> diasAgendados = Arrays.asList(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY);
        DayOfWeek novoDia = DayOfWeek.TUESDAY;

        // Act & Assert
        assertDoesNotThrow(() -> validarNovoDia(diasAgendados, novoDia));
    }

    @Test
    public void testValidarUnicidadeDiaDaSemana_Invalido_DiaDuplicado() {
        // Arrange
        List<DayOfWeek> diasAgendados = Arrays.asList(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY);
        DayOfWeek novoDia = DayOfWeek.WEDNESDAY; // Dia duplicado

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> validarNovoDia(diasAgendados, novoDia));
        assertEquals("Um usuário não pode ter mais de uma entrada para o mesmo dia da semana.", exception.getMessage());
    }

    /**
     * Simula a lógica de validação da regra de negócio.
     * Na implementação real (Fase 4, T020), essa lógica residirá no DisponibilidadeService.
     * Garante que um usuário não tenha mais de uma entrada para o mesmo dia da semana.
     */
    private void validarNovoDia(List<DayOfWeek> diasAgendados, DayOfWeek novoDia) {
        if (diasAgendados.contains(novoDia)) {
            throw new IllegalArgumentException("Um usuário não pode ter mais de uma entrada para o mesmo dia da semana.");
        }
    }
}
