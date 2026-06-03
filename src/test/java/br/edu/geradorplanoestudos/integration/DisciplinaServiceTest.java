package br.edu.geradorplanoestudos.integration;

import br.edu.geradorplanoestudos.model.dto.DisciplinaDTO;
import br.edu.geradorplanoestudos.model.dto.TopicoDTO;
import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.service.DisciplinaService;
import br.edu.geradorplanoestudos.service.TopicoService;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;

@QuarkusTest
public class DisciplinaServiceTest {

    @Inject
    DisciplinaService disciplinaService;

    @Inject
    TopicoService topicoService;

    @Inject
    jakarta.persistence.EntityManager em;

    private static final Usuario USUARIO = new Usuario(1L, "test", "test@email.com", "test", "hash123");

    @Test
    public void testCriarEDeletarDisciplinaComTopicos() {
        // 1. Criar Disciplina
        DisciplinaDTO nova = new DisciplinaDTO(null, "Cálculo I", LocalDate.now().plusMonths(2), "Prof. Gauss", 4, "Engenharia", USUARIO, null);
        DisciplinaDTO salva = disciplinaService.salvar(nova);

        Assertions.assertNotNull(salva.id());
        Assertions.assertEquals("Cálculo I", salva.nome());

        // 2. Adicionar Tópicos
        TopicoDTO t1 = new TopicoDTO(null, "Derivadas", "Regras de derivação", 1);
        TopicoDTO t2 = new TopicoDTO(null, "Integrais", "Integrais definidas", 2);

        topicoService.salvar(salva.id(), t1);
        topicoService.salvar(salva.id(), t2);

        // 3. Verificar Tópicos
        List<TopicoDTO> topicos = topicoService.listarPorDisciplina(salva.id());
        Assertions.assertEquals(2, topicos.size());
        Assertions.assertTrue(topicos.stream().anyMatch(t -> t.nome().equals("Derivadas")));

        // 4. Excluir Disciplina (Deve excluir tópicos por cascade)
        disciplinaService.excluir(salva.id());
        
        // Limpar o cache do EntityManager para forçar busca no banco
        em.clear();

        Assertions.assertNull(disciplinaService.buscarPorId(salva.id()));
        Assertions.assertTrue(topicoService.listarPorDisciplina(salva.id()).isEmpty());
    }

    @Test
    public void testListarDisciplinas() {
        DisciplinaDTO d1 = new DisciplinaDTO(null, "Física I", LocalDate.now().plusMonths(1), null, null, null, USUARIO, null);
        disciplinaService.salvar(d1);

        List<DisciplinaDTO> lista = disciplinaService.listarTodasPorUsuarioId(USUARIO.getId());
        Assertions.assertFalse(lista.isEmpty());
        Assertions.assertTrue(lista.stream().anyMatch(d -> d.nome().equals("Física I")));
    }
}
