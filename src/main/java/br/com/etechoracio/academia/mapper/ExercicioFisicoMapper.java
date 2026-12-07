package br.com.etechoracio.academia.mapper;

import br.com.etechoracio.academia.entity.ExercicioFisico;
import br.com.etechoracio.academia.dto.ExercicioFisicoRequestDTO;
import br.com.etechoracio.academia.dto.ExercicioFisicoResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExercicioFisicoMapper {

    ExercicioFisicoResponseDTO toDTO(ExercicioFisico exercicio);

    ExercicioFisico toEntity(ExercicioFisicoRequestDTO dto);
}