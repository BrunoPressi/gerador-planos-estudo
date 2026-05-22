package br.edu.geradorplanoestudos.model.mapper;

import br.edu.geradorplanoestudos.model.dto.DisciplinaDTO;
import br.edu.geradorplanoestudos.model.entity.Disciplina;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta", uses = {TopicoMapper.class})
public interface DisciplinaMapper {

    DisciplinaDTO toDTO(Disciplina disciplina);

    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    @Mapping(target = "topicos", ignore = true)
    Disciplina toEntity(DisciplinaDTO disciplinaDTO);
}
