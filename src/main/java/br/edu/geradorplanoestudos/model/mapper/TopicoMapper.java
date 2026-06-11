package br.edu.geradorplanoestudos.model.mapper;

import br.edu.geradorplanoestudos.model.dto.TopicoDTO;
import br.edu.geradorplanoestudos.model.entity.Topico;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta")
public interface TopicoMapper {

    @Mapping(target = "disciplinaNome", source = "disciplina.nome")
    TopicoDTO toDTO(Topico topico);

    @Mapping(target = "disciplina", ignore = true)
    Topico toEntity(TopicoDTO topicoDTO);
}
