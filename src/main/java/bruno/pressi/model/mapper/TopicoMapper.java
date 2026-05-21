package bruno.pressi.model.mapper;

import bruno.pressi.model.dto.TopicoDTO;
import bruno.pressi.model.entity.Topico;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta")
public interface TopicoMapper {

    TopicoDTO toDTO(Topico topico);

    @Mapping(target = "disciplina", ignore = true)
    Topico toEntity(TopicoDTO topicoDTO);
}
