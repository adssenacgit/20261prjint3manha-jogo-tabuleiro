package br.com.senac.rpg.service;

import br.com.senac.rpg.dto.PersonagemRequest;
import br.com.senac.rpg.dto.PersonagemResponse;
import br.com.senac.rpg.entity.Personagem;
import br.com.senac.rpg.entity.StatusRegistro;
import br.com.senac.rpg.entity.Usuario;
import br.com.senac.rpg.exception.RecursoNaoEncontradoException;
import br.com.senac.rpg.repository.PersonagemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonagemService {
    private final PersonagemRepository repository;
    private final UsuarioService usuarioService;

    public PersonagemService(PersonagemRepository repository, UsuarioService usuarioService) {
        this.repository = repository;
        this.usuarioService = usuarioService;
    }

    public List<PersonagemResponse> listar() {
        return repository.findByStatusNot(StatusRegistro.APAGADO).stream().map(this::toResponse).toList();
    }

    public PersonagemResponse buscarPorId(Integer id) {
        return toResponse(buscarEntidadeAtivaOuInativa(id));
    }

    public PersonagemResponse criar(PersonagemRequest request) {
        Personagem personagem = new Personagem();
        aplicarDados(personagem, request);
        return toResponse(repository.save(personagem));
    }

    public PersonagemResponse atualizar(Integer id, PersonagemRequest request) {
        Personagem personagem = buscarEntidadeAtivaOuInativa(id);
        aplicarDados(personagem, request);
        return toResponse(repository.save(personagem));
    }

    public void apagarLogicamente(Integer id) {
        Personagem personagem = buscarEntidadeAtivaOuInativa(id);
        personagem.setStatus(StatusRegistro.APAGADO);
        repository.save(personagem);
    }

    public PersonagemResponse alterarStatus(Integer id, Integer status) {
        Personagem personagem = buscarEntidadeAtivaOuInativa(id);
        personagem.setStatus(status);
        return toResponse(repository.save(personagem));
    }

    public Personagem buscarEntidadeAtivaOuInativa(Integer id) {
        return repository.findByIdAndStatusNot(id, StatusRegistro.APAGADO)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Personagem não encontrado ou apagado."));
    }

    private void aplicarDados(Personagem personagem, PersonagemRequest request) {
        Usuario usuario = usuarioService.buscarEntidadeAtivaOuInativa(request.usuarioId());
        personagem.setStatus(request.status() == null ? StatusRegistro.ATIVO : request.status());
        personagem.setUsuario(usuario);
        personagem.setNome(request.nome());
        personagem.setClasse(request.classe());
        personagem.setNivel(request.nivel());
        personagem.setPontosVida(request.pontosVida());
        personagem.setPontosMana(request.pontosMana());
        personagem.setPontosSonho(request.pontosSonho());
        personagem.setSanidade(request.sanidade());
        personagem.setHistoria(request.historia());
    }

    private PersonagemResponse toResponse(Personagem p) {
        Integer usuarioId = p.getUsuario() == null ? null : p.getUsuario().getId();
        String usuarioNome = p.getUsuario() == null ? null : p.getUsuario().getNome();
        return new PersonagemResponse(p.getId(), p.getStatus(), usuarioId, usuarioNome, p.getNome(), p.getClasse(), p.getNivel(), p.getPontosVida(), p.getPontosMana(), p.getPontosSonho(), p.getSanidade(), p.getHistoria(), p.getImagem());
    }
}
