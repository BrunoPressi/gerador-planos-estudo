package br.edu.geradorplanoestudos.service;

import br.edu.geradorplanoestudos.model.dto.SessaoEstudoDTO;
import br.edu.geradorplanoestudos.model.mapper.PlanoEstudoMapper;
import br.edu.geradorplanoestudos.repository.SessaoEstudoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class SessaoEstudoService {

    @Inject
    SessaoEstudoRepository repository;

    @Inject
    PlanoEstudoMapper mapper;

    public List<SessaoEstudoDTO> buscarSessoesPorDataEUsuario(LocalDate data, Long usuarioId) {
        return repository.findByDataAgendadaAndUsuarioId(data, usuarioId).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<SessaoEstudoDTO> buscarTodasSessoesPorUsuario(Long usuarioId) {
        return repository.findAllByUsuarioId(usuarioId).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }
}