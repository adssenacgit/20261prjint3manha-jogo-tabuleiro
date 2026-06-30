package br.com.senac.rpg.controller;

import br.com.senac.rpg.dto.AmeacaRequest;
import br.com.senac.rpg.dto.AmeacaResponse;
import br.com.senac.rpg.service.AmeacaService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ameacas")
@CrossOrigin(origins = "*")
public class AmeacaController {
    private final AmeacaService service;

    public AmeacaController(AmeacaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista ameaças não apagadas")
    public List<AmeacaResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca ameaça por ID")
    public AmeacaResponse buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Cria ameaça")
    public ResponseEntity<AmeacaResponse> criar(@RequestBody @Valid AmeacaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza ameaça")
    public AmeacaResponse atualizar(@PathVariable Integer id, @RequestBody @Valid AmeacaRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/status/{status}")
    @Operation(summary = "Altera status da ameaça: -1 apagado, 0 inativo, 1 ativo")
    public AmeacaResponse alterarStatus(@PathVariable Integer id, @PathVariable Integer status) {
        return service.alterarStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Apaga logicamente ameaça, marcando status como -1")
    public ResponseEntity<Void> apagar(@PathVariable Integer id) {
        service.apagarLogicamente(id);
        return ResponseEntity.noContent().build();
    }
}
