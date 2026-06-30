package br.com.senac.rpg.service;

import br.com.senac.rpg.dto.HabilidadeRequest;
import br.com.senac.rpg.dto.HabilidadeResponse;
import br.com.senac.rpg.entity.Habilidade;
import br.com.senac.rpg.entity.Personagem;
import br.com.senac.rpg.entity.StatusRegistro;
import br.com.senac.rpg.exception.RecursoNaoEncontradoException;
import br.com.senac.rpg.repository.HabilidadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabilidadeService {
    private final HabilidadeRepository repository;
    private final PersonagemService personagemService;

    public HabilidadeService(HabilidadeRepository repository, PersonagemService personagemService) {
        this.repository = repository;
        this.personagemService = personagemService;
    }

    public List<HabilidadeResponse> listar() {
        return repository.findByStatusNot(StatusRegistro.APAGADO).stream().map(this::toResponse).toList();
    }

    public HabilidadeResponse buscarPorId(Integer id) {
        return toResponse(buscarEntidadeAtivaOuInativa(id));
    }

    public HabilidadeResponse criar(HabilidadeRequest request) {
        Habilidade habilidade = new Habilidade();
        aplicarDados(habilidade, request);
        return toResponse(repository.save(habilidade));
    }

    public HabilidadeResponse atualizar(Integer id, HabilidadeRequest request) {
        Habilidade habilidade = buscarEntidadeAtivaOuInativa(id);
        aplicarDados(habilidade, request);
        return toResponse(repository.save(habilidade));
    }

    public void apagarLogicamente(Integer id) {
        Habilidade habilidade = buscarEntidadeAtivaOuInativa(id);
        habilidade.setStatus(StatusRegistro.APAGADO);
        repository.save(habilidade);
    }

    public HabilidadeResponse alterarStatus(Integer id, Integer status) {
        Habilidade habilidade = buscarEntidadeAtivaOuInativa(id);
        habilidade.setStatus(status);
        return toResponse(repository.save(habilidade));
    }

    public Habilidade buscarEntidadeAtivaOuInativa(Integer id) {
        return repository.findByIdAndStatusNot(id, StatusRegistro.APAGADO)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Habilidade não encontrada ou apagada."));
    }

    private void aplicarDados(Habilidade habilidade, HabilidadeRequest request) {
        Personagem personagem = personagemService.buscarEntidadeAtivaOuInativa(request.personagemId());
        habilidade.setStatus(request.status() == null ? StatusRegistro.ATIVO : request.status());
        habilidade.setPersonagem(personagem);
        habilidade.setNome(request.nome());
        habilidade.setTipo(request.tipo());
        habilidade.setDescricao(request.descricao());
    }

    private HabilidadeResponse toResponse(Habilidade h) {
        Integer personagemId = h.getPersonagem() == null ? null : h.getPersonagem().getId();
        String personagemNome = h.getPersonagem() == null ? null : h.getPersonagem().getNome();
        return new HabilidadeResponse(h.getId(), h.getStatus(), personagemId, personagemNome, h.getNome(), h.getTipo(), h.getDescricao(), h.getImagem());
    }
}
