package br.com.senac.rpg.controller;

import br.com.senac.rpg.dto.HabilidadeRequest;
import br.com.senac.rpg.dto.HabilidadeResponse;
import br.com.senac.rpg.service.HabilidadeService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habilidades")
@CrossOrigin(origins = "*")
public class HabilidadeController {
    private final HabilidadeService service;

    public HabilidadeController(HabilidadeService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista habilidades não apagadas")
    public List<HabilidadeResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca habilidade por ID")
    public HabilidadeResponse buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Cria habilidade")
    public ResponseEntity<HabilidadeResponse> criar(@RequestBody @Valid HabilidadeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza habilidade")
    public HabilidadeResponse atualizar(@PathVariable Integer id, @RequestBody @Valid HabilidadeRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/status/{status}")
    @Operation(summary = "Altera status da habilidade: -1 apagado, 0 inativo, 1 ativo")
    public HabilidadeResponse alterarStatus(@PathVariable Integer id, @PathVariable Integer status) {
        return service.alterarStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Apaga logicamente habilidade, marcando status como -1")
    public ResponseEntity<Void> apagar(@PathVariable Integer id) {
        service.apagarLogicamente(id);
        return ResponseEntity.noContent().build();
    }
}
