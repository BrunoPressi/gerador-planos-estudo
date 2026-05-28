package br.edu.geradorplanoestudos.model.mapper;

import br.edu.geradorplanoestudos.model.dto.DisponibilidadeDTO;
import br.edu.geradorplanoestudos.model.entity.Disponibilidade;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jakarta")
public interface DisponibilidadeMapper {

    DisponibilidadeDTO toDTO(Disponibilidade disponibilidade);

    Disponibilidade toEntity(DisponibilidadeDTO disponibilidadeDTO);
}
