package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.DisponibilidadeDTO;
import br.edu.geradorplanoestudos.model.entity.Disponibilidade;
import br.edu.geradorplanoestudos.model.mapper.DisponibilidadeMapper;
import br.edu.geradorplanoestudos.repository.DisponibilidadeRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.DayOfWeek;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class DisponibilidadeService {

    @Inject
    DisponibilidadeRepository repository;

    @Inject
    DisponibilidadeMapper mapper;

    @Transactional
    public DisponibilidadeDTO salvar(DisponibilidadeDTO dto) {
        // Mock do usuário para o MVP, uma vez que a Fase 2 (Usuario) está pendente/ignorada
        Long usuarioId = dto.usuarioId() != null ? dto.usuarioId() : 1L;
        
        DisponibilidadeDTO dtoValidado = new DisponibilidadeDTO(
                dto.id(), dto.diaSemana(), dto.horasDisponiveis(), usuarioId
        );

        List<Disponibilidade> existentes = repository.findByUsuarioId(usuarioId);
        List<DayOfWeek> diasAgendados = existentes.stream()
                .filter(d -> !d.getId().equals(dtoValidado.id()))
                .map(Disponibilidade::getDiaSemana)
                .collect(Collectors.toList());
                
        validarNovoDia(diasAgendados, dtoValidado.diaSemana());

        Disponibilidade entity = mapper.toEntity(dtoValidado);
        if (entity.getId() == null) {
            repository.persist(entity);
        } else {
            entity = repository.update(entity);
        }
        return mapper.toDTO(entity);
    }

    public DisponibilidadeDTO buscarPorId(Long id) {
        Disponibilidade entity = repository.findById(id);
        return entity != null ? mapper.toDTO(entity) : null;
    }

    public List<DisponibilidadeDTO> buscarPorUsuarioId(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void excluir(Long id) {
        Disponibilidade entity = repository.findById(id);
        if (entity != null) {
            repository.delete(entity);
        }
    }
    
    /**
     * Valida regra de negócio: um usuário não pode ter mais de uma entrada 
     * para o mesmo dia da semana.
     */
    private void validarNovoDia(List<DayOfWeek> diasAgendados, DayOfWeek novoDia) {
        if (diasAgendados.contains(novoDia)) {
            throw new IllegalArgumentException("Um usuário não pode ter mais de uma entrada para o mesmo dia da semana.");
        }
    }
}
