package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.DisciplinaDTO;
import br.edu.geradorplanoestudos.model.entity.Disciplina;
import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.model.mapper.DisciplinaMapper;
import br.edu.geradorplanoestudos.repository.DisciplinaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class DisciplinaService {

    @Inject
    DisciplinaRepository repository;

    @Inject
    LoginService loginService;

    @Inject
    DisciplinaMapper mapper;

    @Transactional
    public DisciplinaDTO salvar(DisciplinaDTO dto) {

        Usuario usuarioLogado = getUsuarioLogado();

        Disciplina entity = mapper.toEntity(dto);
        entity.setUsuario(usuarioLogado);

        if (entity.getId() == null) {
            repository.persist(entity);
        } else {
            Disciplina existente = repository.findById(
                    entity.getId(),
                    usuarioLogado.getId()
            );

            if (existente == null) {
                throw new EntityNotFoundException("Disciplina não encontrada");
            }

            entity = repository.update(entity);
        }
        return mapper.toDTO(entity);
    }

    public DisciplinaDTO buscarPorId(Long disciplinaId) {

        Long usuarioId = getUsuarioLogado().getId();
        Disciplina entity = repository.findById(disciplinaId, usuarioId);

        if (entity == null) {
            throw new EntityNotFoundException("Disciplina não encontrada");
        }

        return mapper.toDTO(entity);
    }

    public List<DisciplinaDTO> listarTodasPorUsuarioId() {

        Long usuarioId = getUsuarioLogado().getId();

        return repository.listAllByUserId(usuarioId).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void excluir(Long disciplinaId) {

        Long usuarioId = getUsuarioLogado().getId();
        Disciplina entity = repository.findById(disciplinaId, usuarioId);

        if (entity != null) {
            repository.delete(entity);
        }
    }

    private Usuario getUsuarioLogado() {
        return loginService.getUsuarioLogado();
    }
}
