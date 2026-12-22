package dev.lumenmp.common.repository;

import dev.lumenmp.common.identifier.Identifiable;

import java.util.HashMap;
import java.util.Map;

public class Repository<K, V extends Identifiable<K>> {

    private final Map<K, V> repository;

    public Repository() {
        this(new HashMap<>());
    }

    public Repository(final Map<K, V> repository) {
        this.repository = repository;
    }

    public void insert(final V value) {
        this.repository.put(value.id(), value);
    }

    public boolean remove(final K key) {
        return this.repository.remove(key) != null;
    }

    public V find(final K key) {
        return this.repository.get(key);
    }

    public boolean has(final K key) {
        return this.repository.containsKey(key);
    }
}
