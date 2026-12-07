
package br.com.etechoracio.academia.service;

import br.com.etechoracio.academia.dto.ExercicioFisicoRequestDTO;
import br.com.etechoracio.academia.dto.ExercicioFisicoResponseDTO;
import br.com.etechoracio.academia.mapper.ExercicioFisicoMapper;
import br.com.etechoracio.academia.repository.ExercicioFisicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExercicioFisicoService {

    private final ExercicioFisicoRepository repository;
    private final ExercicioFisicoMapper mapper;

    public ExercicioFisicoService(
            ExercicioFisicoRepository repository,
            ExercicioFisicoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<ExercicioFisicoResponseDTO> listarAprovados() {
        return repository.findAllByAprovadoTrue()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public ExercicioFisicoResponseDTO buscarPorId(Long id) {
        var exercicio = repository.findByIdAndAprovadoTrue(id)
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND,
                        "Exercício não encontrado"
                ));

        return mapper.toDTO(exercicio);
    }

    public ExercicioFisicoResponseDTO cadastrar(ExercicioFisicoRequestDTO dto) {
        var exercicio = mapper.toEntity(dto);
        exercicio.setAprovado(false);

        return mapper.toDTO(repository.save(exercicio));
    }


    public ExercicioFisicoResponseDTO aprovar(Long id) {
        var exercicio = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercício não encontrado"));

        exercicio.setAprovado(true);

        return mapper.toDTO(repository.save(exercicio));
    }}
