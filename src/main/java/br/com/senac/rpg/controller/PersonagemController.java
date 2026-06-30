package br.com.senac.rpg.controller;

import br.com.senac.rpg.dto.PersonagemRequest;
import br.com.senac.rpg.dto.PersonagemResponse;
import br.com.senac.rpg.service.PersonagemService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personagens")
@CrossOrigin(origins = "*")
public class PersonagemController {
    private final PersonagemService service;

    public PersonagemController(PersonagemService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista personagens não apagados")
    public List<PersonagemResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca personagem por ID")
    public PersonagemResponse buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Cria personagem")
    public ResponseEntity<PersonagemResponse> criar(@RequestBody @Valid PersonagemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza personagem")
    public PersonagemResponse atualizar(@PathVariable Integer id, @RequestBody @Valid PersonagemRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/status/{status}")
    @Operation(summary = "Altera status do personagem: -1 apagado, 0 inativo, 1 ativo")
    public PersonagemResponse alterarStatus(@PathVariable Integer id, @PathVariable Integer status) {
        return service.alterarStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Apaga logicamente personagem, marcando status como -1")
    public ResponseEntity<Void> apagar(@PathVariable Integer id) {
        service.apagarLogicamente(id);
        return ResponseEntity.noContent().build();
    }
}
