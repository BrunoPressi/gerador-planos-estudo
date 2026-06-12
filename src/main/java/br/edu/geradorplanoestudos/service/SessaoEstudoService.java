package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.SessaoEstudoDTO;
import br.edu.geradorplanoestudos.model.entity.SessaoEstudo;
import br.edu.geradorplanoestudos.model.enums.StatusSessao;
import br.edu.geradorplanoestudos.model.mapper.PlanoEstudoMapper;
import br.edu.geradorplanoestudos.repository.SessaoEstudoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class SessaoEstudoService {

    @Inject
    SessaoEstudoRepository repository;

    @Inject
    LoginService loginService;

    @Inject
    PlanoEstudoMapper mapper;

    public List<SessaoEstudoDTO> buscarSessoesPorDataEUsuario(LocalDate data) {
        return repository.findByDataAgendadaAndUsuarioId(data, getUsuarioLogadoId()).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<SessaoEstudoDTO> buscarTodasSessoesPorUsuario() {
        return repository.findAllByUsuarioId(getUsuarioLogadoId()).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void marcarSessaoComoConcluida(Long sessaoId) {
        SessaoEstudo sessaoEstudo = repository.findById(sessaoId, getUsuarioLogadoId());

        if (sessaoEstudo == null) {
            throw new EntityNotFoundException("Sessão de estudo não encontrada.");
        }

        sessaoEstudo.setStatus(StatusSessao.CONCLUIDA);
        repository.update(sessaoEstudo);
    }

    @Transactional
    public void marcarSessoesComoAtrasada() {
        List<SessaoEstudo> sessaoEstudos = repository.findAllByUsuarioId(getUsuarioLogadoId());

        for(SessaoEstudo sessao : sessaoEstudos) {
            if (sessao.getDataAgendada().isBefore(LocalDate.now()) && sessao.getStatus() != StatusSessao.CONCLUIDA) {
                sessao.setStatus(StatusSessao.ATRASADA);
                repository.update(sessao);
            }
        }
    }

    private Long getUsuarioLogadoId() {
        return loginService.getUsuarioLogado().getId();
    }
}