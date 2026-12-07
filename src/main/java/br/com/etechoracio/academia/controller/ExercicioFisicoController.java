
package br.com.etechoracio.academia.controller;

import br.com.etechoracio.academia.dto.ExercicioFisicoResponseDTO;
import br.com.etechoracio.academia.service.ExercicioFisicoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import br.com.etechoracio.academia.dto.ExercicioFisicoRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
@RequestMapping("/exercicios-fisicos")
public class ExercicioFisicoController {

    private final ExercicioFisicoService service;

    public ExercicioFisicoController(ExercicioFisicoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ExercicioFisicoResponseDTO> listar() {
        return service.listarAprovados();
    }

    @GetMapping("/{id}")
    public ExercicioFisicoResponseDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExercicioFisicoResponseDTO cadastrar(
            @RequestBody ExercicioFisicoRequestDTO dto) {
        return service.cadastrar(dto);
    }

    @PatchMapping("/{id}/aprovar")
    public ExercicioFisicoResponseDTO aprovar(@PathVariable Long id) {
        return service.aprovar(id);
    }



}
