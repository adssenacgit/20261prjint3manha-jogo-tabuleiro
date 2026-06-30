package br.com.senac.rpg.service;

import br.com.senac.rpg.dto.UsuarioRequest;
import br.com.senac.rpg.dto.UsuarioResponse;
import br.com.senac.rpg.entity.StatusRegistro;
import br.com.senac.rpg.entity.Usuario;
import br.com.senac.rpg.exception.RecursoNaoEncontradoException;
import br.com.senac.rpg.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<UsuarioResponse> listar() {
        return repository.findByStatusNot(StatusRegistro.APAGADO).stream().map(this::toResponse).toList();
    }

    public UsuarioResponse buscarPorId(Integer id) {
        return toResponse(buscarEntidadeAtivaOuInativa(id));
    }

    public UsuarioResponse criar(UsuarioRequest request) {
        Usuario usuario = new Usuario();
        aplicarDados(usuario, request);
        return toResponse(repository.save(usuario));
    }

    public UsuarioResponse atualizar(Integer id, UsuarioRequest request) {
        Usuario usuario = buscarEntidadeAtivaOuInativa(id);
        aplicarDados(usuario, request);
        return toResponse(repository.save(usuario));
    }

    public void apagarLogicamente(Integer id) {
        Usuario usuario = buscarEntidadeAtivaOuInativa(id);
        usuario.setStatus(StatusRegistro.APAGADO);
        repository.save(usuario);
    }

    public UsuarioResponse alterarStatus(Integer id, Integer status) {
        Usuario usuario = buscarEntidadeAtivaOuInativa(id);
        usuario.setStatus(status);
        return toResponse(repository.save(usuario));
    }

    public Usuario buscarEntidadeAtivaOuInativa(Integer id) {
        return repository.findByIdAndStatusNot(id, StatusRegistro.APAGADO)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado ou apagado."));
    }

    private void aplicarDados(Usuario usuario, UsuarioRequest request) {
        usuario.setStatus(request.status() == null ? StatusRegistro.ATIVO : request.status());
        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(request.senha());
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getStatus(), usuario.getNome(), usuario.getEmail(), usuario.getDataCadastro(), usuario.getImagem());
    }
}
