package br.safewalk.support;

import br.safewalk.domain.Rota;
import br.safewalk.infra.RotaRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RepositorioRotaMemoria implements RotaRepository {
    private final Map<String, Rota> dados = new LinkedHashMap<>();

    @Override
    public void salvar(Rota r) {
        dados.put(r.getId(), r);
    }

    @Override
    public Optional<Rota> buscar(String id) {
        return Optional.ofNullable(dados.get(id));
    }

    @Override
    public List<Rota> listar() {
        return new ArrayList<>(dados.values());
    }

    @Override
    public boolean remover(String id) {
        return dados.remove(id) != null;
    }
}
