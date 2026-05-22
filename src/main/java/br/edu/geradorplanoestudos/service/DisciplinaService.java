package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.DisciplinaDTO;
import br.edu.geradorplanoestudos.model.entity.Disciplina;
import br.edu.geradorplanoestudos.model.mapper.DisciplinaMapper;
import br.edu.geradorplanoestudos.repository.DisciplinaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class DisciplinaService {

    @Inject
    DisciplinaRepository repository;

    @Inject
    DisciplinaMapper mapper;

    @Transactional
    public DisciplinaDTO salvar(DisciplinaDTO dto) {
        Disciplina entity = mapper.toEntity(dto);
        if (entity.getId() == null) {
            repository.persist(entity);
        } else {
            entity = repository.update(entity);
        }
        return mapper.toDTO(entity);
    }

    public DisciplinaDTO buscarPorId(Long id) {
        Disciplina entity = repository.findById(id);
        return entity != null ? mapper.toDTO(entity) : null;
    }

    public List<DisciplinaDTO> listarTodas() {
        return repository.listAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void excluir(Long id) {
        Disciplina entity = repository.findById(id);
        if (entity != null) {
            repository.delete(entity);
        }
    }
}
