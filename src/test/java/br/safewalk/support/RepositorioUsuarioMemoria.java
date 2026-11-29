package br.safewalk.support;

import br.safewalk.domain.Usuario;
import br.safewalk.infra.UsuarioRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RepositorioUsuarioMemoria implements UsuarioRepository {
    private final Map<String, Usuario> dados = new LinkedHashMap<>();

    @Override
    public void salvar(Usuario u) {
        dados.put(u.getLogin(), u);
    }

    @Override
    public Optional<Usuario> buscar(String login) {
        return Optional.ofNullable(dados.get(login));
    }

    @Override
    public List<Usuario> listar() {
        return new ArrayList<>(dados.values());
    }

    @Override
    public boolean remover(String login) {
        return dados.remove(login) != null;
    }
}
