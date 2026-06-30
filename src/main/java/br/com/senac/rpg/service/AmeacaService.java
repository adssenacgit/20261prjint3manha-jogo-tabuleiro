package br.com.senac.rpg.service;

import br.com.senac.rpg.dto.AmeacaRequest;
import br.com.senac.rpg.dto.AmeacaResponse;
import br.com.senac.rpg.entity.Ameaca;
import br.com.senac.rpg.entity.StatusRegistro;
import br.com.senac.rpg.exception.RecursoNaoEncontradoException;
import br.com.senac.rpg.repository.AmeacaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AmeacaService {
    private final AmeacaRepository repository;

    public AmeacaService(AmeacaRepository repository) {
        this.repository = repository;
    }

    public List<AmeacaResponse> listar() {
        return repository.findByStatusNot(StatusRegistro.APAGADO).stream().map(this::toResponse).toList();
    }

    public AmeacaResponse buscarPorId(Integer id) {
        return toResponse(buscarEntidadeAtivaOuInativa(id));
    }

    public AmeacaResponse criar(AmeacaRequest request) {
        Ameaca ameaca = new Ameaca();
        aplicarDados(ameaca, request);
        return toResponse(repository.save(ameaca));
    }

    public AmeacaResponse atualizar(Integer id, AmeacaRequest request) {
        Ameaca ameaca = buscarEntidadeAtivaOuInativa(id);
        aplicarDados(ameaca, request);
        return toResponse(repository.save(ameaca));
    }

    public void apagarLogicamente(Integer id) {
        Ameaca ameaca = buscarEntidadeAtivaOuInativa(id);
        ameaca.setStatus(StatusRegistro.APAGADO);
        repository.save(ameaca);
    }

    public AmeacaResponse alterarStatus(Integer id, Integer status) {
        Ameaca ameaca = buscarEntidadeAtivaOuInativa(id);
        ameaca.setStatus(status);
        return toResponse(repository.save(ameaca));
    }

    private Ameaca buscarEntidadeAtivaOuInativa(Integer id) {
        return repository.findByIdAndStatusNot(id, StatusRegistro.APAGADO)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ameaça não encontrada ou apagada."));
    }

    private void aplicarDados(Ameaca ameaca, AmeacaRequest request) {
        ameaca.setStatus(request.status() == null ? StatusRegistro.ATIVO : request.status());
        ameaca.setNome(request.nome());
        ameaca.setTipo(request.tipo());
        ameaca.setNivel(request.nivel());
        ameaca.setVida(request.vida());
        ameaca.setDescricao(request.descricao());
    }

    private AmeacaResponse toResponse(Ameaca a) {
        return new AmeacaResponse(a.getId(), a.getStatus(), a.getNome(), a.getTipo(), a.getNivel(), a.getVida(), a.getDescricao(), a.getImagem());
    }
}
