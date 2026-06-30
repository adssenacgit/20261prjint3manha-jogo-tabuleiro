package br.com.senac.rpg.controller;

import br.com.senac.rpg.dto.RegraRequest;
import br.com.senac.rpg.dto.RegraResponse;
import br.com.senac.rpg.service.RegraService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/regras")
@CrossOrigin(origins = "*")
public class RegraController {
    private final RegraService service;

    public RegraController(RegraService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista regras não apagadas")
    public List<RegraResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca regra por ID")
    public RegraResponse buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Cria regra")
    public ResponseEntity<RegraResponse> criar(@RequestBody @Valid RegraRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza regra")
    public RegraResponse atualizar(@PathVariable Integer id, @RequestBody @Valid RegraRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/status/{status}")
    @Operation(summary = "Altera status da regra: -1 apagado, 0 inativo, 1 ativo")
    public RegraResponse alterarStatus(@PathVariable Integer id, @PathVariable Integer status) {
        return service.alterarStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Apaga logicamente regra, marcando status como -1")
    public ResponseEntity<Void> apagar(@PathVariable Integer id) {
        service.apagarLogicamente(id);
        return ResponseEntity.noContent().build();
    }
}
