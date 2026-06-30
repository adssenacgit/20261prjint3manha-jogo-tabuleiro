package br.com.senac.rpg.service;

import br.com.senac.rpg.dto.RegraRequest;
import br.com.senac.rpg.dto.RegraResponse;
import br.com.senac.rpg.entity.Regra;
import br.com.senac.rpg.entity.StatusRegistro;
import br.com.senac.rpg.exception.RecursoNaoEncontradoException;
import br.com.senac.rpg.repository.RegraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegraService {
    private final RegraRepository repository;

    public RegraService(RegraRepository repository) {
        this.repository = repository;
    }

    public List<RegraResponse> listar() {
        return repository.findByStatusNot(StatusRegistro.APAGADO).stream().map(this::toResponse).toList();
    }

    public RegraResponse buscarPorId(Integer id) {
        return toResponse(buscarEntidadeAtivaOuInativa(id));
    }

    public RegraResponse criar(RegraRequest request) {
        Regra regra = new Regra();
        aplicarDados(regra, request);
        return toResponse(repository.save(regra));
    }

    public RegraResponse atualizar(Integer id, RegraRequest request) {
        Regra regra = buscarEntidadeAtivaOuInativa(id);
        aplicarDados(regra, request);
        return toResponse(repository.save(regra));
    }

    public void apagarLogicamente(Integer id) {
        Regra regra = buscarEntidadeAtivaOuInativa(id);
        regra.setStatus(StatusRegistro.APAGADO);
        repository.save(regra);
    }

    public RegraResponse alterarStatus(Integer id, Integer status) {
        Regra regra = buscarEntidadeAtivaOuInativa(id);
        regra.setStatus(status);
        return toResponse(repository.save(regra));
    }

    private Regra buscarEntidadeAtivaOuInativa(Integer id) {
        return repository.findByIdAndStatusNot(id, StatusRegistro.APAGADO)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Regra não encontrada ou apagada."));
    }

    private void aplicarDados(Regra regra, RegraRequest request) {
        regra.setStatus(request.status() == null ? StatusRegistro.ATIVO : request.status());
        regra.setTitulo(request.titulo());
        regra.setDescricao(request.descricao());
        regra.setCategoria(request.categoria());
    }

    private RegraResponse toResponse(Regra r) {
        return new RegraResponse(r.getId(), r.getStatus(), r.getTitulo(), r.getDescricao(), r.getCategoria());
    }
}
