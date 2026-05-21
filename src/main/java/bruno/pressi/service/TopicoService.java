package bruno.pressi.service;

import bruno.pressi.model.dto.TopicoDTO;
import bruno.pressi.model.entity.Topico;
import bruno.pressi.model.mapper.TopicoMapper;
import bruno.pressi.repository.TopicoRepository;
import bruno.pressi.repository.DisciplinaRepository;
import bruno.pressi.model.entity.Disciplina;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class TopicoService {

    @Inject
    TopicoRepository repository;

    @Inject
    DisciplinaRepository disciplinaRepository;

    @Inject
    TopicoMapper mapper;

    @Transactional
    public TopicoDTO salvar(Long disciplinaId, TopicoDTO dto) {
        Disciplina disciplina = disciplinaRepository.findById(disciplinaId);
        if (disciplina == null) {
            throw new IllegalArgumentException("Disciplina não encontrada");
        }

        Topico entity = mapper.toEntity(dto);
        entity.setDisciplina(disciplina);

        if (entity.getId() == null) {
            repository.persist(entity);
        } else {
            entity = repository.update(entity);
        }
        return mapper.toDTO(entity);
    }

    public List<TopicoDTO> listarPorDisciplina(Long disciplinaId) {
        return repository.findByDisciplina(disciplinaId).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public TopicoDTO buscarPorId(Long id) {
        Topico entity = repository.findById(id);
        return entity != null ? mapper.toDTO(entity) : null;
    }

    @Transactional
    public void excluir(Long id) {
        Topico entity = repository.findById(id);
        if (entity != null) {
            repository.delete(entity);
        }
    }
}
