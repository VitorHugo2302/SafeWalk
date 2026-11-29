package br.safewalk.support;

import br.safewalk.domain.Ocorrencia;
import br.safewalk.infra.OcorrenciaRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RepositorioOcorrenciaMemoria implements OcorrenciaRepository {
    private final Map<String, Ocorrencia> dados = new LinkedHashMap<>();

    @Override
    public void salvar(Ocorrencia o) {
        dados.put(o.getId(), o);
    }

    @Override
    public Optional<Ocorrencia> buscar(String id) {
        return Optional.ofNullable(dados.get(id));
    }

    @Override
    public List<Ocorrencia> listar() {
        return new ArrayList<>(dados.values());
    }

    @Override
    public boolean remover(String id) {
        return dados.remove(id) != null;
    }
}
