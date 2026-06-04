package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.DisponibilidadeDTO;
import br.edu.geradorplanoestudos.model.entity.Disponibilidade;
import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.model.mapper.DisponibilidadeMapper;
import br.edu.geradorplanoestudos.repository.DisponibilidadeRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import java.time.DayOfWeek;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class DisponibilidadeService {

    @Inject
    DisponibilidadeRepository repository;

    @Inject
    LoginService loginService;

    @Inject
    DisponibilidadeMapper mapper;

    @Transactional
    public DisponibilidadeDTO salvar(DisponibilidadeDTO dto) {

        Usuario usuarioLogado = getUsuarioLogado();

        List<Disponibilidade> existentes = repository.findByUsuarioId(usuarioLogado.getId());

        List<DayOfWeek> diasAgendados = existentes.stream()
                .filter(d -> !d.getId().equals(dto.id()))
                .map(Disponibilidade::getDiaSemana)
                .collect(Collectors.toList());
                
        validarNovoDia(diasAgendados, dto.diaSemana());

        Disponibilidade disponibilidade = mapper.toEntity(dto);
        if (disponibilidade.getId() == null) {
            disponibilidade.setUsuario(usuarioLogado);
            repository.persist(disponibilidade);
        } else {
            Disponibilidade existente = repository.findById(disponibilidade.getId(), getUsuarioLogadoId());

            if (existente == null) {
                throw new EntityNotFoundException("Disponibilidade não encontrada");
            }

            disponibilidade.setUsuario(usuarioLogado);
            disponibilidade = repository.update(disponibilidade);
        }
        return mapper.toDTO(disponibilidade);
    }

    public DisponibilidadeDTO buscarPorId(Long id) {
        Disponibilidade entity = repository.findById(id, getUsuarioLogadoId());

        if (entity== null) {
            throw new EntityNotFoundException("Diponibilidade não encontrada");
        }

        return mapper.toDTO(entity);
    }

    public List<DisponibilidadeDTO> buscarPorUsuarioId() {
        return repository.findByUsuarioId(getUsuarioLogadoId()).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void excluir(Long id) {
        Disponibilidade entity = repository.findById(id, getUsuarioLogadoId());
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

    private Usuario getUsuarioLogado() {
        return loginService.getUsuarioLogado();
    }

    private Long getUsuarioLogadoId() {
        return loginService.getUsuarioLogado().getId();
    }
}
