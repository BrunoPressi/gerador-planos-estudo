package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.TopicoDTO;
import br.edu.geradorplanoestudos.model.entity.Topico;
import br.edu.geradorplanoestudos.model.entity.Usuario;
import br.edu.geradorplanoestudos.model.mapper.TopicoMapper;
import br.edu.geradorplanoestudos.repository.TopicoRepository;
import br.edu.geradorplanoestudos.repository.DisciplinaRepository;
import br.edu.geradorplanoestudos.model.entity.Disciplina;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class TopicoService {

    @Inject
    TopicoRepository topicoRepository;

    @Inject
    DisciplinaRepository disciplinaRepository;

    @Inject
    LoginService loginService;

    @Inject
    TopicoMapper mapper;

    @Transactional
    public TopicoDTO salvar(Long disciplinaId, TopicoDTO dto) {

        Usuario usuarioLogado = getUsuarioLogado();
        Disciplina disciplina = disciplinaRepository.findById(disciplinaId, usuarioLogado.getId());

        if (disciplina == null) {
            throw new IllegalArgumentException("Disciplina não encontrada");
        }

        Topico topico = mapper.toEntity(dto);

        if (topico.getId() == null) {
            topico.setDisciplina(disciplina);
            topicoRepository.persist(topico);
        } else {
            Topico existente = topicoRepository.findById(topico.getId(), usuarioLogado.getId());

            if (existente == null) {
                throw new EntityNotFoundException("Tópico não encontrado");
            }

            topico.setDisciplina(existente.getDisciplina());
            topico = topicoRepository.update(topico);
        }
        return mapper.toDTO(topico);
    }

    public List<TopicoDTO> listarPorDisciplina(Long disciplinaId) {
        return topicoRepository.findByDisciplina(disciplinaId, getUsuarioLogado().getId()).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public TopicoDTO buscarPorId(Long id) {
        Topico entity = topicoRepository.findById(id, getUsuarioLogado().getId());

        if (entity == null) {
            throw new EntityNotFoundException("Tópico não encontrado");
        }

        return mapper.toDTO(entity);
    }

    @Transactional
    public void excluir(Long id) {
        Topico entity = topicoRepository.findById(id, getUsuarioLogado().getId());
        if (entity != null) {
            topicoRepository.delete(entity);
        }
    }

    private Usuario getUsuarioLogado() {
        return loginService.getUsuarioLogado();
    }
}
