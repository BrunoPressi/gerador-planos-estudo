package br.edu.geradorplanoestudos.model.mapper;

import br.edu.geradorplanoestudos.model.dto.PlanoEstudoDTO;
import br.edu.geradorplanoestudos.model.dto.SessaoEstudoDTO;
import br.edu.geradorplanoestudos.model.entity.PlanoEstudo;
import br.edu.geradorplanoestudos.model.entity.SessaoEstudo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta", uses = {DisciplinaMapper.class, TopicoMapper.class})
public interface PlanoEstudoMapper {

    PlanoEstudoDTO toDTO(PlanoEstudo plano);

    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    PlanoEstudo toEntity(PlanoEstudoDTO dto);

    @Mapping(target = "planoId", source = "plano.id")
    SessaoEstudoDTO toDTO(SessaoEstudo sessao);

    @Mapping(target = "plano", ignore = true)
    SessaoEstudo toEntity(SessaoEstudoDTO dto);
}
