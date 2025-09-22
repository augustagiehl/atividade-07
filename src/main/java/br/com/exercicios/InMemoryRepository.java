package br.com.exercicios;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryRepository<T extends Identificavel<ID>, ID> implements IRepository<T, ID> {
    private final Map<ID, T> mapa = new HashMap<>();

    @Override public void salvar(T entidade) { mapa.put(entidade.getId(), entidade); }

    @Override public Optional<T> buscarPorId(ID id) { return Optional.ofNullable(mapa.get(id)); }

    @Override public List<T> listarTodos() { return List.copyOf(mapa.values()); }

    @Override public void remover(ID id) {
        if (!mapa.containsKey(id)) throw new EntidadeNaoEncontradaException("ID inexistente: " + id);
        mapa.remove(id);
    }
}
